-- Sample Data for MENTRA Database
USE mentra_db;

-- Insert sample users (password is 'password123' hashed with BCrypt)
INSERT INTO users (username, email, password, role, first_name, last_name, date_of_birth, gender, phone_number) VALUES
('admin', 'admin@mentra.com', '$2a$10$uRSZAQSS3qLAfDsT/BVy1u5Bc4zxoxxzMVpX3K4r2/c3livc6/z0W', 'ADMIN', 'Admin', 'User', '1990-01-01', 'OTHER', '+60123456789'),
('john_doe', 'john.doe@student.utm.my', '$2a$10$uRSZAQSS3qLAfDsT/BVy1u5Bc4zxoxxzMVpX3K4r2/c3livc6/z0W', 'STUDENT', 'John', 'Doe', '2002-05-15', 'MALE', '+60123456790'),
('jane_smith', 'jane.smith@student.utm.my', '$2a$10$uRSZAQSS3qLAfDsT/BVy1u5Bc4zxoxxzMVpX3K4r2/c3livc6/z0W', 'STUDENT', 'Jane', 'Smith', '2001-08-22', 'FEMALE', '+60123456791'),
('alex_wong', 'alex.wong@student.utm.my', '$2a$10$uRSZAQSS3qLAfDsT/BVy1u5Bc4zxoxxzMVpX3K4r2/c3livc6/z0W', 'STUDENT', 'Alex', 'Wong', '2003-03-10', 'MALE', '+60123456792'),
('sarah_lee', 'sarah.lee@student.utm.my', '$2a$10$uRSZAQSS3qLAfDsT/BVy1u5Bc4zxoxxzMVpX3K4r2/c3livc6/z0W', 'STUDENT', 'Sarah', 'Lee', '2002-11-30', 'FEMALE', '+60123456793');

-- Insert user preferences
INSERT INTO user_preferences (user_id, theme, font_size, language, notifications_enabled, text_to_speech_enabled, high_contrast_mode) VALUES
(2, 'LIGHT', 'MEDIUM', 'en', TRUE, FALSE, FALSE),
(3, 'DARK', 'LARGE', 'en', TRUE, TRUE, FALSE),
(4, 'LIGHT', 'SMALL', 'en', FALSE, FALSE, FALSE),
(5, 'DARK', 'MEDIUM', 'en', TRUE, FALSE, TRUE);

-- Insert learning resources
INSERT INTO learning_resources (title, content, resource_type, category, difficulty_level, estimated_read_time, image_url, tags, is_featured, created_by) VALUES
('Understanding Anxiety: A Student Guide', 'Anxiety is a normal response to stress, but when it becomes overwhelming, it can interfere with daily activities. This guide helps students recognize anxiety symptoms and provides coping strategies...', 'ARTICLE', 'Anxiety Management', 'BEGINNER', 10, 'https://images.unsplash.com/photo-1559757148-5c350d0d3c56', 'anxiety,stress,coping,mental health', TRUE, 1),
('Stress Management Techniques', 'Learn effective stress management techniques including deep breathing, progressive muscle relaxation, and time management strategies...', 'GUIDE', 'Stress Management', 'BEGINNER', 15, 'https://images.unsplash.com/photo-1506905925346-21bda4d32df4', 'stress,relaxation,techniques', TRUE, 1),
('Depression: Signs and Support', 'Depression is more than just feeling sad. This resource explains the difference between normal sadness and clinical depression...', 'ARTICLE', 'Depression Awareness', 'INTERMEDIATE', 12, 'https://images.unsplash.com/photo-1573496359142-b8d87734a5a2', 'depression,mental health,support', FALSE, 1),
('Building Resilience in University', 'Resilience is the ability to bounce back from challenges. Learn how to build mental resilience during your university years...', 'GUIDE', 'Resilience Building', 'INTERMEDIATE', 20, 'https://images.unsplash.com/photo-1522202176988-66273c2fd55f', 'resilience,university,mental strength', TRUE, 1),
('Mindfulness for Students', 'Introduction to mindfulness practices that can help students manage stress and improve focus...', 'VIDEO', 'Mindfulness', 'BEGINNER', 8, 'https://images.unsplash.com/photo-1506905925346-21bda4d32df4', 'mindfulness,meditation,focus', FALSE, 1);

-- Insert quizzes
INSERT INTO quizzes (title, description, category, total_questions, time_limit, passing_score, difficulty_level, badge_points, created_by) VALUES
('Mental Health Awareness Quiz', 'Test your knowledge about basic mental health concepts and awareness', 'General Mental Health', 10, 15, 70, 'BEGINNER', 10, 1),
('Stress Management Assessment', 'Evaluate your understanding of stress management techniques', 'Stress Management', 8, 12, 75, 'INTERMEDIATE', 15, 1),
('Anxiety Recognition Quiz', 'Learn to identify signs and symptoms of anxiety disorders', 'Anxiety', 12, 20, 70, 'INTERMEDIATE', 20, 1);

-- Insert quiz questions for Mental Health Awareness Quiz
INSERT INTO quiz_questions (quiz_id, question_text, question_type, question_order, points, explanation) VALUES
(1, 'What percentage of university students experience mental health challenges?', 'MULTIPLE_CHOICE', 1, 1, 'Studies show that approximately 60-70% of university students experience some form of mental health challenge during their studies.'),
(1, 'Mental health is just as important as physical health.', 'TRUE_FALSE', 2, 1, 'True. Mental health and physical health are equally important and interconnected.'),
(1, 'Which of the following is a common sign of depression?', 'MULTIPLE_CHOICE', 3, 1, 'Persistent sadness, loss of interest in activities, and changes in sleep patterns are common signs of depression.');

-- Insert answer options for quiz questions
INSERT INTO quiz_answer_options (question_id, option_text, is_correct, option_order) VALUES
-- Question 1 options
(1, '20-30%', FALSE, 1),
(1, '40-50%', FALSE, 2),
(1, '60-70%', TRUE, 3),
(1, '80-90%', FALSE, 4),
-- Question 2 options (True/False)
(2, 'True', TRUE, 1),
(2, 'False', FALSE, 2),
-- Question 3 options
(3, 'Increased energy levels', FALSE, 1),
(3, 'Persistent sadness', TRUE, 2),
(3, 'Improved concentration', FALSE, 3),
(3, 'Better sleep quality', FALSE, 4);

-- Insert screening assessments
INSERT INTO screening_assessments (name, description, assessment_type, total_questions, scoring_method, interpretation_guide, created_by) VALUES
('DASS-21 Assessment', 'Depression, Anxiety and Stress Scale - 21 items', 'DASS21', 21, 'Sum scores for each subscale (Depression, Anxiety, Stress)', 'Depression: 0-9 Normal, 10-13 Mild, 14-20 Moderate, 21-27 Severe, 28+ Extremely Severe', 1),
('PHQ-9 Depression Screening', 'Patient Health Questionnaire - 9 items for depression screening', 'PHQ9', 9, 'Sum all item scores', 'Total Score: 0-4 Minimal, 5-9 Mild, 10-14 Moderate, 15-19 Moderately Severe, 20-27 Severe', 1),
('GAD-7 Anxiety Assessment', 'Generalized Anxiety Disorder - 7 items', 'GAD7', 7, 'Sum all item scores', 'Total Score: 0-4 Minimal, 5-9 Mild, 10-14 Moderate, 15-21 Severe', 1);

-- Insert screening questions for DASS-21 (sample questions)
INSERT INTO screening_questions (assessment_id, question_text, question_order, scale_type) VALUES
(1, 'I found it hard to wind down', 1, 'LIKERT_4'),
(1, 'I was aware of dryness of my mouth', 2, 'LIKERT_4'),
(1, 'I could not seem to experience any positive feeling at all', 3, 'LIKERT_4'),
(1, 'I experienced breathing difficulty', 4, 'LIKERT_4'),
(1, 'I found it difficult to work up the initiative to do things', 5, 'LIKERT_4');

-- Insert scale options for DASS-21
INSERT INTO screening_scale_options (question_id, option_text, option_value, option_order) VALUES
-- For each DASS-21 question (questions 1-5)
(1, 'Did not apply to me at all', 0, 1), (1, 'Applied to me to some degree', 1, 2), (1, 'Applied to me to a considerable degree', 2, 3), (1, 'Applied to me very much', 3, 4),
(2, 'Did not apply to me at all', 0, 1), (2, 'Applied to me to some degree', 1, 2), (2, 'Applied to me to a considerable degree', 2, 3), (2, 'Applied to me very much', 3, 4),
(3, 'Did not apply to me at all', 0, 1), (3, 'Applied to me to some degree', 1, 2), (3, 'Applied to me to a considerable degree', 2, 3), (3, 'Applied to me very much', 3, 4),
(4, 'Did not apply to me at all', 0, 1), (4, 'Applied to me to some degree', 1, 2), (4, 'Applied to me to a considerable degree', 2, 3), (4, 'Applied to me very much', 3, 4),
(5, 'Did not apply to me at all', 0, 1), (5, 'Applied to me to some degree', 1, 2), (5, 'Applied to me to a considerable degree', 2, 3), (5, 'Applied to me very much', 3, 4);

-- Insert sample chatbot conversations
INSERT INTO chatbot_conversations (user_id, session_id, total_messages, satisfaction_rating) VALUES
(2, 'session_001', 8, 4),
(3, 'session_002', 12, 5),
(4, 'session_003', 6, 3);

-- Insert sample chatbot messages
INSERT INTO chatbot_messages (conversation_id, sender_type, message_text, message_type, intent_detected, confidence_score) VALUES
(1, 'USER', 'I am feeling very stressed about my exams', 'TEXT', 'stress_inquiry', 0.95),
(1, 'BOT', 'I understand that exam stress can be overwhelming. Here are some techniques that might help you manage stress...', 'TEXT', 'stress_support', 0.90),
(2, 'USER', 'Can you tell me about anxiety symptoms?', 'TEXT', 'anxiety_inquiry', 0.88),
(2, 'BOT', 'Anxiety symptoms can include rapid heartbeat, sweating, restlessness, and difficulty concentrating. Would you like to learn some coping strategies?', 'TEXT', 'anxiety_education', 0.92);

-- Insert sample feedback
INSERT INTO feedback (user_id, feedback_type, rating, subject, message, category, priority) VALUES
(2, 'GENERAL', 5, 'Great platform!', 'I love how easy it is to access mental health resources. The chatbot is very helpful.', 'User Experience', 'LOW'),
(3, 'QUIZ', 4, 'Quiz feedback', 'The mental health awareness quiz was informative, but some questions were a bit confusing.', 'Content Quality', 'MEDIUM'),
(4, 'CHATBOT', 3, 'Chatbot improvement', 'The chatbot sometimes gives generic responses. Could be more personalized.', 'Feature Enhancement', 'MEDIUM');

-- Insert sample user badges
INSERT INTO user_badges (user_id, badge_name, badge_description, badge_type, points_earned, related_id) VALUES
(2, 'First Quiz Completed', 'Completed your first mental health quiz', 'QUIZ_COMPLETION', 10, 1),
(3, 'Resource Explorer', 'Viewed 5 different learning resources', 'RESOURCE_EXPLORER', 15, NULL),
(4, 'Feedback Contributor', 'Provided valuable feedback to improve the platform', 'FEEDBACK_CONTRIBUTOR', 5, NULL);

-- Insert sample notifications
INSERT INTO notifications (user_id, notification_type, title, message, priority, action_url) VALUES
(2, 'REMINDER', 'Complete Your Weekly Check-in', 'It has been a week since your last mental health screening. Consider taking a quick assessment.', 'MEDIUM', '/screening'),
(3, 'ACHIEVEMENT', 'New Badge Earned!', 'Congratulations! You have earned the "Resource Explorer" badge for viewing multiple learning resources.', 'LOW', '/profile/badges'),
(4, 'SYSTEM', 'New Resources Available', 'We have added new stress management resources to help you during exam season.', 'MEDIUM', '/resources');

-- Insert sample user activity log
INSERT INTO user_activity_log (user_id, activity_type, activity_description, related_id, session_id) VALUES
(2, 'LOGIN', 'User logged into the system', NULL, 'session_001'),
(2, 'QUIZ_START', 'Started Mental Health Awareness Quiz', 1, 'session_001'),
(2, 'QUIZ_COMPLETE', 'Completed Mental Health Awareness Quiz with score 80%', 1, 'session_001'),
(3, 'RESOURCE_VIEW', 'Viewed Understanding Anxiety: A Student Guide', 1, 'session_002'),
(4, 'CHATBOT_INTERACTION', 'Started conversation with AI chatbot', 3, 'session_003');

-- Insert admin reports configuration
INSERT INTO admin_reports (report_name, report_type, description, created_by) VALUES
('Monthly User Activity Report', 'USER_ACTIVITY', 'Comprehensive report showing user engagement and activity patterns', 1),
('Quiz Performance Analytics', 'QUIZ_PERFORMANCE', 'Analysis of quiz completion rates and average scores', 1),
('Mental Health Screening Trends', 'SCREENING_TRENDS', 'Trends in self-screening results and severity levels', 1),
('User Feedback Summary', 'FEEDBACK_SUMMARY', 'Summary of user feedback and satisfaction ratings', 1);