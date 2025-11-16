package chain_of_responsibility;

public class Director extends LeaveHandler {

    @Override
    public void handleRequest(LeaveRequest request) {
        if (request.getNumOfDays() <= 10) {
            System.out.println("Director approved leave for " + request.getNumOfDays() + " days.");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        } else {
            System.out.println("Leave request for " + request.getNumOfDays() + " days requires further approval.");
        }
    }
}
