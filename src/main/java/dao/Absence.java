package dao;

import java.sql.Date;

public class Absence {
    private int idAbsence;
    private int idStudent;
    private int idSubject;
    private Date dateAbsence;
    private boolean justified;

    public Absence() {}

    public Absence(int idStudent, int idSubject, Date dateAbsence, boolean justified) {
        this.idStudent = idStudent;
        this.idSubject = idSubject;
        this.dateAbsence = dateAbsence;
        this.justified = justified;
    }

    public int getIdAbsence() { return idAbsence; }
    public void setIdAbsence(int idAbsence) { this.idAbsence = idAbsence; }
    public int getIdStudent() { return idStudent; }
    public void setIdStudent(int idStudent) { this.idStudent = idStudent; }
    public int getIdSubject() { return idSubject; }
    public void setIdSubject(int idSubject) { this.idSubject = idSubject; }
    public Date getDateAbsence() { return dateAbsence; }
    public void setDateAbsence(Date dateAbsence) { this.dateAbsence = dateAbsence; }
    public boolean isJustified() { return justified; }
    public void setJustified(boolean justified) { this.justified = justified; }

    @Override
    public String toString() {
        return "Absence [idAbsence=" + idAbsence + ", idStudent=" + idStudent + ", idSubject=" + idSubject
                + ", dateAbsence=" + dateAbsence + ", justified=" + justified + "]";
    }
}
