package chain_of_responsibility;

public class TeamLead extends LeaveHandler {

    @Override
    public void handleRequest(LeaveRequest request) {
        if (request.getNumOfDays() <= 2) {
            System.out.println("Team Lead approved leave for " + request.getNumOfDays() + " days.");
        } else if (nextHandler != null) {
            nextHandler.handleRequest(request);
        }
    }
}
