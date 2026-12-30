package practiseprogram1;





class Employee extends Member{
	
	String specialization;

	@Override
	public void printDetails() {
		
		
		super.printDetails();
		System.out.println("Specialisation = "+specialization);
	}
	
	
	
	
	
}

class Manager extends Member{
	
	String department;

	@Override
	public void printDetails() {
		

		super.printDetails();
		System.out.println("Department= "+department);
	}
	
}

public class Member {
	
	String name;
	int age;
	int phoneNo;
	String address;
	int salary;

	
	public void printDetails(){
		
		System.out.println("Employee name =  "+name);
		System.out.println("Employee age =  "+age);
		System.out.println("Employee phone number =  "+phoneNo);
		System.out.println("Employee adress =  "+address);
		System.out.println("Employee salary =  "+salary);
	
		
	}

	public static void main(String[] args) {
		
		Employee employee=new Employee();

	employee.name="veena";
	employee.age=30;
	employee.phoneNo=456789899;
	employee.address="asdfghjkl";
	employee.salary=60000;
	employee.specialization="software testing";
	
	
	Manager manager=new Manager();
	manager.name="nandu";
	manager.age=31;
	manager.phoneNo=23456788;
	manager.address="ghj,.sv";
	manager.salary=111000;
	manager.department="it";
	
	
	
		System.out.println("-----Employee details-----");
		employee.printDetails();
		System.out.println("----Manager details----");
		manager.printDetails();
	

	}
	
	

}
