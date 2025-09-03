package snakegame;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class fillagringTest {
    String testFilePath = ("src\\main\\java\\snakegame\\test_highscore.txt");
    fillagring lagring = new fillagring();

    @Test
    void testSaveGame() throws IOException {
        lagring.setFilePath(testFilePath);
        lagring.saveGame(65, "ola");
        List<String> lines = Files.readAllLines(Paths.get(testFilePath));
        assertTrue(lines.contains("ola: 65"));
    }

    @Test
    void testSortDocument() throws IOException {
        lagring.setFilePath(testFilePath);
        lagring.saveGame(0, "karl");
        lagring.saveGame(5, "ukku");
        lagring.saveGame(3, "ola");
        lagring.saveGame(7, "asgeir");
        List<String> linesBefore = Files.readAllLines(Paths.get(testFilePath));
        lagring.sortDocument();
        List<String> linesAfter = Files.readAllLines(Paths.get(testFilePath));
        assertTrue(linesBefore != linesAfter);
    }



}
