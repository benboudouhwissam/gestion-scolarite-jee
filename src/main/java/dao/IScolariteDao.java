package dao;

import java.util.List;

public interface IScolariteDao {
    void addProfessor(Professor p);
    List<Professor> getAllProfessor();
    void assignProfessorToSubject(int idSubject, int idProfessor);

    void addGroupe(Groupe g);
    List<Groupe> getAllGroupe();
    void assignStudentToGroupe(int idStudent, int idGroupe);
    List<Student> getStudentsByGroupe(int idGroupe);

    void addAbsence(Absence a);
    List<Absence> getAbsencesByStudent(int idStudent);
}
