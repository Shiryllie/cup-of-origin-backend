
TRUNCATE TABLE ratings RESTART IDENTITY CASCADE;
TRUNCATE TABLE roasters RESTART IDENTITY CASCADE;
TRUNCATE TABLE origins RESTART IDENTITY CASCADE;
TRUNCATE TABLE coffees RESTART IDENTITY CASCADE;
TRUNCATE TABLE users RESTART IDENTITY CASCADE;


INSERT INTO roasters (name, location)
VALUES ('Coffee Collective', 'Denmark'),
       ('Square Mile Coffee Roasters', 'UK'),
       ('The Barn', 'Germany');

INSERT INTO origins (country, region, farm)
VALUES ('Ethiopia', 'Yirgacheffe', 'Farm A'),
       ('Colombia', 'Huila', 'Finca La Esperanza'),
       ('Brazil', 'Minas Gerais', 'Farm B');

INSERT INTO coffees (name, description, roaster_id, origin_id)
VALUES ('Ethiopian Light', 'Floral, citrus, bright', 1, 1),
       ('Huila Roast', 'Chocolate, nutty, balanced', 2, 2),
       ('Minas Classic', 'Smooth, chocolate, sweet', 3, 3);

INSERT INTO users (name, email, password, role)
VALUES ('John Doe', 'john.doe@example.com', 'password1', 'ADMIN');
--
INSERT INTO users (name, email, password, role)
VALUES ('Jane Smith', 'jane.smith@example.com', 'password2', 'USER');