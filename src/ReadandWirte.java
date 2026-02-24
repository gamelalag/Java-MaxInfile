import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ReadandWirte {
    public List<Integer> readFile(String filePath) {
        List<Integer> numbers = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String trimmedLine = line.trim();
                if (!trimmedLine.isEmpty()) {
                    numbers.add(Integer.parseInt(trimmedLine));
                }
            }
        } catch (IOException e) {
            System.err.println("Lỗi đọc file: " + e.getMessage());
        }
        return numbers;
    }

    public void writeFile(String filePath, int max) {
        try (FileWriter writer = new FileWriter(filePath)) {
            writer.write("gia tri lon nhat :" + max);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
