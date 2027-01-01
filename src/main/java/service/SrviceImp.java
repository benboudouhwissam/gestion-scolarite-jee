package service;

import dao.DaoImp;
import dao.Grade;

public class SrviceImp implements IService {

    DaoImp d = new DaoImp();

    @Override
    public double CalculeCA() {
        return d.getAllStudent().size() * 45000;
    }

    @Override
    public double calculeTVA() {
        return d.getAllStudent().size() * 4500 * 0.2;
    }

    @Override
    public double calculeMoyenne() {
        return d.getAllGrade().stream()
                .mapToDouble(Grade::getValueGrade)
                .average()
                .orElse(0.0);
    }
}