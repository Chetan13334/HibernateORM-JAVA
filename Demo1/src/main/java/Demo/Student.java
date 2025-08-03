package Demo;

public class Student {
	
	private String name ;
	private int id ;
	private int phone ;
	private String email ;
	
	
	
	
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}




	public Student(String name, int id, int phone, String email) {
		super();
		this.name = name;
		this.id = id;
		this.phone = phone;
		this.email = email;
	}




	public String getName() {
		return name;
	}




	public void setName(String name) {
		this.name = name;
	}




	public int getId() {
		return id;
	}




	public void setId(int id) {
		this.id = id;
	}




	public int getPhone() {
		return phone;
	}




	public void setPhone(int phone) {
		this.phone = phone;
	}




	public String getEmail() {
		return email;
	}




	public void setEmail(String email) {
		this.email = email;
	}




	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", phone=" + phone + ", email=" + email + "]";
	}
	
	

}
