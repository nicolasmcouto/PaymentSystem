CREATE TABLE users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(100),
    last_name VARCHAR(100),
    document VARCHAR(50) UNIQUE,
    email VARCHAR(100) UNIQUE,
    password VARCHAR(255),
    balance DECIMAL(19,2),
    user_type VARCHAR(50)
);

CREATE TABLE transactions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    ammount DECIMAL(19,2),
    sender_id BIGINT,
    reciver_id BIGINT,
    timestamp DATETIME,

    CONSTRAINT fk_sender FOREIGN KEY (sender_id) REFERENCES users(id),
    CONSTRAINT fk_reciver FOREIGN KEY (reciver_id) REFERENCES users(id)
);