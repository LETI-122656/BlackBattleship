package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

class BattleshipGameTest {

    @Test
    void gameStartsAndDisplaysInstructions() {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        String input = "1\n1\n2\n2\n3\n3\n4\n4\n5\n5\n1\n2\n2\n3\n3\n4\n4\n5\n5\n1\n";
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, StandardCharsets.UTF_8));

            BattleshipGame.main(new String[0]);

            String result = output.toString(StandardCharsets.UTF_8);

            assertTrue(result.contains("BLACK BATTLESHIP"));
            assertTrue(result.contains("Tens 10 tentativas."));
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }
}