
package W4;

public class q4 {
	public static void main(String[] args) {
		employee Employee = new employee("Biratnagar-1", "Call Center");
	}
}

class Person{
	protected String address;
}

class employee extends Person{
	String department;
	
	public employee(String address, String department) {
		this.address = address;
		this.department = department;
		
		System.out.println("Address: "+ address);
		System.out.println("Department:"+ department);
	}
}
