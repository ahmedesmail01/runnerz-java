CREATE TABLE IF NOT EXISTS RUN (
    id SERIAL,
    title VARCHAR(259) NOT NULL,
    started_on timeStamp NOT NULL,
    completed_on timeStamp NOT NULL,
    miles INT NOT NULL,
    location VARCHAR(259) NOT NULL,
    version INT,
    PRIMARY KEY (id)
);