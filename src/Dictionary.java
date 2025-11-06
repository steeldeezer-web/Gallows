import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Dictionary {
    private List<String> wordsList;
    private Random random = new Random();

    public Dictionary() {
        wordsList = new ArrayList<>();
       try (InputStream is = getClass().getClassLoader().getResourceAsStream("russian-nouns.txt");
            BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim().toLowerCase();
                if (line.length() >= 6) {
                    wordsList.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getRandomWord() {
        if (wordsList.isEmpty()) {
            return null; // или выбрать значение по умолчанию
        }
        return wordsList.get(random.nextInt(wordsList.size()));
    }
}
