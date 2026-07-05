class Student {
	String name = "";
	int score = -1;
	int attendance = 0;
	
}

public class Exp65_1 {

	public static void main(String[] args) {
		Student student1 = new Student();
		
		student1.name = "佐藤";
		student1.score = 85;
		student1.attendance = 12;
		
		System.out.println(student1.name);
		System.out.println(student1.score);
		System.out.println(student1.attendance);
		
	}

}
