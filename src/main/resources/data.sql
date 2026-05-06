-- Patients
INSERT INTO patients (id, name, age, gender, phone) VALUES (1, 'John Doe', 30, 'Male', '9876543210');
INSERT INTO patients (id, name, age, gender, phone) VALUES (2, 'Amit Sharma', 45, 'Male', '9123456780');
INSERT INTO patients (id, name, age, gender, phone) VALUES (3, 'Priya Singh', 28, 'Female', '9988776655');
INSERT INTO patients (id, name, age, gender, phone) VALUES (4, 'Neha Verma', 35, 'Female', '9090909090');
INSERT INTO patients (id, name, age, gender, phone) VALUES (5, 'Rahul Mehta', 50, 'Male', '8888888888');

-- Prescriptions
INSERT INTO prescriptions (id, patient_id, doctor_notes, medicines, created_at)
VALUES (1, 1, 'Fever and mild cough', 'Paracetamol, Cough Syrup', NOW());

INSERT INTO prescriptions (id, patient_id, doctor_notes, medicines, created_at)
VALUES (2, 2, 'High BP', 'Amlodipine', NOW());

INSERT INTO prescriptions (id, patient_id, doctor_notes, medicines, created_at)
VALUES (3, 3, 'Headache', 'Ibuprofen', NOW());

INSERT INTO prescriptions (id, patient_id, doctor_notes, medicines, created_at)
VALUES (4, 4, 'Diabetes follow-up', 'Metformin', NOW());

INSERT INTO prescriptions (id, patient_id, doctor_notes, medicines, created_at)
VALUES (5, 5, 'Back pain', 'Muscle relaxant', NOW());