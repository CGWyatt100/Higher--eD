-- database m2_final_project
BEGIN TRANSACTION;

SELECT * FROM homework
-- *************************************************************************************************
-- Drop all db objects in the proper order
-- *************************************************************************************************
DROP TABLE IF EXISTS users, courses, curriculum, homework CASCADE;

-- *************************************************************************************************
-- Create the tables and constraints
-- *************************************************************************************************

--users (name is pluralized because 'user' is a SQL keyword)
CREATE TABLE users (
	user_id SERIAL,
	username varchar(50) NOT NULL UNIQUE,
	password_hash varchar(200) NOT NULL,
	role varchar(50) NOT NULL,
	CONSTRAINT PK_user PRIMARY KEY (user_id)
);

--Courses
CREATE TABLE courses (
    course_id SERIAL PRIMARY KEY,
    title varchar(100) NOT NULL,
    description TEXT,
    difficulty_level varchar(50),
    cost NUMERIC(6,2) DEFAULT 0.00,
    teacher_id INTEGER REFERENCES users(user_id),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

--Curriculum
CREATE TABLE curriculum (
    curriculum_id SERIAL PRIMARY KEY,
    course_id int,
    day_label varchar(50),
    instruction TEXT
);

--Homework
CREATE TABLE homework (
-- homework assigned by teachers
    homework_id SERIAL PRIMARY KEY,
    curriculum_id int,
    assigned_by INTEGER REFERENCES users(user_id), -- teacher
    assigned_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    assignment_title varchar(100),
    assignment_description TEXT,

-- homework submitted by students
    submitted_by INTEGER REFERENCES users(user_id), -- student
    submitted_at TIMESTAMP,
    submission_content TEXT,
    grade INTEGER CHECK (grade BETWEEN 0 AND 100),
    feedback TEXT,
    graded_at TIMESTAMP
);
-- *************************************************************************************************
-- Insert some sample starting data
-- *************************************************************************************************


 -- Users
 -- Password for all users is password
 --INSERT INTO
    -- users (username, password_hash, role)
    INSERT INTO users (user_id, username,  password_hash, role)
     VALUES
     (1001, 'Alice.Carter', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem',
     'ROLE_ADMIN'),
     (1002, 'Brian.Singh', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem',
     'ROLE_ADMIN'),
     (1003, 'Carla.Jones', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem',
      'ROLE_ADMIN'
     );

     INSERT INTO users (user_id, username, password_hash, role)
     VALUES
     (2001, 'David.Kim', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem',
     'ROLE_USER'),
     (2002, 'Emma.Lopez', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem',
     'ROLE_USER'),
     (2003, 'Faisal.Ahmed', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem',
     'ROLE_USER');
 --VALUES
     --('user', '$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_USER'),
     --('admin','$2a$10$tmxuYYg1f5T0eXsTPlq/V.DJUKmRHyFbJ.o.liI1T35TFbjs2xiem','ROLE_ADMIN');

-- Courses
 INSERT INTO
    courses (title, description, difficulty_level, cost, teacher_id, created_at)
 VALUES
    ('Intro to CyberSecurity', 'An entry-level course designed to introduce students to the basics of cyber security.',
    'Beginner', '0.00', 1001, CURRENT_TIMESTAMP), --course_id=1
    ('CyberSecurity and AI', 'An entry-level course designed to incorporate AI in cybersecurity on a fundamental level.',
    'Beginner', '0.00', 1002, CURRENT_TIMESTAMP), --course_id=2
    ('Computational Social Science Methods', 'A deep dive into methods of computational social sciences.', 'Intermediate',
    '0.00', 1003, CURRENT_TIMESTAMP --course_id=3
    );

-------------------------------------------------------------------------------------------------------------------------
 -- Curriculum
 -- Overview of CyberSecurity --(curriculum_id=1, course_id=1)

 -- Day 1: Overview of CyberSecurity
 INSERT INTO
    curriculum (course_id, day_label, instruction)
 VALUES
	(1, 'Day 1', 'Overview of cybersecurity: key concepts, threats, and the importance of digital safety.'
    ); --curriculum_id=1
	
---------------------------------------------------------------------------------------------------------

-- Day 2: Common Cyber Threats
 INSERT INTO
    curriculum (course_id, day_label, instruction)
 VALUES
    (1, 'Day 2', 'Explore common cyber threats: malware, phishing, ransomware, and social engineering.'
    ); --curriculum_id=2

    -- Day 3: Password Security
 INSERT INTO
    curriculum (course_id, day_label, instruction)
 VALUES
    (1, 'Day 3', 'Learn best practices for creating and managing secure passwords.'
    ); --curriculum_id=3

 ----------------------------------------------------------------------------------------------------------------

-- AI in CyberSecurity -- (curriculum_id=2, course_id=2)

 -- Day 1: AI in Cybersecurity
 INSERT INTO
 curriculum (course_id, day_label, instruction)
 VALUES (2, 'Day 1', 'Introduction to how AI is used in cybersecurity: threat detection, anomaly detection, and automation.'
 ); --curriculum_id=6

 -- Day 2: Machine Learning for Threat Detection
 INSERT INTO
 curriculum (course_id, day_label, instruction)
 VALUES (2, 'Day 2', 'Explore supervised and unsupervised learning techniques for identifying cyber threats.'
 ); --curriculum_id=7

 -- Day 3: Ethical Considerations
 INSERT INTO
 curriculum (course_id, day_label, instruction)
 VALUES (2, 'Day 3', 'Discuss ethical concerns around AI in cybersecurity, including bias, privacy, and accountability.'
 ); --curriculum_id=8

---------------------------------------------------------------------------------------------------------------

 -- Computational Social Sciences --(curriculum_id=3, course_id=3)

 -- Day 1: Introduction to CSS
 INSERT INTO
 curriculum (course_id, day_label, instruction)
 VALUES (3, 'Day 1', 'Overview of computational social science: scope, tools, and interdisciplinary applications.'
 );

 -- Day 2: Social Network Analysis
 INSERT INTO
 curriculum (course_id, day_label, instruction)
 VALUES (3, 'Day 2', 'Explore graph theory and network metrics to analyze relationships and influence in social systems.'
 );

 -- Day 3: Text Mining and Sentiment Analysis
 INSERT INTO
 curriculum (course_id, day_label, instruction)
 VALUES (3, 'Day 3', 'Learn how to extract insights from social media and online text using NLP techniques.'
 );

---------------------------------------------------------------------------------------------------------------

--Submissions for homework_id=1 (assigned by teacher 1001)

-- Student 2001
INSERT INTO homework (curriculum_id, assigned_by, assigned_at, assignment_table, assignment_description,
                         submitted_by, submitted_at, submission_content, grade, feedback, graded_at
) VALUES (1, 1001, CURRENT_TIMESTAMP, 'Cyber Threats Overview-Set 1', 'Write a report on common cyber threats and how to prevent them.',
    2001, CURRENT_TIMESTAMP, 'Phishing and ransomware are major threats. Prevention includes training and firewalls.',
    85, 'Good coverage. Add more on social engineering.', CURRENT_TIMESTAMP
);

-- Student 2002
INSERT INTO homework (curriculum_id, assigned_by, assigned_at, assignment_table, assignment_description,
                         submitted_by, submitted_at, submission_content, grade, feedback, graded_at
) VALUES (1, 1001, CURRENT_TIMESTAMP, 'Cyber Threats Overview-Set 2', 'Write a report on common cyber threats and how to prevent them.',
    2002, CURRENT_TIMESTAMP, 'Cybersecurity is essential for protecting digital infrastructure.',
    0, 'Please view the current late homework policy by Tuesday.', CURRENT_TIMESTAMP
);

-- Student 2003
INSERT INTO homework (curriculum_id, assigned_by, assigned_at, assignment_table, assignment_description,
                         submitted_by, submitted_at, submission_content, grade, feedback, graded_at)
VALUES (1, 1001, CURRENT_TIMESTAMP, 'Cyber Threats Overview-Set 3', 'Write a report on common cyber threats and how to prevent them.',
    2003, CURRENT_TIMESTAMP, 'Threats like ransomware can cripple systems. Prevention is key.',
    78, 'Well written. Consider adding case studies and please pay attention to the flow.', CURRENT_TIMESTAMP
);

---------------------------------------------------------------------------------------------------------------

--Submissions for homework_id=2 (assigned by teacher 1002)

-- Student 2001
INSERT INTO homework (curriculum_id, assigned_by, assigned_at, assignment_table, assignment_description,
                         submitted_by, submitted_at, submission_content, grade, feedback, graded_at)
VALUES (2, 1002, CURRENT_TIMESTAMP, 'AI in Social Science-Set 1', 'Analyze how AI can be used to study social behavior.',
    2001, CURRENT_TIMESTAMP, 'AI can analyze social media trends and predict group behavior.',
    89, 'Solid analysis. Try expanding on limitations.', CURRENT_TIMESTAMP
);

-- Student 2002
INSERT INTO homework (curriculum_id, assigned_by, assigned_at, assignment_table, assignment_description,
                         submitted_by, submitted_at, submission_content, grade, feedback, graded_at)
VALUES (2, 1002, CURRENT_TIMESTAMP, 'AI in Social Science-Set 2', 'Analyze how AI can be used to study social behavior.',
    2002, CURRENT_TIMESTAMP, 'AI helps uncover patterns in large-scale social data.',
    91, 'Great use of examples and citations.', CURRENT_TIMESTAMP
);

-- Student 2003
INSERT INTO homework (curriculum_id, assigned_by, assigned_at, assignment_table, assignment_description,
                         submitted_by, submitted_at, submission_content, grade, feedback, graded_at)
VALUES (2, 1002, CURRENT_TIMESTAMP, 'AI in Social Science-Set 3', 'Analyze how AI can be used to study social behavior.',
    2003, CURRENT_TIMESTAMP, 'Machine learning models can classify sentiment and detect misinformation.',
    65, 'Good effort. Consider model evaluation metrics.', CURRENT_TIMESTAMP
);


---------------------------------------------------------------------------------------------------------------

--Submissions for homework_id=3 (assigned by teacher 1003)

-- Student 2001
INSERT INTO homework (curriculum_id, assigned_by, assigned_at, assignment_table, assignment_description,
                         submitted_by, submitted_at, submission_content, grade, feedback, graded_at)
VALUES (3, 1003, CURRENT_TIMESTAMP, 'Network Analysis-Set 1', 'Create a network graph of your social connections and calculate centrality.',
    2001, CURRENT_TIMESTAMP, 'My network graph shows high betweenness centrality for two nodes.',
    90, 'Well done. Try using Gephi next time.', CURRENT_TIMESTAMP
);

-- Student 2002
INSERT INTO homework (curriculum_id, assigned_by, assigned_at, assignment_table, assignment_description,
                         submitted_by, submitted_at, submission_content, grade, feedback, graded_at)
VALUES (3, 1003, CURRENT_TIMESTAMP, 'Network Analysis-Set 2', 'Create a network graph of your social connections and calculate centrality.',
    2002, CURRENT_TIMESTAMP, 'I used Python and NetworkX to visualize my LinkedIn connections.',
    92, 'Excellent use of tools and interpretation.', CURRENT_TIMESTAMP
);

-- Student 2003
INSERT INTO homework (curriculum_id, assigned_by, assigned_at, assignment_table, assignment_description,
                         submitted_by, submitted_at, submission_content, grade, feedback, graded_at)
VALUES (3, 1003, CURRENT_TIMESTAMP, 'Network Analysis-Set 3', 'Create a network graph of your social connections and calculate centrality.',
    2003, CURRENT_TIMESTAMP, 'Centrality measures helped identify key influencers in my network.',
        43, 'Please review your class notes. Consider adding community detection.', CURRENT_TIMESTAMP
);

-------------------------------------------------------------------------------------------------------------------
COMMIT TRANSACTION;
