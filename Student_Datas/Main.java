import java.util.*;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayList<College> clg = new ArrayList<>();
		
		
		while(true) {
			System.out.println("Enter the number to choose your choice");
			System.out.println("1.Initialise the value in array\n2.Display the array  in foreachloop\n3.Search Method\n4.Exit the loop");
			int choice = sc.nextInt();
			sc.nextLine();
			if(choice == 1) {
				
				College cl = new College();

				System.out.println("Enter the Student Roll Number : ");
				int rn = sc.nextInt();
				cl.setRollNo(rn);
				sc.nextLine();
				
				System.out.println("Enter the Student Name : ");
				String name = sc.nextLine();
				cl.setName(name);
			
				System.out.println("Enter the Student Department : ");
				String dept = sc.nextLine();
				cl.setDept(dept);
				
				System.out.println("Enter the Student Trasport Type : ");
				String tt = sc.nextLine();
				cl.setTransport(tt);
				
				System.out.println("Enter the Student Email-Id : ");
				String email = sc.nextLine();
				cl.setEmail(email);
//				
				clg.add(cl);
			}
			else if(choice == 2) {
				for(College c : clg) {
					System.out.println(c);
				}
			}
			else if(choice == 3) {
				System.out.println("Enter the student name");
				String na = sc.next();
				
				boolean srh = false;
				for(College cla : clg) {
					if(cla.getName().equalsIgnoreCase(na)) {
						System.out.println(cla);
						srh = true;
						break;
					}
					
				}
				if(!srh){
					System.out.println("Name not Found");
				}
				
				
				}
			else if(choice == 4) {
				System.exit(0);
				System.out.println("Exit successfully");

			}
			else {
				System.out.println("Invalid Input");

			}
		}

	}

}
