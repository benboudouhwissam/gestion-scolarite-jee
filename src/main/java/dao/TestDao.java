package dao;

//import java.sql.Date;
//import java.time.LocalDate;
import java.util.List;

public class TestDao {

	public static void main(String[] args) {
		DaoImp d= new DaoImp();
		
		//d.addStudent(new Student("wissam", "ben", Date.valueOf(LocalDate.of(1999, 8, 9))));
		//d.addStudent(new Student("Wadie", "Alaoui", Date.valueOf(LocalDate.of(2003, 1, 25))));
	    //d.addStudent(new Student("Sara", "Benani", Date.valueOf(LocalDate.of(2002, 5, 14))));
	    //d.addStudent(new Student("Youssef", "Idrissi", Date.valueOf(LocalDate.of(2001, 11, 3))));
	    
	    List<Student> stds= d.getAllStudent();
	    stds.forEach(st -> {
		   System.out.println(st.toString());
	    });
	    
		//System.out.println(d.getStudentById(2));
		
		//d.deleteStudent(7);
		
		//d.updateStudent(5, new Student("Wadie", "Wadie", Date.valueOf(LocalDate.of(2003, 1, 25))));
		

	    //d.addSubject(new Subject("Java EE"));
	    //d.addSubject(new Subject("Base de données"));
	    //d.addSubject(new Subject("Réseaux"));

	    //d.getAllSubject().forEach(System.out::println);
	
	    //d.addGrade(new Grade(1, 1, 15.5));
	    //d.addGrade(new Grade(1, 2, 13.0));
	    //d.addGrade(new Grade(1, 3, 16.25));

	    //d.getGradesByStudent(1).forEach(System.out::println);
	
	}

}