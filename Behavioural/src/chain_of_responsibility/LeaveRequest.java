package chain_of_responsibility;

public class LeaveRequest {
    private int numOfDays;
    private String reason;

    public LeaveRequest(int numOfDays, String reason) {
        this.numOfDays = numOfDays;
        this.reason = reason;
    }
    public int getNumOfDays() {
        return numOfDays;
    }
    public String getReason() {
        return reason;
    }

}
