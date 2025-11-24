/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.uv.tcswpractica04;

import org.hibernate.Session;
import org.hibernate.Transaction;

/**
 *
 * @author Sammy Guergachi <sguergachi at gmail.com>
 */
public class TCSWPractica04 {

    public static void main(String[] args) {
        
        Departamento dep = new Departamento();
        dep.setClave(22L);
        dep.setNombre("nombre");
        
        Empleado emp = new Empleado();
        emp.setNombre("asdasd");
        emp.setDepartamento(dep);
        emp.setClave(11L);
        emp.setDireccion("asdasdas");
        
        
        
        Session session = HibernateUtils.getSession();
        Transaction t = session.beginTransaction();
        Departamento d1 = session.get(Departamento.class, 1L);
        d1.setNombre("asdasda");
        
        emp.setDepartamento(d1);
        
        session.update(emp);
        
        t.commit();
       
        
        
        
    }
}
