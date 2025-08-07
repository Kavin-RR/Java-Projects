
public class College {

		 private int rollNo;
		 private String name;
		 private String dept;
		 private String transport;
		 private String email;
		 
		 
		 College(){}
		 
		 College(int rollNo,String name,String dept,String transport,String email){
			 this.rollNo = rollNo;
			 this.name = name;
			 this.dept = dept;
			 this.transport = transport;
			 this.email = email;
		 }

		 public int getRollNo() {
			 return rollNo;
		 }
		 public void setRollNo(int rollNo) {
			 this.rollNo = rollNo;
		 }
		 public String getName() {
			 return name;
		 }
		 public void setName(String name) {
			 this.name = name;
		 }
		 public String getDept() {
			 return dept;
		 }
		 public void setDept(String dept) {
			 this.dept = dept;
		 }
		 public String getTransport() {
			 return transport;
		 }
		 public void setTransport(String transport) {
			 this.transport = transport;
		 }
		 public String getEmail() {
			 return email;
		 }
		 public void setEmail(String email) {
			 this.email = email;
		 }
			
		public String toString() {
			return String.format(
			        "RollNo     : %-10s | Name       : %-15s | Department : %-10s | Transport : %-8s | E-mail : %s\n",
			        rollNo, name, dept, transport, email);		}
		
		
	}
		

