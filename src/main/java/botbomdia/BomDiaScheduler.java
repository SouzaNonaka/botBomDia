package botbomdia;

import java.time.Duration;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Objects;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.function.IntSupplier;

public final class BomDiaScheduler {

    private final ZoneId zoneId;
    private final int hour;
    private final int maxRandomMinuteInclusive;
    private final Runnable task;
    private final ScheduledExecutorService executor;
    private final IntSupplier minuteSupplier;

    public BomDiaScheduler(
            ZoneId zoneId,
            int hour,
            int maxRandomMinuteInclusive,
            Runnable task,
            ScheduledExecutorService executor
    ) {
        this(
                zoneId,
                hour,
                maxRandomMinuteInclusive,
                task,
                executor,
                () -> ThreadLocalRandom.current().nextInt(maxRandomMinuteInclusive + 1)
        );
    }

    BomDiaScheduler(
            ZoneId zoneId,
            int hour,
            int maxRandomMinuteInclusive,
            Runnable task,
            ScheduledExecutorService executor,
            IntSupplier minuteSupplier
    ) {
        if (hour < 0 || hour > 23) {
            throw new IllegalArgumentException("Hora deve estar entre 0 e 23.");
        }

        if (maxRandomMinuteInclusive < 0 || maxRandomMinuteInclusive > 59) {
            throw new IllegalArgumentException("Minuto maximo deve estar entre 0 e 59.");
        }

        this.zoneId = Objects.requireNonNull(zoneId, "zoneId");
        this.hour = hour;
        this.maxRandomMinuteInclusive = maxRandomMinuteInclusive;
        this.task = Objects.requireNonNull(task, "task");
        this.executor = Objects.requireNonNull(executor, "executor");
        this.minuteSupplier = Objects.requireNonNull(minuteSupplier, "minuteSupplier");
    }

    public void scheduleNext() {
        scheduleNext(false);
    }

    private void scheduleNext(boolean afterTaskRun) {
        ZonedDateTime now = ZonedDateTime.now(zoneId);
        Duration delay = afterTaskRun
                ? delayUntilNextRunAfterTaskRun(now)
                : delayUntilNextRun(now);

        executor.schedule(() -> {
            try {
                task.run();
            } finally {
                scheduleNext(true);
            }
        }, delay.getSeconds(), TimeUnit.SECONDS);
    }

    Duration delayUntilNextRun(ZonedDateTime now) {
        ZonedDateTime nextRun = scheduledTimeFor(now, nextMinute());

        if (nextRun.isBefore(now)) {
            nextRun = scheduledTimeFor(now.plusDays(1), nextMinute());
        }

        return Duration.between(now, nextRun);
    }

    Duration delayUntilNextRunAfterTaskRun(ZonedDateTime now) {
        ZonedDateTime nextRun = scheduledTimeFor(now.plusDays(1), nextMinute());

        return Duration.between(now, nextRun);
    }

    private ZonedDateTime scheduledTimeFor(ZonedDateTime reference, int minute) {
        return reference
                .withHour(hour)
                .withMinute(minute)
                .withSecond(0)
                .withNano(0);
    }

    private int nextMinute() {
        int minute = minuteSupplier.getAsInt();

        if (minute < 0 || minute > maxRandomMinuteInclusive) {
            throw new IllegalStateException("Minuto aleatorio invalido: " + minute);
        }

        return minute;
    }
}
