import java.util.List;
import java.util.Scanner;

public class app {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("input file :");
        String input = scanner.nextLine();
        String output = "result.txt";
        ReadandWirte readAndWrite = new ReadandWirte();
        List<Integer> numbers = readAndWrite.readFile(input);
        if (numbers.isEmpty()) {
            System.out.println("File rỗng hoặc không tồn tại!");
        } else {
            int max = numbers.get(0);
            for (int num : numbers) {
                if (num > max) {
                    max = num;
                }
            }
            readAndWrite.writeFile(output, max);
            System.out.println("Đã ghi giá trị lớn nhất (" + max + ") vào file " + output);
        }
    }
}
