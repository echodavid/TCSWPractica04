package org.uv.tcswpractica04;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.uv.tcswpractica04.HibernateUtils;

public class DAOEmpleado implements IDAOGeneral<Empleado, Long> {

    @Override
    public boolean guardar(Empleado pojo) {
        Session sc = HibernateUtils.getSession();
        Transaction ts = sc.beginTransaction();
        sc.save(pojo);
        ts.commit();
        sc.close();
        return true;
    }

    @Override
    public Empleado eliminar(Long id) {
        Session sc = HibernateUtils.getSession();
        Transaction ts = sc.beginTransaction();
        Empleado empleado = findById(id);
        if (empleado != null) {
            sc.delete(empleado);
            ts.commit();
        } else {
            ts.rollback();
        }
        sc.close();
        return empleado;
    }

    @Override
    public Empleado modificar(Empleado pojo, Long id) {
        Session sc = HibernateUtils.getSession();
        Transaction ts = sc.beginTransaction();
        Empleado empleado = findById(id);
        if (empleado != null) {
            empleado.setNombre(pojo.getNombre());
            empleado.setDireccion(pojo.getDireccion());
            empleado.setTelefono(pojo.getTelefono());
            empleado.setDepartamento(pojo.getDepartamento());
            sc.update(empleado);
            ts.commit();
        } else {
            ts.rollback();
        }
        sc.close();
        return empleado;
    }

    @Override
    public Empleado findById(Long id) {
        Session sc = HibernateUtils.getSession();
        Empleado empleado = (Empleado) sc.get(Empleado.class, id);
        sc.close();
        return empleado;
    }

    @Override
    public List<Empleado> findAll() {
        Session sc = HibernateUtils.getSession();
        @SuppressWarnings("unchecked")
        List<Empleado> lista = sc.createQuery("FROM Empleado").list();
        sc.close();
        return lista;
    }
}
