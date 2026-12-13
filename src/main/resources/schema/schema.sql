DROP TABLE IF EXISTS parking_occupancy;
DROP TABLE IF EXISTS vehicle;
DROP TABLE IF EXISTS parking_lot;

CREATE TABLE parking_lot (
    lot_id    VARCHAR(50)  PRIMARY KEY,
    location  VARCHAR(255),
    capacity  INT,
    occupied  INT
);

CREATE TABLE vehicle (
    plate_no   VARCHAR(20) PRIMARY KEY,
    type       VARCHAR(20),
    owner_name VARCHAR(100)
);

CREATE TABLE parking_occupancy (
    occupancy_id  VARCHAR(36) PRIMARY KEY,
    lot_id        VARCHAR(50),
    license_plate VARCHAR(20),
    entry_time    TIMESTAMP WITH TIME ZONE,
    exit_time     TIMESTAMP WITH TIME ZONE
);