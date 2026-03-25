-- Sample data for BU App entities (Fixed schema)
-- Insert order: enums -> relations -> mains -> dependents with exact FK columns

-- 1. Roles
INSERT INTO Roles (type) VALUES ('ADMIN'),('TRAINER'),('TRAINEE');

-- 2. Permissions
INSERT INTO Permissions (name) VALUES 
('READ_USER'),('CREATE_ROUTINE'),('DELETE_EVENT'),('MANAGE_PERMISSION'),('VIEW_PROGRESS');

-- 3. Status
INSERT INTO Status (status) VALUES ('ACTIVE'),('INACTIVE');

-- 4. ExerciseType
INSERT INTO Exercise_Types (name) VALUES 
('CARDIO'),('STRENGTH'),('FLEXIBILITY'),('HIIT');

-- 5. ExerciseDifficulty
INSERT INTO Exercise_Difficulties (name) VALUES 
('EASY'),('MEDIUM'),('HARD'),('EXPERT');

-- 6. ProgressType
INSERT INTO Progress_Types (type) VALUES 
('EXCELLENT'),('GOOD'),('AVERAGE'),('POOR');

-- 7. StressLevel
INSERT INTO Stress_Levels (level) VALUES 
('LOW'),('MEDIUM'),('HIGH'),('EXTREME');

-- 8. Role_Permissions
INSERT INTO Role_Permissions (role_id, permission_id) VALUES 
(1,1),(1,2),(1,3),(1,4),(1,5),(2,1),(2,2),(2,5),(3,1);

-- 9. Places
INSERT INTO Places (name, status_id) VALUES 
('Gym Icesi', 1),('Parque Espiritu Santo', 1),('Sala Pesas Uni', 1),('Piscina Olimpica', 2);

-- 10. Users (6 users: 1 admin, 2 trainers, 3 trainees)
INSERT INTO Users (name, email, password, date_of_birth, sex, role_id, trainer_id) VALUES 
('Admin Master', 'admin@icesi.edu.co', 'admin123', '1990-01-01', 'M', 1, NULL),
('Juan Perez', 'juan.trainer@icesi.edu.co', 'trainer123', '1985-05-15', 'M', 2, NULL),
('Maria Lopez', 'maria.trainer@icesi.edu.co', 'trainer123', '1988-08-20', 'F', 2, NULL),
('Carlos Student', 'carlos@icesi.edu.co', 'pass123', '2000-03-10', 'M', 3, 2),
('Ana Garcia', 'ana@icesi.edu.co', 'pass123', '1999-12-05', 'F', 3, 2),
('Luis Ramirez', 'luis@icesi.edu.co', 'pass123', '2001-07-22', 'M', 3, 3);

-- 11. Exercises (5 exercises)
INSERT INTO Exercises (name, length, description, video, difficulty_id, type_id, trainee_id) VALUES 
('Running 5km', 30, 'Correr 5km a ritmo moderado', X'00', 1, 1, 4),
('Flexiones', 15, 'Series de 3x20 flexiones', X'00', 2, 2, 4),
('Yoga Basico', 20, 'Poses basicas de yoga', X'00', 1, 3, 5),
('Sentadillas', 25, '3x15 sentadillas con peso corporal', X'00', 3, 2, 5),
('Burpees HIIT', 10, '10 min de burpees intensos', X'00', 4, 4, 6);

-- 12. Routines (4 routines)
INSERT INTO Routines (name, trainer_id, trainee_id) VALUES 
('Rutina Cardio Semanal', 2, 4),
('Fuerza Iniciante', 2, 4),
('Yoga Mensual', 3, 5),
('HIIT Avanzado', 3, 6);

-- 13. RoutineExercise (6 joins)
INSERT INTO Routines_Exercices (routine_id, exercise_id) VALUES 
(1,1),(1,2),(2,2),(2,4),(3,3),(4,5);

-- 14. Events (3 events)
INSERT INTO Events (name, description, manager_id) VALUES 
('Taller Cardio', 'Sesion grupal de cardio', 2),
('Competicion Fuerza', 'Torneo de levantamiento', 1),
('Clase Yoga Gratis', 'Yoga para todos', 3);

-- 15. EventPlace (3 joins + dates)
INSERT INTO Events_Places (event_id, place_id, start_date, end_date) VALUES 
(1,1, '2024-10-10 09:00:00', '2024-10-10 10:00:00'),
(2,3, '2024-10-15 15:00:00', '2024-10-15 18:00:00'),
(3,2, '2024-10-20 18:00:00', '2024-10-20 19:00:00');

-- 16. Progress (3 progresses)
INSERT INTO Progresses (repetitions, time, stress_level_id, type_id, trainee_id, routine_id) VALUES 
(50, '30min', 1, 1, 4, 1),
(20, '15min', 2, 2, 4, 2),
(30, '20min', 3, 3, 5, 3);

-- 17. Recommendations (FK: trainer_id, progress_id)
INSERT INTO Recommendations (description, trainer_id, progress_id) VALUES 
('Aumentar cardio diario', 2, 1),
('Mejorar flexibilidad', 3, 3),
('Reducir stress con yoga', 2, 2);

-- 18. Alerts (FK trainer_id, trainee_id)
INSERT INTO Alerts (send_date, message, trainer_id, trainee_id) VALUES 
('2024-10-04 10:00:00', 'Recordar rutina semanal', 2, 4),
('2024-10-05 11:00:00', 'Progreso lento, ajustar plan', 3, 5);
