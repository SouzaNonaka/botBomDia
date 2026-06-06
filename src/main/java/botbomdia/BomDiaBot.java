package botbomdia;

import io.github.cdimascio.dotenv.Dotenv;
import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.JDABuilder;

import java.time.Duration;
import java.time.ZonedDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public final class BomDiaBot {

    private BomDiaBot() {
    }

    public static void main(String[] args) throws InterruptedException {
        if (isDryRun(args)) {
            runDryRun();
            return;
        }

        BotConfig config = BotConfig.fromEnv(loadEnvironment());

        JDA jda = JDABuilder.createDefault(config.discordToken()).build();
        jda.awaitReady();

        ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor(runnable -> {
            Thread thread = new Thread(runnable, "bom-dia-scheduler");
            thread.setDaemon(false);
            return thread;
        });

        BomDiaService service = new BomDiaService(
                jda,
                config.channelId(),
                BomDiaMessages.defaultMessages());

        BomDiaScheduler scheduler = new BomDiaScheduler(
                config.zoneId(),
                config.hour(),
                config.maxRandomMinuteInclusive(),
                service::sendBomDia,
                executor);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            executor.shutdownNow();
            jda.shutdown();
        }));

        scheduler.scheduleNext();
    }

    private static Map<String, String> loadEnvironment() {
        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing()
                .load();

        Map<String, String> env = new HashMap<>(System.getenv());

        dotenv.entries().forEach(entry -> env.putIfAbsent(entry.getKey(), entry.getValue()));

        return env;
    }

    private static boolean isDryRun(String[] args) {
        return args.length > 0 && "--dry-run".equals(args[0]);
    }

    private static void runDryRun() {
        BotConfig config = BotConfig.fromEnvForDryRun(System.getenv());
        BomDiaMessages messages = BomDiaMessages.defaultMessages();
        ScheduledExecutorService executor = Executors.newSingleThreadScheduledExecutor();
        BomDiaScheduler scheduler = new BomDiaScheduler(
                config.zoneId(),
                config.hour(),
                config.maxRandomMinuteInclusive(),
                () -> {
                },
                executor);

        try {
            Duration delay = scheduler.delayUntilNextRun(ZonedDateTime.now(config.zoneId()));

            System.out.println("Modo dry-run: nenhuma mensagem sera enviada ao Discord.");
            System.out.println("Canal configurado: " + config.channelId());
            System.out.println("Janela diaria: " + config.hour() + ":00 ate "
                    + config.hour() + ":" + config.maxRandomMinuteInclusive());
            System.out.println("Exemplo de mensagem: " + messages.randomMessage());
            System.out.println("Proximo envio em aproximadamente " + delay.toMinutes() + " minuto(s).");
        } finally {
            executor.shutdownNow();
        }
    }
}