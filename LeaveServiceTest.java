import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class LeaveServiceTest {
    @Test
    public void testFlow() {
        LeaveService s = new LeaveService();
        LeaveRequest r = new LeaveRequest("EMP1", 2);
        s.process(r);
        assertEquals(10, s.getBal("EMP1"));
        assertEquals("APPROVED", r.getStatus());
    }
}
