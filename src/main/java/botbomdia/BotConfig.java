package botbomdia;

import java.time.ZoneId;
import java.util.Map;

public final class BotConfig {

    static final String DEFAULT_CHANNEL_ID = "204354805307670539";
    static final ZoneId DEFAULT_ZONE_ID = ZoneId.of("America/Sao_Paulo");
    static final int DEFAULT_HOUR = 7;
    static final int DEFAULT_MAX_RANDOM_MINUTE = 30;

    private final String discordToken;
    private final String channelId;
    private final ZoneId zoneId;
    private final int hour;
    private final int maxRandomMinuteInclusive;

    private BotConfig(
            String discordToken,
            String channelId,
            ZoneId zoneId,
            int hour,
            int maxRandomMinuteInclusive
    ) {
        this.discordToken = discordToken;
        this.channelId = channelId;
        this.zoneId = zoneId;
        this.hour = hour;
        this.maxRandomMinuteInclusive = maxRandomMinuteInclusive;
    }

    public static BotConfig fromEnv(Map<String, String> env) {
        String token = required(env, "DISCORD_TOKEN");

        return fromEnv(env, token);
    }

    public static BotConfig fromEnvForDryRun(Map<String, String> env) {
        String token = valueOrDefault(env, "DISCORD_TOKEN", "dry-run-token");

        return fromEnv(env, token);
    }

    private static BotConfig fromEnv(Map<String, String> env, String token) {
        String channelId = valueOrDefault(env, "BOM_DIA_CHANNEL_ID", DEFAULT_CHANNEL_ID);
        ZoneId zoneId = ZoneId.of(valueOrDefault(env, "BOM_DIA_TIMEZONE", DEFAULT_ZONE_ID.getId()));
        int hour = intValueOrDefault(env, "BOM_DIA_HOUR", DEFAULT_HOUR);
        int maxMinute = intValueOrDefault(env, "BOM_DIA_MAX_RANDOM_MINUTE", DEFAULT_MAX_RANDOM_MINUTE);

        if (hour < 0 || hour > 23) {
            throw new IllegalArgumentException("BOM_DIA_HOUR deve estar entre 0 e 23.");
        }

        if (maxMinute < 0 || maxMinute > 59) {
            throw new IllegalArgumentException("BOM_DIA_MAX_RANDOM_MINUTE deve estar entre 0 e 59.");
        }

        return new BotConfig(token, channelId, zoneId, hour, maxMinute);
    }

    public String discordToken() {
        return discordToken;
    }

    public String channelId() {
        return channelId;
    }

    public ZoneId zoneId() {
        return zoneId;
    }

    public int hour() {
        return hour;
    }

    public int maxRandomMinuteInclusive() {
        return maxRandomMinuteInclusive;
    }

    private static String required(Map<String, String> env, String name) {
        String value = env.get(name);

        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException("Variavel de ambiente obrigatoria ausente: " + name);
        }

        return value;
    }

    private static String valueOrDefault(Map<String, String> env, String name, String defaultValue) {
        String value = env.get(name);

        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }

        return value;
    }

    private static int intValueOrDefault(Map<String, String> env, String name, int defaultValue) {
        String value = env.get(name);

        if (value == null || value.trim().isEmpty()) {
            return defaultValue;
        }

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(name + " deve ser um numero inteiro.", exception);
        }
    }
}
