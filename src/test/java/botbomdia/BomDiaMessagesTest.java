package botbomdia;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;

class BomDiaMessagesTest {

    @Test
    void returnsMessageFromSuppliedIndex() {
        BomDiaMessages messages = new BomDiaMessages(
                Arrays.asList("primeira", "segunda", "terceira"),
                () -> 1,
                () -> 1
        );

        assertEquals("segunda", messages.randomMessage());
    }

    @Test
    void returnsRareMessageWhenRareRollHits() {
        BomDiaMessages messages = new BomDiaMessages(
                Arrays.asList("primeira", "segunda", "terceira"),
                () -> 1,
                () -> 0
        );

        assertEquals(BomDiaMessages.RARE_MESSAGE, messages.randomMessage());
    }

    @Test
    void rareMessageChanceIsOneInOneThousand() {
        assertEquals(1_000, BomDiaMessages.RARE_MESSAGE_CHANCE);
    }

    @Test
    void defaultMessagesAreAvailable() {
        BomDiaMessages messages = BomDiaMessages.defaultMessages();

        assertFalse(messages.all().isEmpty());
    }

    @Test
    void rejectsEmptyMessageList() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new BomDiaMessages(Collections.emptyList())
        );
    }

    @Test
    void rejectsInvalidGeneratedIndex() {
        BomDiaMessages messages = new BomDiaMessages(
                Arrays.asList("uma", "duas"),
                () -> 2,
                () -> 1
        );

        assertThrows(IllegalStateException.class, messages::randomMessage);
    }
}
