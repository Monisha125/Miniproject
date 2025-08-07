import java.util.*;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the action plan");
		System.out.println("1.Insert the details");
		System.out.println("2.Display the elements");
		System.out.println("3.Print");
		System.out.println("4.exit");
		
		ArrayList<Bakery> list = new ArrayList<>() ;
		

	    
	    int n = sc.nextInt();
	    
	    for(int i=n;i!=4;i++) {
	    	if(n==1) {
	    		sc.nextLine();
	    		String sentence = sc.nextLine();
	    		String [] arr = sentence.split(",");
	    		Bakery bk = new Bakery(arr[0],arr[1],Integer.parseInt(arr[2]),arr[3],arr[4]);
	    		list.add(bk);
	    		
	    	}
	    	else if(n==2) {
	    		for(Bakery var :list) {
	    			System.out.println(var);
	    		}
	    	}
	    	else if(n==3) {
	    		System.out.println(list);
	    	}
	    	else if(n==4) {
	    		System.out.println("exit");
	    	}
	    	else {
	    		System.out.println("Invalid");
	    	}
	    	System.out.println("Do you want to continue?");
	    	String choice = sc.nextLine();
	    	if(choice.equalsIgnoreCase("No")) {
	    		System.out.println("Program terminated");
	    		return;
	    	}
	    	System.out.println("Enter the action plan");
			System.out.println("1.Insert the details");
			System.out.println("2.Display the elements");
			System.out.println("3.Print");
			System.out.println("4.exit");
			n=sc.nextInt();
	    }
	}

}
