CREATE TABLE employees (
    employee_id SERIAL PRIMARY KEY,
    name        TEXT NOT NULL,
    manager_id  INTEGER REFERENCES employees(employee_id) ON DELETE SET NULL,
    CHECK (manager_id <> employee_id)
);
