CREATE TABLE my_team (
    id SERIAL PRIMARY KEY,
    email VARCHAR(255) UNIQUE NOT NULL,
    flag_is_worker boolean DEFAULT true,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP,
    deleted_at TIMESTAMP,
    active boolean DEFAULT true,
	id_user INT
);

CREATE TABLE formation (
    id SERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    title_file TEXT,
    coach VARCHAR(255),
    date_init TIMESTAMP NOT NULL,
    date_end TIMESTAMP NOT NULL,
    duration_min INT NOT NULL,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP,
    deleted_at TIMESTAMP,
    active BOOLEAN DEFAULT true,
    id_user INT,

    -- campos nuevos
    provider VARCHAR(255),
    province VARCHAR(255),
    formation_type VARCHAR(100),
    modality VARCHAR(100),
    description TEXT,
    objective TEXT,
    duration INT,
    trainer_email VARCHAR(255),
    trainer_first_name VARCHAR(255),
    trainer_last_name VARCHAR(255)
);


CREATE TABLE formation_detail (
    id SERIAL PRIMARY KEY,
    id_formation INT NOT NULL,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
 --   flag_is_peruvian boolean DEFAULT true,
    duration_min_participation INT,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP,
    deleted_at TIMESTAMP,
    active boolean DEFAULT true,
    id_user INT
);


CREATE TABLE formation_log (
    id SERIAL PRIMARY KEY,
    id_formation INT NOT NULL,
    full_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    duration_min_participation INT,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP,
    deleted_at TIMESTAMP,
    active boolean DEFAULT true,
    id_user INT
);


CREATE TABLE parameter (
    id SERIAL PRIMARY KEY,
    code VARCHAR(50) UNIQUE NOT NULL,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(250),
    value_par VARCHAR(100) NOT NULL,
    created_at TIMESTAMP DEFAULT NOW(),
    updated_at TIMESTAMP,
    deleted_at TIMESTAMP,
    active BOOLEAN DEFAULT true,
    id_user INT
);



ALTER TABLE formation_detail ADD FOREIGN KEY ("id_formation") REFERENCES "formation" ("id");

ALTER TABLE formation_detail ADD FOREIGN KEY ("email") REFERENCES "my_team" ("email");

ALTER TABLE formation_log ADD FOREIGN KEY ("id_formation") REFERENCES "formation" ("id");


INSERT INTO parameter (code, name, description, value_par, id_user)
VALUES
('PR-001', 'LIMITE MINIMO CALCULAR DURACION', 'Límite inferior en minutos para calcular duración', '30', 1),
('PR-002', 'LIMITE MAXIMO CALCULAR DURACION', 'Límite superior en minutos para calcular duración', '130', 1),
('PR-003', 'PORCENTAJE CALCULO ASISTENCIA', 'Umbral en porcentaje para cálculo de asistencia', '0.7', 1);

