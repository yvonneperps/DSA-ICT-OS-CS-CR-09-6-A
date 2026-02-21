package CircularRoundRobin;

public class RoundRobinApp {
	 public static void main(String[] args) {

	        RoundRobin rr = new RoundRobin();

	        rr.addProcess(1);
	        rr.addProcess(2);
	        rr.addProcess(3);

	        rr.execute();
	    }

}
