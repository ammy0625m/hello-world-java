/**
 * Parses user input lines into simple command objects.
 */
class CommandParser {

    public ParsedCommand parse(String rawLine) {
        if (rawLine == null) {
            return ParsedCommand.invalid("อินพุตว่างเปล่า");
        }
        String line = rawLine.trim();
        if (line.isEmpty()) {
            return ParsedCommand.invalid("กรุณาพิมพ์คำสั่ง");
        }

        String lower = line.toLowerCase();
        if (lower.equals("exit")) {
            return ParsedCommand.exit();
        }
        if (lower.equals("list")) {
            return ParsedCommand.list();
        }
        if (lower.equals("help")) {
            return ParsedCommand.help();
        }
        if (lower.startsWith("add ")) {
            String payload = line.substring(4).trim();
            if (payload.isEmpty()) {
                return ParsedCommand.invalid("กรุณาระบุรูปแบบ: add <วัน/เดือน> <งาน> เช่น add 15/09 อ่านหนังสือ");
            }
            // Expect: <dd/MM> <task text>
            int firstSpace = payload.indexOf(' ');
            if (firstSpace < 0) {
                return ParsedCommand.invalid("กรุณาระบุรูปแบบ: add <วัน/เดือน> <งาน> เช่น add 15/09 อ่านหนังสือ");
            }
            String datePart = payload.substring(0, firstSpace).trim();
            String taskText = payload.substring(firstSpace + 1).trim();
            if (taskText.isEmpty()) {
                return ParsedCommand.invalid("กรุณาระบุชื่องานต่อจากวันที่ เช่น add 15/09 อ่านหนังสือ");
            }
            if (!isValidDayMonth(datePart)) {
                return ParsedCommand.invalid("รูปแบบวันที่ไม่ถูกต้อง ควรเป็น dd/MM เช่น 05/11 หรือ 5/11");
            }
            return ParsedCommand.addWithDate(taskText, normalizeDayMonth(datePart));
        }
        if (lower.startsWith("remove ")) {
            String idxPart = line.substring(7).trim();
            if (idxPart.isEmpty()) {
                return ParsedCommand.invalid("กรุณาระบุหมายเลขงานที่จะลบ");
            }
            try {
                int idx1 = Integer.parseInt(idxPart);
                return ParsedCommand.remove(idx1);
            } catch (NumberFormatException e) {
                return ParsedCommand.invalid("กรุณาระบุตัวเลขให้ถูกต้อง เช่น remove 2");
            }
        }

        return ParsedCommand.invalid("ไม่รู้จักคำสั่ง พิมพ์ 'help' เพื่อดูวิธีใช้");
    }

    // Helpers for day/month parsing
    private static boolean isValidDayMonth(String s) {
        String[] parts = s.split("/");
        if (parts.length != 2) return false;
        try {
            int d = Integer.parseInt(parts[0]);
            int m = Integer.parseInt(parts[1]);
            return d >= 1 && d <= 31 && m >= 1 && m <= 12;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static String normalizeDayMonth(String s) {
        String[] parts = s.split("/");
        int d = Integer.parseInt(parts[0]);
        int m = Integer.parseInt(parts[1]);
        String dd = (d < 10 ? "0" + d : String.valueOf(d));
        String MM = (m < 10 ? "0" + m : String.valueOf(m));
        return dd + "/" + MM;
    }
}

/** Simple command value type. */
class ParsedCommand {
    enum Type { ADD, LIST, REMOVE, EXIT, HELP, INVALID }

    final Type type;
    final String text; // for ADD
    final Integer index1; // for REMOVE
    final String error; // for INVALID
    final String dateTag; // for ADD

    private ParsedCommand(Type type, String text, Integer index1, String error, String dateTag) {
        this.type = type;
        this.text = text;
        this.index1 = index1;
        this.error = error;
        this.dateTag = dateTag;
    }

    static ParsedCommand addWithDate(String text, String dateTag) { return new ParsedCommand(Type.ADD, text, null, null, dateTag); }
    static ParsedCommand list() { return new ParsedCommand(Type.LIST, null, null, null, null); }
    static ParsedCommand remove(int index1) { return new ParsedCommand(Type.REMOVE, null, index1, null, null); }
    static ParsedCommand exit() { return new ParsedCommand(Type.EXIT, null, null, null, null); }
    static ParsedCommand help() { return new ParsedCommand(Type.HELP, null, null, null, null); }
    static ParsedCommand invalid(String error) { return new ParsedCommand(Type.INVALID, null, null, error, null); }
}


