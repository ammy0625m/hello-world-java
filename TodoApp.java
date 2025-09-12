import java.util.List;
import java.util.Scanner;

/**
 * Console TODO application with simple commands.
 */
public class TodoApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TodoService todoService = new TodoService();
        CommandParser parser = new CommandParser();

        printBanner();

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine();
            if (input == null) break;

            ParsedCommand cmd = parser.parse(input);
            switch (cmd.type) {
                case EXIT:
                    System.out.println("Bye.");
                    scanner.close();
                    return;
                case HELP:
                    printHelp();
                    break;
                case LIST:
                    List<String> tasks = todoService.getTasks();
                    if (tasks.isEmpty()) {
                        System.out.println("ยังไม่มีงานในรายการ");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                    break;
                case ADD:
                    try {
                        todoService.addTask(cmd.text, cmd.dateTag);
                        System.out.println("เพิ่มงานแล้ว: [" + cmd.dateTag + "] " + cmd.text);
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case REMOVE:
                    try {
                        String removed = todoService.removeTaskByIndex1Based(cmd.index1);
                        System.out.println("ลบงานแล้ว: " + removed);
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case INVALID:
                    System.out.println(cmd.error);
                    break;
            }
        }
    }

    private static void printBanner() {
        System.out.println("");
        System.out.println("+--------------------------------------------------+");
        System.out.println("|                โปรแกรมจัดการงาน (TODO)          |");
        System.out.println("+--------------------------------------------------+");
        System.out.println("| วิธีใช้คำสั่ง:                                   |");
        System.out.println("|  - add <วัน/เดือน> <งาน>  เพิ่มงานใหม่          |");
        System.out.println("|  - list                    แสดงรายการงานทั้งหมด |");
        System.out.println("|  - remove <หมายเลข>       ลบงานตามหมายเลข       |");
        System.out.println("|  - help                    แสดงคู่มือการใช้งาน   |");
        System.out.println("|  - exit                    ออกจากโปรแกรม        |");
        System.out.println("+--------------------------------------------------+");
        System.out.println("| ตัวอย่างการใช้งาน:                               |");
        System.out.println("|  > add 15/09 อ่านหนังสือบทที่ 5                 |");
        System.out.println("|  > list                                          |");
        System.out.println("|  > remove 2                                      |");
        System.out.println("+--------------------------------------------------+");
        System.out.println("");
    }

    private static void printHelp() {
        System.out.println("วิธีใช้งาน:");
        System.out.println("  add <วัน/เดือน> <งาน> - เพิ่มงานใหม่ พร้อมระบุวันที่ต้องทำ เช่น add 15/09 อ่านหนังสือ");
        System.out.println("  list             - แสดงงานทั้งหมดที่ยังไม่ได้ทำ");
        System.out.println("  remove <หมายเลข> - ลบงานตามหมายเลขจากคำสั่ง list เช่น remove 1");
        System.out.println("  help             - แสดงคู่มือการใช้งานนี้");
        System.out.println("  exit             - ออกจากโปรแกรม");
    }
}


