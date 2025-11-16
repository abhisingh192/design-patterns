package chain_of_responsibility;

public class Manager extends LeaveHandler {


    @Override
    public void handleRequest(LeaveRequest request) {
        if (request.getNumOfDays() <= 5) {
            System.out.println("Manager approved leave for " + request.getNumOfDays() + " days.");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        }
    }
}
