package org.uv.tcswpractica04;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.uv.tcswpractica04.HibernateUtils;

public class DAODepartamento implements IDAOGeneral<Departamento, Long> {

    @Override
    public boolean guardar(Departamento pojo) {
        Session sc = HibernateUtils.getSession();
        Transaction ts = sc.beginTransaction();
        sc.save(pojo);
        ts.commit();
        sc.close();
        return true;
    }

    @Override
    public Departamento eliminar(Long id) {
        Session sc = HibernateUtils.getSession();
        Transaction ts = sc.beginTransaction();
        Departamento departamento = findById(id);
        if (departamento != null) {
            sc.delete(departamento);
            ts.commit();
        } else {
            ts.rollback();
        }
        sc.close();
        return departamento;
    }

    @Override
    public Departamento modificar(Departamento pojo, Long id) {
        Session sc = HibernateUtils.getSession();
        Transaction ts = sc.beginTransaction();
        Departamento departamento = findById(id);
        if (departamento != null) {
            departamento.setNombre(pojo.getNombre());
            sc.update(departamento);
            ts.commit();
        } else {
            ts.rollback();
        }
        sc.close();
        return departamento;
    }

    @Override
    public Departamento findById(Long id) {
        Session sc = HibernateUtils.getSession();
        Departamento departamento = (Departamento) sc.get(Departamento.class, id);
        sc.close();
        return departamento;
    }

    @Override
    public List<Departamento> findAll() {
        Session sc = HibernateUtils.getSession();
        @SuppressWarnings("unchecked")
        List<Departamento> lista = sc.createQuery("FROM Departamento").list();
        sc.close();
        return lista;
    }
}
