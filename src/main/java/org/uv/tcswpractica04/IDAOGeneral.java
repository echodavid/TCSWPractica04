/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.uv.tcswpractica04;

import java.util.List;

/**
 * 
 * @author Sammy Guergachi <sguergachi at gmail.com>
 */
public interface IDAOGeneral<T, ID> {
    public boolean guardar(T pojo);
    public T eliminar(ID id);
    public T modificar(T pojo, ID id);
    public T findById(ID id);
    public List<T> findAll();

}
