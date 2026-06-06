package botbomdia;

import org.junit.jupiter.api.Test;

import java.time.ZoneId;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BotConfigTest {

    @Test
    void loadsRequiredTokenAndDefaults() {
        Map<String, String> env = new HashMap<>();
        env.put("DISCORD_TOKEN", "token-de-teste");

        BotConfig config = BotConfig.fromEnv(env);

        assertEquals("token-de-teste", config.discordToken());
        assertEquals(BotConfig.DEFAULT_CHANNEL_ID, config.channelId());
        assertEquals(BotConfig.DEFAULT_ZONE_ID, config.zoneId());
        assertEquals(BotConfig.DEFAULT_HOUR, config.hour());
        assertEquals(BotConfig.DEFAULT_MAX_RANDOM_MINUTE, config.maxRandomMinuteInclusive());
    }

    @Test
    void loadsOptionalValues() {
        Map<String, String> env = new HashMap<>();
        env.put("DISCORD_TOKEN", "token-de-teste");
        env.put("BOM_DIA_CHANNEL_ID", "123");
        env.put("BOM_DIA_TIMEZONE", "UTC");
        env.put("BOM_DIA_HOUR", "8");
        env.put("BOM_DIA_MAX_RANDOM_MINUTE", "45");

        BotConfig config = BotConfig.fromEnv(env);

        assertEquals("123", config.channelId());
        assertEquals(ZoneId.of("UTC"), config.zoneId());
        assertEquals(8, config.hour());
        assertEquals(45, config.maxRandomMinuteInclusive());
    }

    @Test
    void rejectsMissingToken() {
        assertThrows(IllegalArgumentException.class, () -> BotConfig.fromEnv(new HashMap<>()));
    }

    @Test
    void dryRunDoesNotRequireToken() {
        BotConfig config = BotConfig.fromEnvForDryRun(new HashMap<>());

        assertEquals("dry-run-token", config.discordToken());
        assertEquals(BotConfig.DEFAULT_CHANNEL_ID, config.channelId());
    }

    @Test
    void rejectsInvalidHour() {
        Map<String, String> env = new HashMap<>();
        env.put("DISCORD_TOKEN", "token-de-teste");
        env.put("BOM_DIA_HOUR", "25");

        assertThrows(IllegalArgumentException.class, () -> BotConfig.fromEnv(env));
    }
}
