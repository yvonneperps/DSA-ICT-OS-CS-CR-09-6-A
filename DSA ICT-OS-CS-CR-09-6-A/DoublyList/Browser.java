package MatrixMultiplication.java;

class Browser {

	    PageNode current;

	    Browser(){
	        current = null;
	    }

	    void visit(String url){
	        PageNode newPage = new PageNode(url);

	        if(current != null){
	            current.next = newPage;
	            newPage.prev = current;
	        }

	        current = newPage;
	        System.out.println("Visited: " + url);
	    }

	    void back(){
	        if(current != null && current.prev != null){
	            current = current.prev;
	            System.out.println("Back to: " + current.url);
	        } else {
	            System.out.println("No previous page");
	        }
	    }

	    void forward(){
	        if(current != null && current.next != null){
	            current = current.next;
	            System.out.println("Forward to: " + current.url);
	        } else {
	            System.out.println("No forward page");
	        }
	    }
	}



