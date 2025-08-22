
CREATE TABLE s7.s7_url_details (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    creation_time BIGINT NOT NULL,
    modified_time BIGINT NOT NULL,
    long_url VARCHAR(2048) NOT NULL,
    short_code VARCHAR(8) NULL,
    expiry_time BIGINT,
    UNIQUE KEY uq_short_code (short_code)
);

ALTER TABLE s7_url_details AUTO_INCREMENT = 1000000000;

CREATE INDEX idx_long_url ON s7.s7_url_details(long_url);
