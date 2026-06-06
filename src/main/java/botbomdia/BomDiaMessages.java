package botbomdia;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.IntSupplier;

public final class BomDiaMessages {

    static final int RARE_MESSAGE_CHANCE = 1_000;
    static final String RARE_MESSAGE = "bom di- o que? O QUE É ISSO?? Evernight ULTRA HYPER MEGA SUPER RARA apareceu!!! Caramba, uma chance de 1 em 1000, deve ser um dia especial hoje.\n"
            + "https://tenor.com/jSd1QsPmyId.gif";

    static final List<String> DEFAULT_MESSAGES = Collections.unmodifiableList(Arrays.asList(
            "Bom dia.",
            "Bom dia, hoje será melhor do que ontem!",
            "Bom dia galera! Vamos que vamos! Deus abençoe a todos. Mais um dia guerreiros, vamos! Vamos que vamos guerreiros! HADOUUUUUUUUUUUUKEN! SHOOOOOOOOOOOOOOOOOOOOOOOOOOOORYUKEN!",
            "Bom dia, o dólar subiu novamente!",
            "Bom dia, ter medo não é algo ruim, é o medo que te levou tão longe",
            "Bom dia, +1 -1",
            "Bom dia, não desista!",
            "Bom dia, você não tem inimigos.",
            "Bom dia, para aqueles que não acreditam em si mesmo, trabalho duro não vale de nada.",
            "Bom dia, nada é tão doloroso para a mente humana como uma grande mudança repentina.",
            "Bom dia, a música do dia é: https://www.youtube.com/watch?v=Usg9ztc4e0E",
            "Bom dia, aqueles que não sabem o que é o amor comparam-no a beleza. Aqueles que desejam saber o que é o amor comparam-no a feiura.",
            "Bom dia, estou cansado.",
            "Bom dia, como posso ser feliz sabendo que lula e bolsonaro existem?",
            "Bom dia, quem odeia a si mesmo, nunca será capaz de amar e confiar nos outros.",
            "Bom dia, enquanto você não desistir, tudo é possível.",
            "Bom dia, a bebida é o melhor remédio que existe.",
            "Bom dia, viu o Henrique? não dê nem água!",
            "Bom dia, do ódio nada nascerá",
            "Bom dia, você sabia que nem toras as corujas são noturnas? Algumas espécies como a Coruja-das-neves costumam caçar durante o dia.",
            "Bom dia, ''as pessoas podem mudar, né?''",
            "Bom dia, seja honesto com seus sentimentos e consigo mesmo.",
            "Bom dia, aproveite os bons momentos e vá comer com a sua família",
            "Bom dia, não acredite em você, acredite em mim que acredita em você!",
            "Bom dia! O sol já nasceu lá na fazendinha🎵",
            "Bom dia, todo homem é escravo de algo.",
            "Bom dia, Você sabia que as coruhjas vvoam quase sem fazer barulho? As penas das corujas possuem uma estrutura especial que reduz o ruído do voo, permitindo que se aproximem das presas silenciosamente.",
            "Bom dia, ''I hope that someday, you'll be reunited with the one you cherish.''",
            "Bom dia, a música do dia é: https://youtu.be/r3Pr1_v7hsw",
            "Bom dia, a música do dia é: https://youtu.be/kijpcUv-b8M",
            "Bom dia, a música do dia é: https://www.youtube.com/watch?v=dQw4w9WgXcQ",
            "Bom dia, a música do dia é: https://youtu.be/-kpHrSd2wOc",
            "Bom dia. O conselho dos pombos ainda não tomou uma decisão.",
            "Bom dia, a música do dia é: https://youtu.be/Uv67h_E7xsM",
            "Bom dia, vai ficar tudo bem.",
            "Bom dia, mas pra quem? Nessa economia?",
            "Bom dia, a música do dia é: https://youtu.be/P5ZJui3aPoQ",
            "Bom dia, esqueça o passado, não se preocupe com o futuro, concentre-se no presente.",
            "Bom dia, não se engane com um sorriso, o Fabricio mama rindo",
            "Bom dia, cada dia mais perto do último dia",
            "Bom dia, você é uma RÉPLICA",
            "Bom dia, tatakae.",
            "Bom dia, o lol tem que acabar.",
            "Bom dia, está um dia lindo, assim como seus olhos marrom bombom.",
            "Bom dia, a música do dia é: https://youtu.be/hAJsE5y12hY",
            "Bom dia, a música do dia é´: https://www.youtube.com/watch?v=NabGc3aYxno",
            "Bom dia, a música do dia é (essa é do cacete): https://www.bilibili.com/video/BV1XjBjBFEnT/?spm_id_from=333.788.recommend_more_video.-1&trackid=web_related_0.router-related-2479604-d9wfs.1771625331874.198&vd_source=347df766cf0dff3b783a44244a1ca073",
            "Bom dia, Genshin tem que acabar.",
            "Bom dia, um fato curioso, criar esse bot usando i.a apenas para finalizar foi uma experiência extremamente boa, levei 1 semana, mas me diverti bastante",
            "Bom dia, eu odeio a Riot Games.",
            "Bom dia, honestamente Kingdom é um excelente manga",
            "Bom dia, colocar a cabeça em um travesseiro 1000 fios é o equivalente a se deitar no colo de um anjo",
            "Bom dia, sucumba Ubisoft!!",
            "Bom dia, falta muito pro natal?",
            "Bom dia, eu acho que hoje vc merece, deveria pedir um ifood!",
            "Bom dia, estou me sentindo meio humano e meio ghoul hoje",
            "Bom dia, nunca se esqueça de executar um SELECT com a mesma condição pra ai sim trocar pra delete, nunca se sabe né",
            "Bom dia, vamos com calma e no nosso próprio tempo.",
            "Bom dia, Droga, Makoto!",
            "Bom dia, IMA CHANGE!",
            "Bom dia, não tenha medo de recomeçar, nunca é tarde demais!",
            "Bom dia, o Vaundy é um gênio",
            "Bom dia, que tal aprender algo novo?",
            "Bom dia, aprenda a se perdoar",
            "Bom dia, se você perder os seus sonhos, você vai sofrer ainda mais. Um homem sem senhos está morto de qualquer jeito.",
            "Bom dia, se queres fazer um homem feliz, não acrescenta as suas riquezas, mas tira dos seus desejos.",
            "Bom dia, preciso de grana.",
            "Bom dia, aquele que teme a morte nunca fará nada digno de viver",
            "Bom dia, nada é tão cansativo quanto pensar sem agir",
            "Bom dia, a ambição universal do homem é colher o que nunca plantou.",
            "Bom dia. Investigadores descartam a hipótese de ser sexta-feira. Ou não.",
            "Bom dia, curiosidade do dia: Todas as corujas têm uma postura ereta e olhos para frente, o que as dá visão binocular, como a dos seres humanos. Entretanto, os olhos delas não são esferas, mas sim tubos que providenciam uma percepção de profundidade melhor e permite que elas vejam suas presas a grande distância - por outro lado a visão aproximada não é tão clara.",
            "Bom dia, você sabia que na maior parte das espécies as fêmeas são maiores, mais pesadas e mais agressivas do que os machos? Além disso em muitas delas também é possível perceber que a fêmea é mais colorida.",
            "Bom dia, você sabia que no dia  — 20/10/2025 por volta das 19:50 Henrique Almeida foi brutalmente derrotado pelo o super e incrivel Gabriel Souza no valorant? um feito histórico que perdurará por gerações",
            "Bom dia, hoje era melhor nem ter levantado da cama",
            "Bom dia, delete o lol e qualquer jogo miHoYo do seu computador e seja feliz.",
            "Bom dia, já anunciaram um novo nier?",
            "Bom dia, ''saiba que em outra vida eu teria realmente gostado de lavar roupa e pagar impostos com você''",
            "Bom dia, você precisa pensar nas coisas boas, ou isso vai te derrubar",
            "Bom dia, pare de fumar Fabricio",
            "Bom dia, eu quero melhorar.",
            "Bom dia, talvez sonhos virem realidade esse ano",
            "Bom dia, Aimer> Lisa",
            "Bom dia, eu te amo!",
            "Bom dia, a verdade é que cães são mehores do que gatos",
            "Bom dia, eu não conheço o seu passado. Viver atado ao passado é algo extremamente doloroso. Precisas encarara a realidade de cabeça erguida... Fugir disso não é um pecado, mas também não leva a lugar algum.",
            "Bom dia, a única coisa necessária para o mal triunfar, é homens bons não fazerem nada...",
            "Bom dia, beba água!",
            "Bom dia, talvez o melhor objetivo seja tentar e não necessáriamente conseguir",
            "Bom dia, e nessa loucura de dizer que não te queeero🎶",
            "Bom dia e não se esqueça daquilo que você esqueceu ontem!",
            "Bom dia, comece bem e escute algo calmo: https://www.youtube.com/watch?v=y9OwMPZppMg",
            "Bom dia, o homem que domina a si mesmo é maior que o que conquista uma cidade",
            "Normalmente eu sinto receio, ansiedade, solidão, escuridão, mas ainda assim eu acho que sinto esperança",
            "Ohayo!",
            "Good morning!",
            "Bom dia, poucos vivem no presente; a maioria prepara-se para viver mais tarade.",
            "Bom dia, eu perdi o termoo de hoje😣",
            "Bom dia, tenha fé, eu acredito em você!",
            "Bom dia, Entre o que é dito e não se quer dizer, e o que se quer dizer e não se diz, grande parte do amor se perde",
            "Bom dia, o sentido da ação revela-se apenas depois que ela foi realizada",
            "Bom dia, hoje estou me sentindo um baka mitai - https://www.youtube.com/watch?v=ZSBnCOGj2t4",
            "Bom dia, não tenha medo de ouvir um ''não''.",
            "Bom dia, enquanto isso Zoro vai atrás de Pica",
            "Bom dia, o lixo de uma pessoa pode ser o tesouro de outra",
            "Bom dia, as vezes memórias são um obstáculo na vida.",
            "Bom dia, naruto é bom",
            "Bom dia ai que ódio, juro veyrr, nem amo não",
            "Bom dia, como eu possso levar a paz se nem eu mesmo estou em paz?",
            "Bom dia, sinto que estou mudando aos poucos, então estou bem feliz com isso",
            "Bom dia, hoje foi premiado o bom dia especial, a sorte está no ar!(Na verdade é um dia como qualquer outro, mas sinto algo bom)"));

    private final List<String> messages;
    private final IntSupplier indexSupplier;
    private final IntSupplier rareMessageRollSupplier;

    public static BomDiaMessages defaultMessages() {
        return new BomDiaMessages(DEFAULT_MESSAGES);
    }

    public BomDiaMessages(List<String> messages) {
        this(
                messages,
                () -> ThreadLocalRandom.current().nextInt(messages.size()),
                () -> ThreadLocalRandom.current().nextInt(RARE_MESSAGE_CHANCE));
    }

    BomDiaMessages(List<String> messages, IntSupplier indexSupplier) {
        this(messages, indexSupplier, () -> 1);
    }

    BomDiaMessages(
            List<String> messages,
            IntSupplier indexSupplier,
            IntSupplier rareMessageRollSupplier) {
        if (messages == null || messages.isEmpty()) {
            throw new IllegalArgumentException("A lista de mensagens nao pode ser vazia.");
        }

        this.messages = Collections.unmodifiableList(messages);
        this.indexSupplier = Objects.requireNonNull(indexSupplier, "indexSupplier");
        this.rareMessageRollSupplier = Objects.requireNonNull(rareMessageRollSupplier, "rareMessageRollSupplier");
    }

    public String randomMessage() {
        int rareRoll = rareMessageRollSupplier.getAsInt();
        if (rareRoll < 0 || rareRoll >= RARE_MESSAGE_CHANCE) {
            throw new IllegalStateException("Sorteio de mensagem rara invalido: " + rareRoll);
        }
        if (rareRoll == 0) {
            return RARE_MESSAGE;
        }

        int index = indexSupplier.getAsInt();

        if (index < 0 || index >= messages.size()) {
            throw new IllegalStateException("Indice de mensagem invalido: " + index);
        }

        return messages.get(index);
    }

    public List<String> all() {
        return messages;
    }
}
