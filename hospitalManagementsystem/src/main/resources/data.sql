INSERT INTO patient(name,gender,birth_date,email,blood_group) VALUES
('Jiya','female','2021-12-09','Jiya@gmail.com','A_POSITIVE'),
('priyaa','female','2009-12-09','priyaa@gmail.com','O_POSITIVE'),
('seemaa','female','2091-01-09','seemaa@gmail.com','O_POSITIVE');

INSERT INTO doctor(name,specialization,email) values
("DR.himanshi","MBBS","himanshi@gmail.com"),
("DR.manshi","astrologyst", "manshi@gmail.com"),
("DR.shikha","dermatologyst","shikha@gmail.com");


INSERT INTO appointment(appointment_time,reason,patient_id,doctor_id) VALUES
('2025-07-09 11:23:33','GENERAL CHECKUP',1,2),
('2022-10-19 04:23:33','SKIN CHECKUP',2,1);
