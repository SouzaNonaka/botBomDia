package botbomdia;

import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BomDiaSchedulerTest {

    private static final ZoneId ZONE = ZoneId.of("America/Sao_Paulo");

    @Test
    void schedulesForTodayWhenTimeHasNotPassed() {
        BomDiaScheduler scheduler = schedulerWithMinutes(15);
        ZonedDateTime now = ZonedDateTime.of(2026, 6, 6, 6, 0, 0, 0, ZONE);

        assertEquals(Duration.ofMinutes(75), scheduler.delayUntilNextRun(now));
    }

    @Test
    void schedulesForTomorrowWhenTimeAlreadyPassed() {
        BomDiaScheduler scheduler = schedulerWithMinutes(10, 20);
        ZonedDateTime now = ZonedDateTime.of(2026, 6, 6, 7, 30, 0, 0, ZONE);

        Duration expected = Duration.between(
                now,
                ZonedDateTime.of(2026, 6, 7, 7, 20, 0, 0, ZONE)
        );

        assertEquals(expected, scheduler.delayUntilNextRun(now));
    }

    @Test
    void schedulesForTomorrowAfterTaskRunsEvenWhenLaterMinuteIsAvailableToday() {
        BomDiaScheduler scheduler = schedulerWithMinutes(20);
        ZonedDateTime now = ZonedDateTime.of(2026, 6, 6, 7, 10, 0, 0, ZONE);

        Duration expected = Duration.between(
                now,
                ZonedDateTime.of(2026, 6, 7, 7, 20, 0, 0, ZONE)
        );

        assertEquals(expected, scheduler.delayUntilNextRunAfterTaskRun(now));
    }

    @Test
    void rejectsInvalidHour() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new BomDiaScheduler(ZONE, 24, 30, () -> {
                }, executor(), () -> 0)
        );
    }

    @Test
    void rejectsGeneratedMinuteOutsideAllowedRange() {
        BomDiaScheduler scheduler = new BomDiaScheduler(
                ZONE,
                7,
                30,
                () -> {
                },
                executor(),
                () -> 31
        );

        ZonedDateTime now = ZonedDateTime.of(2026, 6, 6, 6, 0, 0, 0, ZONE);

        assertThrows(IllegalStateException.class, () -> scheduler.delayUntilNextRun(now));
    }

    private static BomDiaScheduler schedulerWithMinutes(int... minutes) {
        AtomicInteger index = new AtomicInteger();

        return new BomDiaScheduler(
                ZONE,
                7,
                30,
                () -> {
                },
                executor(),
                () -> minutes[index.getAndIncrement()]
        );
    }

    private static ScheduledExecutorService executor() {
        return Executors.newSingleThreadScheduledExecutor();
    }
}
