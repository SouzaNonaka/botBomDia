package botbomdia;

import net.dv8tion.jda.api.JDA;
import net.dv8tion.jda.api.entities.channel.concrete.TextChannel;

import java.util.Objects;

public final class BomDiaService {

    private final JDA jda;
    private final String channelId;
    private final BomDiaMessages messages;

    public BomDiaService(JDA jda, String channelId, BomDiaMessages messages) {
        this.jda = Objects.requireNonNull(jda, "jda");
        this.channelId = Objects.requireNonNull(channelId, "channelId");
        this.messages = Objects.requireNonNull(messages, "messages");
    }

    public void sendBomDia() {
        TextChannel channel = jda.getTextChannelById(channelId);

        if (channel == null) {
            System.err.println("Canal nao encontrado: " + channelId);
            return;
        }

        channel.sendMessage(messages.randomMessage()).queue();
    }
}
