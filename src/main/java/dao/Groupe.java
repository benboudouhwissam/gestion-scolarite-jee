package dao;

public class Groupe {
    private int idGroupe;
    private String nameGroupe;

    public Groupe() {}
    public Groupe(String nameGroupe) { this.nameGroupe = nameGroupe; }

    public int getIdGroupe() { return idGroupe; }
    public void setIdGroupe(int idGroupe) { this.idGroupe = idGroupe; }
    public String getNameGroupe() { return nameGroupe; }
    public void setNameGroupe(String nameGroupe) { this.nameGroupe = nameGroupe; }

    @Override
    public String toString() {
        return "Groupe [idGroupe=" + idGroupe + ", nameGroupe=" + nameGroupe + "]";
    }
}
