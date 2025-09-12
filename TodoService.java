import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * บริการสำหรับจัดการรายการงาน (TODO) ในหน่วยความจำ
 */
class TodoService {
    private final List<String> tasks = new ArrayList<>();

    /** เพิ่มงานใหม่โดยระบุวัน/เดือนกำหนดส่ง (dd/MM) */
    public void addTask(String taskText, String dayMonth) {
        if (taskText == null || taskText.trim().isEmpty()) {
            throw new IllegalArgumentException("ห้ามปล่อยว่าง กรุณาระบุชื่องาน");
        }
        String trimmed = taskText.trim();
        String decorated = "[" + dayMonth + "] " + trimmed;
        tasks.add(decorated);
    }

    /** คืนค่ารายการงานแบบอ่านอย่างเดียว */
    public List<String> getTasks() {
        return Collections.unmodifiableList(new ArrayList<>(tasks));
    }

    /**
     * ลบงานตามหมายเลขแบบเริ่มที่ 1
     * @return ชื่องานที่ถูกลบ
     * @throws IndexOutOfBoundsException ถ้าอยู่นอกช่วง
     */
    public String removeTaskByIndex1Based(int index1Based) {
        if (index1Based < 1 || index1Based > tasks.size()) {
            throw new IndexOutOfBoundsException("หมายเลขงานไม่ถูกต้อง: " + index1Based);
        }
        return tasks.remove(index1Based - 1);
    }

    /** คืนค่า true หากยังไม่มีงาน */
    public boolean isEmpty() {
        return tasks.isEmpty();
    }
}


