CREATE TABLE IF NOT EXISTS movie (
    id           BIGINT AUTO_INCREMENT PRIMARY KEY,
    title        VARCHAR(200) NOT NULL,
    genre        VARCHAR(100) NOT NULL,
    duration_min INT          NOT NULL
);

CREATE TABLE IF NOT EXISTS screening (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    movie_id   BIGINT         NOT NULL,
    start_time TIMESTAMP      NOT NULL,
    price      DECIMAL(10, 2) NOT NULL,
    capacity   INT            NOT NULL,
    FOREIGN KEY (movie_id) REFERENCES movie (id)              -- 1:N  Movie -> Screening
);

CREATE TABLE IF NOT EXISTS booking (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    customer_name VARCHAR(100) NOT NULL,
    created_at    TIMESTAMP    NOT NULL
);

CREATE TABLE IF NOT EXISTS booking_screening (                -- N:M  Booking <-> Screening (1 ticket per row)
    booking_id   BIGINT NOT NULL,
    screening_id BIGINT NOT NULL,
    PRIMARY KEY (booking_id, screening_id),
    FOREIGN KEY (booking_id)   REFERENCES booking (id),
    FOREIGN KEY (screening_id) REFERENCES screening (id)
);
