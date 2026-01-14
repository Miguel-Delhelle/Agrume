-- =========================================================
-- ENUM-LIKE COLUMNS AS VARCHAR
-- =========================================================

-- We use VARCHAR for all enums for JPA simplicity

-- AcademicUnitType: Faculty, School, College, Institute, Other
-- DegreeProgramType: Bachelor, Master, Doctorate, Other
-- SessionType: Lecture, Tutorial, Seminar, Lab, Practical, Workshop, Exam, Assessment, Special
-- BuildingType: Academic, Administrative, Research, Residential, Sports, Library, StudentServices, TechnicalServices, Other
-- SpaceType: see full list in comment
-- SpaceCategory: ROOM, CIRCULATION, TECHNICAL

-- =========================================================
-- CAMPUS
-- =========================================================
CREATE TABLE campus (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,

    city VARCHAR(255) NOT NULL,
    location TEXT,
    latitude DOUBLE PRECISION,
    longitude DOUBLE PRECISION
);

-- =========================================================
-- BUILDING
-- =========================================================
CREATE TABLE building (
    id SERIAL PRIMARY KEY,
    campus_id INT NOT NULL REFERENCES campus(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) NOT NULL,
    year_of_construction INT,
    type VARCHAR(50) NOT NULL  -- BuildingType
);

-- =========================================================
-- SPACE (flattened table for Room, CirculationSpace, TechnicalSpace)
-- =========================================================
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

    -- Circulation-specific attributes
    surface_area DOUBLE PRECISION,

    -- Technical-specific attributes
    restricted BOOLEAN
);

-- =========================================================
-- USER
-- =========================================================

CREATE TABLE user_ (
    id SERIAL PRIMARY KEY,
    first_name VARCHAR(50) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    email VARCHAR(63) NOT NULL,
    hashed_password VARCHAR(127) NOT NULL
);

-- =========================================================
-- ACADEMIC UNIT
-- =========================================================
CREATE TABLE academic_unit (
    id SERIAL PRIMARY KEY,
    type VARCHAR(50) NOT NULL,  -- AcademicUnitType
    name VARCHAR(255) NOT NULL,
    short_name VARCHAR(50),
    head_user_id INT REFERENCES user_(id) ON DELETE SET NULL
);

-- =========================================================
-- DEPARTMENT
-- =========================================================
CREATE TABLE department (
    id SERIAL PRIMARY KEY,
    academic_unit_id INT REFERENCES academic_unit(id) ON DELETE SET NULL,
    name VARCHAR(255) NOT NULL,
    staff_count INT,
    head_user_id INT REFERENCES user_(id) ON DELETE SET NULL
);

-- =========================================================
-- DEGREE PROGRAM
-- =========================================================
CREATE TABLE degree_program (
    id SERIAL PRIMARY KEY,
    academic_unit_id INT NOT NULL REFERENCES academic_unit(id) ON DELETE CASCADE,
    field VARCHAR(255) NOT NULL,
    type VARCHAR(20) NOT NULL,  -- DegreeProgramType
    major VARCHAR(255) NOT NULL,
    specialization VARCHAR(255),  -- nullable for simple degree programs
    director_user_id INT REFERENCES user_(id) ON DELETE SET NULL
);

-- =========================================================
-- COURSE
-- =========================================================
CREATE TABLE course (
    id SERIAL PRIMARY KEY,
    degree_program_id INT REFERENCES degree_program(id) ON DELETE CASCADE,
    name VARCHAR(255) NOT NULL,
    code VARCHAR(50) NOT NULL,
    professor_user_id INT REFERENCES user_(id) ON DELETE SET NULL
);

-- =========================================================
-- DEPARTMENT <-> COURSE many-to-many
-- =========================================================
CREATE TABLE department_course (
    department_id INT NOT NULL REFERENCES department(id) ON DELETE CASCADE,
    course_id INT NOT NULL REFERENCES course(id) ON DELETE CASCADE,
    PRIMARY KEY(department_id, course_id)
);

CREATE TABLE department_degree_program (
    department_id INT NOT NULL REFERENCES department(id) ON DELETE CASCADE,
    degree_program_id INT NOT NULL REFERENCES degree_program(id) ON DELETE CASCADE,
    PRIMARY KEY(department_id, degree_program_id)
);

CREATE TABLE department_building (
    department_id INT NOT NULL REFERENCES department(id) ON DELETE CASCADE,
    building_id INT NOT NULL REFERENCES building(id) ON DELETE CASCADE,
    PRIMARY KEY(department_id, building_id)
);

-- =========================================================
-- SESSION
-- =========================================================
CREATE TABLE session (
    id SERIAL PRIMARY KEY,
    course_id INT NOT NULL REFERENCES course(id) ON DELETE CASCADE,
    type VARCHAR(20) NOT NULL,  -- SessionType
    start_time TIMESTAMP NOT NULL,
    end_time TIMESTAMP NOT NULL
);

-- =========================================================
-- SESSION <-> SPACE many-to-many
-- =========================================================
CREATE TABLE session_space (
    session_id INT NOT NULL REFERENCES session(id) ON DELETE CASCADE,
    space_id INT NOT NULL REFERENCES space(id) ON DELETE CASCADE,
    PRIMARY KEY(session_id, space_id)
);

-- =========================================================
-- OPTIONAL ADDITIONAL INDEXES
-- =========================================================
CREATE INDEX idx_building_campus ON building(campus_id);
CREATE INDEX idx_space_building ON space(building_id);
CREATE INDEX idx_department_unit ON department(academic_unit_id);
CREATE INDEX idx_degree_program_unit ON degree_program(academic_unit_id);
CREATE INDEX idx_course_degree_program ON course(degree_program_id);
CREATE INDEX idx_session_course ON session(course_id);


-- need domain constraints