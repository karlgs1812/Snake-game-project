package snakegame;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class fillagring {    
    private String filePath = "src\\main\\java\\snakegame\\highscore.txt";

    public void saveGame(int score, String username) {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter(new File(filePath), true));
            writer.write(username + ": " + score);
            writer.newLine();
            writer.flush();
            writer.close();
            topFive();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public void sortDocument(){
        File file = new File("src\\main\\java\\snakegame\\highscore.txt");
        try {
            List<String> lines = Files.readAllLines(file.toPath());
            lines.sort((a, b) -> {
                int scoreA = Integer.parseInt(a.split(": ")[1]);
                int scoreB = Integer.parseInt(b.split(": ")[1]);
                return Integer.compare(scoreB, scoreA);
            });

            Files.write(file.toPath(), lines);
        } catch (IOException e) {
        }
    }
    public void topFive() throws IOException {
        sortDocument();
        File file = new File("src\\main\\java\\snakegame\\highscore.txt");
        List<String> lines = Files.readAllLines(file.toPath());
        if (lines.size() >=  5){
            for (int i = 0; i < 5; i++) {
                System.out.println("nr" + (i+1) + ": " + lines.get(i));
            }
        }else {
            System.out.println("Ikke nok data for top 5, noe som betyr at du er paa pallen!"); ///feilhåndtering
        }
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }


}
