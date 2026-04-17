import java.util.HashMap;
import java.util.Map;

public class LeaveService {
    private Map<String, Integer> balances = new HashMap<>();

    public LeaveService() {
        balances.put("EMP1", 12); // Sample data
    }

    public String process(LeaveRequest req) {
        int bal = balances.getOrDefault(req.getId(), 0);
        if (bal >= req.getDays() && req.getDays() > 0) {
            balances.put(req.getId(), bal - req.getDays());
            req.setStatus("APPROVED");
            return "Approved! Remaining: " + balances.get(req.getId());
        }
        req.setStatus("REJECTED");
        return "Rejected: Insufficient Balance";
    }

    public int getBal(String id) { return balances.getOrDefault(id, 0); }

    public static void main(String[] args) {
        LeaveService s = new LeaveService();
        System.out.println(s.process(new LeaveRequest("EMP1", 5)));
    }
}
