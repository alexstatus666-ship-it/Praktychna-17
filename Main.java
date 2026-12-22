import java.io.*;
import java.nio.charset.StandardCharsets;

public class Main {
    private static final IntList data = new IntList();
    private static final BufferedReader in = new BufferedReader(
            new InputStreamReader(System.in, StandardCharsets.UTF_8));

    static int number(String prompt) throws IOException {
        System.out.print(prompt);
        String line = in.readLine();
        if (line == null) throw new EOFException();
        return Integer.parseInt(line.strip());
    }

    static void show() {
        System.out.print("[");
        for (int i = 0; i < data.size(); i++) {
            if (i > 0) System.out.print(", ");
            System.out.print(data.get(i));
        }
        System.out.println("]   Елементів: " + data.size() + "   Місткість: " + data.capacity());
    }

    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.out.println("=== Зв’язний список | Індекси починаються з нуля ===");
        System.out.println("1 Додати   2 Вставити   3 Видалити   4 Отримати   5 Стан   0 Вихід");
        show();
        while (true) {
            try {
                switch (number("Команда: ")) {
                    case 1: data.add(number("Значення: ")); break;
                    case 2: data.add(number("Індекс: "), number("Значення: ")); break;
                    case 3: System.out.println("Видалено: " + data.remove(number("Індекс: "))); break;
                    case 4: System.out.println("Значення: " + data.get(number("Індекс: "))); break;
                    case 5: break;
                    case 0: return;
                    default: System.out.println("Невідома команда."); continue;
                }
                show();
            } catch (NumberFormatException e) {
                System.out.println("Введіть ціле число.");
            } catch (IndexOutOfBoundsException e) {
                System.out.println(e.getMessage());
            } catch (EOFException e) {
                return;
            } catch (IOException e) {
                System.out.println("Помилка введення: " + e.getMessage());
                return;
            }
        }
    }
}
