package dao;

//import java.sql.Date;
//import java.time.LocalDate;

public class TestScolarite {

    public static void main(String[] args) {
        ScolariteDaoImp d = new ScolariteDaoImp();

        //d.addProfessor(new Professor("Karim", "Tazi", "k.tazi@example.com"));
        //d.addGroupe(new Groupe("Groupe A"));
        d.assignProfessorToSubject(1, 1);
        d.assignStudentToGroupe(1, 1);
        //d.addAbsence(new Absence(1, 1, Date.valueOf(LocalDate.of(2026, 12, 1)), false));

        d.getAllProfessor().forEach(System.out::println);
        d.getAllGroupe().forEach(System.out::println);
        d.getStudentsByGroupe(1).forEach(System.out::println);
        d.getAbsencesByStudent(1).forEach(System.out::println);
    }
}
