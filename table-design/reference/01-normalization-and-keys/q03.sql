CREATE TABLE students (
    student_id SERIAL PRIMARY KEY,
    name       TEXT NOT NULL
);

CREATE TABLE courses (
    course_id  SERIAL PRIMARY KEY,
    title      TEXT NOT NULL
);

CREATE TABLE enrollments (
    student_id   INTEGER NOT NULL REFERENCES students(student_id),
    course_id    INTEGER NOT NULL REFERENCES courses(course_id),
    enrolled_at  TIMESTAMP NOT NULL DEFAULT now(),
    PRIMARY KEY (student_id, course_id)
);
