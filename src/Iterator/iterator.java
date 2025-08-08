package Iterator;

import java.util.ArrayList;

public class iterator {
	public static void main(String[] args) {
		
		Student s1 = new Student(1,"Imran");
		Student s2 = new Student(2,"Sameer");
		Student s3 = new Student(3,"Irshad");
		Student s4 = new Student(4,"Vineeth");
		//Student s5 = new Student(5,"Varun");
		
		ArrayList<Student> students = new ArrayList<Student>();
		students.add(s1);
		students.add(s2);
		students.add(s3);
		students.add(s4);
		//System.out.println(students);
		
		for(int i=0; i<students.size(); i++) {
			System.out.println(students.get(i));
		}
		
		for(Student student : students) {
			System.out.println(student);
		}
	}
}

class Student{
	
	int id;
	String Name;
	
	public Student(int id, String name ){
		this.id = id;
		this.Name = name;
	}
	
	public void setId(int id) {
		this.id = id;
	}

	public int getId() {
		return this.id;
	}

	public void setName(String name) {
		this.Name = name;
	}

	public String getName() {
		return this.Name;
	}
	
	public String toString() {
		return "Student [id =" + id + ", name=" + Name + "]";
		
	}
}

