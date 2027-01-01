package dao;

public class Grade {
	private int idGrade;
    private int idStudent;
    private int idSubject;
    private double valueGrade;

    public Grade() {}
    public Grade(int idStudent, int idSubject, double valueGrade) {
        this.idStudent = idStudent;
        this.idSubject = idSubject;
        this.valueGrade = valueGrade;
    }

    public int getIdGrade() { return idGrade; }
    public void setIdGrade(int idGrade) { this.idGrade = idGrade; }
    public int getIdStudent() { return idStudent; }
    public void setIdStudent(int idStudent) { this.idStudent = idStudent; }
    public int getIdSubject() { return idSubject; }
    public void setIdSubject(int idSubject) { this.idSubject = idSubject; }
    public double getValueGrade() { return valueGrade; }
    public void setValueGrade(double valueGrade) { this.valueGrade = valueGrade; }

    @Override
    public String toString() {
        return "Grade [idGrade=" + idGrade + ", idStudent=" + idStudent
                + ", idSubject=" + idSubject + ", valueGrade=" + valueGrade + "]";
    }

}
