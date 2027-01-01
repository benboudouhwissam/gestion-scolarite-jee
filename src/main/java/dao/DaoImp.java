package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class DaoImp implements IDao {
	
	private final String s1="com.mysql.cj.jdbc.Driver";
	private final String s2="jdbc:mysql://localhost:3306/DB_SCOLARITE_ISI_GA?useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC";
	private final String s3="root";
	private final String s4="";
	Student st;

	

	@Override
	public void addStudent(Student st) {
		
		try {
			Class.forName(s1);
			Connection con= DriverManager.getConnection(s2, s3, s4);
			PreparedStatement ps= con.prepareStatement("insert into STUDENTS(FIRST_NAME_STUDENT,LAST_NAME_STUDENT, DATE_BIRTH_STUDENT) values(?,?,?)");
			ps.setString(1, st.getFirstNameStudent());
			ps.setString(2, st.getLastNameStudent());
			ps.setDate(3, st.getDateBirthStudent());
			ps.executeUpdate();
			ps.close();

			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Student> getAllStudent() {
       List<Student> stds= new ArrayList<Student>();
		
		try {
			Class.forName(s1);
			Connection con= DriverManager.getConnection(s2, s3, s4);
			PreparedStatement ps= con.prepareStatement("select * from STUDENTS");
			
			ResultSet rs = ps.executeQuery();
		    
		    while(rs.next()){
		    	Student etd=new Student();
		    	etd.setIdStudent(rs.getInt(1));
		    	etd.setFirstNameStudent(rs.getString(2));
		    	etd.setLastNameStudent(rs.getString(3));
		    	etd.setDateBirthStudent(rs.getDate(4));
		    	stds.add(etd);
		    }

			
			ps.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return stds;


	}

	@Override
	public Student getStudentById(int id) {
		st= new Student();
		try {
			Class.forName(s1);
			Connection connection =DriverManager.getConnection(s2, s3, s4);
			PreparedStatement ps= connection.prepareStatement("select * from STUDENTS where ID_STUDENT = ?");
			ps.setInt(1, id);
			 ResultSet rs = ps.executeQuery();
			    
			    while(rs.next()){
			    	st.setIdStudent(rs.getInt("ID_STUDENT"));
			    	st.setFirstNameStudent(rs.getString("FIRST_NAME_STUDENT"));
			    	st.setLastNameStudent(rs.getString("LAST_NAME_STUDENT"));
			    	st.setDateBirthStudent(rs.getDate("DATE_BIRTH_STUDENT"));
			    	
			    }
				
			    ps.close();

			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}
		
		
		return st;

	}

	@Override
	public void deleteStudent(int id) {
		try {
			Class.forName(s1);
			Connection connection =DriverManager.getConnection(s2, s3, s4);
			PreparedStatement ps= connection.prepareStatement("delete from STUDENTS where ID_STUDENT = ?");
			ps.setInt(1, id);
			ps.executeUpdate();
			ps.close();

			
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
		}

		
	}

	@Override
	public void updateStudent(int id, Student st) {
		try {
			Class.forName(s1);
			Connection con= DriverManager.getConnection(s2, s3, s4);
			PreparedStatement ps= con.prepareStatement("UPDATE STUDENTS SET FIRST_NAME_STUDENT = ?, LAST_NAME_STUDENT = ?, DATE_BIRTH_STUDENT = ? WHERE ID_STUDENT = ? ");
			ps.setString(1, st.getFirstNameStudent());
			ps.setString(2, st.getLastNameStudent());
			ps.setDate(3, st.getDateBirthStudent());
			ps.setInt(4, id);
			ps.executeUpdate();
			ps.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}
	
	@Override
	public void addSubject(Subject sb) {
	    try {
	        Class.forName(s1);
	        Connection con = DriverManager.getConnection(s2, s3, s4);
	        PreparedStatement ps = con.prepareStatement("insert into SUBJECTS(NAME_SUBJECT) values(?)");
	        ps.setString(1, sb.getNameSubject());
	        ps.executeUpdate();
	        ps.close();
	       
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	@Override
	public List<Subject> getAllSubject() {
	    List<Subject> list = new ArrayList<Subject>();
	    try {
	        Class.forName(s1);
	        Connection con = DriverManager.getConnection(s2, s3, s4);
	        PreparedStatement ps = con.prepareStatement("select * from SUBJECTS");
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            Subject sb = new Subject();
	            sb.setIdSubject(rs.getInt("ID_SUBJECT"));
	            sb.setNameSubject(rs.getString("NAME_SUBJECT"));
	            list.add(sb);
	        }
	        ps.close();
	       
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}

	@Override
	public void addGrade(Grade g) {
	    try {
	        Class.forName(s1);
	        Connection con = DriverManager.getConnection(s2, s3, s4);
	        PreparedStatement ps = con.prepareStatement(
	            "insert into GRADES(ID_STUDENT, ID_SUBJECT, VALUE_GRADE) values(?,?,?)");
	        ps.setInt(1, g.getIdStudent());
	        ps.setInt(2, g.getIdSubject());
	        ps.setDouble(3, g.getValueGrade());
	        ps.executeUpdate();
	        ps.close();
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	@Override
	public List<Grade> getGradesByStudent(int idStudent) {
	    List<Grade> list = new ArrayList<Grade>();
	    try {
	        Class.forName(s1);
	        Connection con = DriverManager.getConnection(s2, s3, s4);
	        PreparedStatement ps = con.prepareStatement("select * from GRADES where ID_STUDENT = ?");
	        ps.setInt(1, idStudent);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            Grade g = new Grade();
	            g.setIdGrade(rs.getInt("ID_GRADE"));
	            g.setIdStudent(rs.getInt("ID_STUDENT"));
	            g.setIdSubject(rs.getInt("ID_SUBJECT"));
	            g.setValueGrade(rs.getDouble("VALUE_GRADE"));
	            list.add(g);
	        }
	        ps.close();
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}

	
	@Override
	public List<Grade> getAllGrade() {
	    List<Grade> list = new ArrayList<Grade>();
	    try {
	        Class.forName(s1);
	        Connection con = DriverManager.getConnection(s2, s3, s4);
	        PreparedStatement ps = con.prepareStatement("select * from GRADES");
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            Grade g = new Grade();
	            g.setIdGrade(rs.getInt("ID_GRADE"));
	            g.setIdStudent(rs.getInt("ID_STUDENT"));
	            g.setIdSubject(rs.getInt("ID_SUBJECT"));
	            g.setValueGrade(rs.getDouble("VALUE_GRADE"));
	            list.add(g);
	        }
	        ps.close();
	        con.close();
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}
}