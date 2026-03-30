-- Seed script for testing multiple table mappings and N+1 cases

-- 1. Insert Departments
INSERT INTO departments (name) VALUES ('Engineering');
INSERT INTO departments (name) VALUES ('HR');
INSERT INTO departments (name) VALUES ('Sales');
INSERT INTO departments (name) VALUES ('Marketing');

-- 2. Insert Addresses (1-to-1)
INSERT INTO addresses (street, city) VALUES ('123 Main St', 'New York');
INSERT INTO addresses (street, city) VALUES ('456 Elm St', 'Los Angeles');
INSERT INTO addresses (street, city) VALUES ('789 Oak St', 'Chicago');
INSERT INTO addresses (street, city) VALUES ('101 Pine St', 'Houston');

-- 3. Insert Employees (assigned to department and address)
INSERT INTO employees (name, email, department_id, address_id) VALUES ('John Doe', 'john.doe@example.com', 1, 1);
INSERT INTO employees (name, email, department_id, address_id) VALUES ('Jane Smith', 'jane.smith@example.com', 2, 2);
INSERT INTO employees (name, email, department_id, address_id) VALUES ('Alice Johnson', 'alice.j@example.com', 1, 3);
INSERT INTO employees (name, email, department_id, address_id) VALUES ('Bob Brown', 'bob.b@example.com', 3, 4);

-- 4. Insert Projects (Many-to-Many)
INSERT INTO projects (title) VALUES ('Spring Boot Migration');
INSERT INTO projects (title) VALUES ('AWS Deployment');
INSERT INTO projects (title) VALUES ('Annual Retreat Planning');

-- 5. Insert Employee-Project relationships (Many-to-Many Join Table)
-- John works on Migration and AWS
INSERT INTO employee_project (employee_id, project_id) VALUES (1, 1);
INSERT INTO employee_project (employee_id, project_id) VALUES (1, 2);
-- Alice works on Migration
INSERT INTO employee_project (employee_id, project_id) VALUES (3, 1);
-- Jane works on Retreat
INSERT INTO employee_project (employee_id, project_id) VALUES (2, 3);
