# Unit Test Results

**Result: 15 tests, 15 passed, 0 failed, 0 errors, 0 skipped — BUILD SUCCESS**

Run with:

```text
mvnw.cmd clean test
```

Environment: Java 17, Spring Boot 4.2.0, JUnit 5, Mockito, AssertJ.

## SmartParkServiceImplTest (service layer, 9 tests)

Unit tests with mocked repositories (no database).

| Test | What it checks | Result |
|---|---|---|
| `createLot_startsWithZeroOccupied` | A new lot is saved with `occupied = 0` | ✅ Passed |
| `getLot_unknownId_throwsNotFound` | Unknown lot ID throws `NotFoundException` | ✅ Passed |
| `registerVehicle_duplicatePlate_throwsConflict` | Duplicate plate throws `ConflictException` and nothing is saved | ✅ Passed |
| `checkIn_addsOccupancy` | Check-in increases `occupied` by 1 and records the entry time | ✅ Passed |
| `checkIn_fullLot_throwsConflict` | Full lot throws "is full" and `occupied` is unchanged | ✅ Passed |
| `checkIn_alreadyParked_throwsConflict` | Parked vehicle can't check in again | ✅ Passed |
| `checkIn_unknownVehicle_throwsNotFound` | Unregistered vehicle throws `NotFoundException` | ✅ Passed |
| `checkOut_removesOccupancyAndSetsExitTime` | Check-out decreases `occupied` by 1 and sets the exit time | ✅ Passed |
| `checkOut_notParked_throwsConflict` | Vehicle that isn't parked throws "not parked" | ✅ Passed |

## SmartParkControllerTest (web layer, 5 tests)

HTTP requests through MockMvc with the service mocked.

| Test | What it checks | Result |
|---|---|---|
| `createLot_valid_returns201` | Valid lot returns `201` with the lot in `data` | ✅ Passed |
| `createLot_missingFields_returns400` | Empty body returns `400` with `location` and `capacity` errors; service not called | ✅ Passed |
| `registerVehicle_invalidOwnerName_returns400` | Owner name with digits returns `400` | ✅ Passed |
| `registerVehicle_unknownType_returns400` | Unknown vehicle type (`BUS`) returns `400` | ✅ Passed |
| `getLot_unknownId_returns404` | Unknown lot returns `404` with the message and no stack trace | ✅ Passed |

## FranciscoramosApplicationTests (1 test)

| Test | What it checks | Result |
|---|---|---|
| `contextLoads` | The full application starts, including loading `data.sql` | ✅ Passed |

## Maven output

```text
[INFO] Tests run: 5, Failures: 0, Errors: 0, Skipped: 0 -- in com.smartpark.exam.franciscoramos.controller.SmartParkControllerTest
[INFO] Tests run: 1, Failures: 0, Errors: 0, Skipped: 0 -- in com.smartpark.exam.franciscoramos.FranciscoramosApplicationTests
[INFO] Tests run: 9, Failures: 0, Errors: 0, Skipped: 0 -- in com.smartpark.exam.franciscoramos.service.SmartParkServiceImplTest
[INFO] Tests run: 15, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```
