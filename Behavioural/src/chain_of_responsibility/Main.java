package chain_of_responsibility;

public class Main {
    public static void main(String[] args) {
        LeaveHandler teamLead = new TeamLead();
        LeaveHandler manager = new Manager();
        LeaveHandler director = new Director();


        teamLead.setNextHandler(manager);
        manager.setNextHandler(director);

        LeaveRequest request1 = new LeaveRequest(2, "Medical");
        LeaveRequest request2 = new LeaveRequest(4, "Vacation");
        LeaveRequest request3 = new LeaveRequest(7, "Personal");
        LeaveRequest request4 = new LeaveRequest(11, "Personal");

        teamLead.handleRequest(request1);
        teamLead.handleRequest(request2);
        teamLead.handleRequest(request3);
        teamLead.handleRequest(request4);
    }
}
