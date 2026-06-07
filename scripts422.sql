CREATE TABLE IF NOT EXISTS car (
    id SERIAL PRIMARY KEY,
    brand VARCHAR(100) NOT NULL,
    model VARCHAR(100) NOT NULL,
    price DECIMAL(15, 2) NOT NULL CHECK (price >= 0)
);

CREATE TABLE IF NOT EXISTS person (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT CHECK (age >= 0 AND age <= 150),
    has_driver_license BOOLEAN DEFAULT FALSE,
    car_id INT,
    CONSTRAINT fk_person_car FOREIGN KEY (car_id) REFERENCES car(id) ON DELETE SET NULL
);


COMMENT ON TABLE car IS 'Таблица с информацией об автомобилях';
COMMENT ON TABLE person IS 'Таблица с информацией о людях и их автомобилях';


INSERT INTO car (brand, model, price) VALUES ('Toyota', 'Camry', 2500000);
INSERT INTO car (brand, model, price) VALUES ('Honda', 'Accord', 2200000);
INSERT INTO car (brand, model, price) VALUES ('BMW', 'X5', 6000000);
INSERT INTO car (brand, model, price) VALUES ('Mercedes', 'E-Class', 5500000);

INSERT INTO person (name, age, has_driver_license, car_id) VALUES ('Иван', 25, TRUE, 1);
INSERT INTO person (name, age, has_driver_license, car_id) VALUES ('Петр', 30, TRUE, 1);
INSERT INTO person (name, age, has_driver_license, car_id) VALUES ('Мария', 22, TRUE, 2);
INSERT INTO person (name, age, has_driver_license, car_id) VALUES ('Анна', 19, FALSE, NULL);
INSERT INTO person (name, age, has_driver_license, car_id) VALUES ('Сергей', 35, TRUE, 3);
