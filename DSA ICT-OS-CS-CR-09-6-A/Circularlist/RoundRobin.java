package CircularRoundRobin;

class RoundRobin {

	    ProcessNode head = null;
	    ProcessNode tail = null;

	    void addProcess(int id){
	        ProcessNode newNode = new ProcessNode(id);

	        if(head == null){
	            head = tail = newNode;
	            tail.next = head;
	        } else {
	            tail.next = newNode;
	            tail = newNode;
	            tail.next = head;
	        }
	    }

	    void execute(){
	        ProcessNode temp = head;

	        for(int i=0;i<6;i++){
	            System.out.println("Running Process " + temp.id);
	            temp = temp.next;

	            try{
	                Thread.sleep(1000);
	            }catch(Exception e){}
	        }
	    }
	}



