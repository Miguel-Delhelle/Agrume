-- Note: this SQL script isn't made to be ran in a relational database instance, because JPA automatically generates the database schema for persistence based on annotation in the code
-- This script is just for listing the tables for entities and relations between them defined in the model
-- as an SQL schema


-- We use VARCHAR() for all enum types for JPA simplicity
-- AcademicUnitType: Faculty, School, College, Institute, Other
-- DegreeProgramType: Bachelor, Master, Doctorate, Other
-- SessionType: Lecture, Tutorial, Seminar, Lab, Practical, Workshop, Exam, Assessment, Special
-- BuildingType: Academic, Administrative, Research, Residential, Sports, Library, StudentServices, TechnicalServices, Other
-- SpaceType: *a lot*
           -- (Rooms) LectureHall, Classroom, SeminarRoom, TutorialRoom, Lab, ComputerLab, Studio, Workshop, Office, MeetingRoom, ConferenceRoom, Auditorium, ExhibitionSpace, Theatre, Cinema, LibraryRoom, StudyRoom, Lounge, Cafeteria, Kitchen, Shop, LockerRoom, Restroom,
           -- (Technical) Storage, ServerRoom, MaintenanceRoom,
           -- (Circulation) Hall, Hallway, Staircase, Elevator, Balcony,
           -- Other
-- SpaceCategory: ROOM, CIRCULATION, TECHNICAL



-- Resource (spatial, physical) entity tables:

-- FR: Campus
CREATE TABLE campus (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,

    city VARCHAR(255) NOT NULL,
    location TEXT,
    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION
);

-- FR: Bâtiment
CREATE TABLE building (
    id SERIAL PRIMARY KEY,
    campus_id INT NOT NULL REFERENCES campus(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) NOT NULL,
    year_of_construction INT,
    type VARCHAR(50) NOT NULL  -- BuildingType
);

-- FR: Espace (peut être une salle, une espace technique comme un placard ou une espace de maintenance, ou un espace de circulation comme un couloir, un hall, des escaliers, un ascenseur, un balcon, etc)
CREATE TABLE space (
    id SERIAL PRIMARY KEY,
    building_id INT NOT NULL REFERENCES building(id) ON DELETE CASCADE,
    floor INT,
    number INT,
    location TEXT,
    note TEXT,
    category VARCHAR(20) NOT NULL, -- ROOM, CIRCULATION, TECHNICAL
    type VARCHAR(50), -- SpaceType

    -- Room-specific attributes
    capacity INT,
    wheelchair_access BOOLEAN,

    -- Circulation space specific attributes
    surface_area DOUBLE PRECISION,

    -- Technical space specific attributes
    restricted BOOLEAN
);




-- User table
-- FR: Utilisateur
CREATE TABLE user_ (
    id SERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL, -- Role (enum type)
    email VARCHAR(63) NOT NULL,
    hashed_password VARCHAR(127) NOT NULL
);




-- Academic entity tables:

-- FR: Composante (ex: Faculté des Sciences)
CREATE TABLE academic_unit (
    id SERIAL PRIMARY KEY,
    type VARCHAR(50) NOT NULL,  -- AcademicUnitType
    name VARCHAR(255) NOT NULL,
    short_name VARCHAR(50),
    head_user_id INT REFERENCES user_(id) ON DELETE SET NULL
);

-- FR: Département (ex: Informatique)
CREATE TABLE department (
    id SERIAL PRIMARY KEY,
    academic_unit_id INT REFERENCES academic_unit(id) ON DELETE SET NULL,
    name VARCHAR(255) NOT NULL,
    staff_count INT,
    head_user_id INT REFERENCES user_(id) ON DELETE SET NULL
);

-- FR: Formation spécifique (ex: Master 2 + spécialisation ou "parcours" "Intégration de Compétences")
CREATE TABLE degree_program (
    id SERIAL PRIMARY KEY,
    academic_unit_id INT NOT NULL REFERENCES academic_unit(id) ON DELETE CASCADE,
    field VARCHAR(255) NOT NULL,
    type VARCHAR(20) NOT NULL,  -- DegreeProgramType
    major VARCHAR(255) NOT NULL,
    specialization VARCHAR(255),  -- nullable for simple degree programs
    director_user_id INT REFERENCES user_(id) ON DELETE SET NULL
);

-- FR: Enseignement (ex: HAI932I - Technologies du Web Avancées)
CREATE TABLE course (
    id SERIAL PRIMARY KEY,
    degree_program_id INT REFERENCES degree_program(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) NOT NULL,
    professor_user_id INT REFERENCES user_(id) ON DELETE SET NULL
);



-- Associations between entities

-- FR: association Département - Enseignement (certains enseignements sont sous la "responsabilité" de ou assurés/proposés/gérés par un voire plusieurs départements d'une université)
CREATE TABLE department_course (
    department_id INT NOT NULL REFERENCES department(id) ON DELETE CASCADE,
    course_id INT NOT NULL REFERENCES course(id) ON DELETE CASCADE,
    PRIMARY KEY(department_id, course_id)
);

-- FR: association Département - Formation (similaire aux enseignements, les formations sont gérés par des départements)
CREATE TABLE department_degree_program (
    department_id INT NOT NULL REFERENCES department(id) ON DELETE CASCADE,
    degree_program_id INT NOT NULL REFERENCES degree_program(id) ON DELETE CASCADE,
    PRIMARY KEY(department_id, degree_program_id)
);

-- FR: association Département - Bâtiment (Un Département opère ou gère un ou plusieurs Bâtiments de campus)
-- C'est la relation "exploite" proposée du sujet
CREATE TABLE department_building (
    department_id INT NOT NULL REFERENCES department(id) ON DELETE CASCADE,
    building_id INT NOT NULL REFERENCES building(id) ON DELETE CASCADE,
    PRIMARY KEY(department_id, building_id)
);

-- FR: Créneau de module d'enseignement
CREATE TABLE session (
    id SERIAL PRIMARY KEY,
    course_id INT NOT NULL REFERENCES course(id) ON DELETE CASCADE,
    type VARCHAR(20) NOT NULL,  -- SessionType
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL
);

-- FR: Association Créneau - Espace (Salle)
CREATE TABLE session_space (
    session_id INT NOT NULL REFERENCES session(id) ON DELETE CASCADE,
    space_id INT NOT NULL REFERENCES space(id) ON DELETE CASCADE,
    PRIMARY KEY(session_id, space_id)
);


-- with some domain constraints for VARCHARs that translate to enum types in Java