package com.alexis.tareas.app;

import com.alexis.tareas.dao.ConexionBD;
import com.alexis.tareas.dao.TareaDao;
import com.alexis.tareas.model.Tarea;

public class Main {
    public static void main(String[] args) {
    
        TareaDao tareaDao = new TareaDao();

        // Crear una nueva tarea
        Tarea tarea1 = new Tarea(0, "Comprar comestibles", "Comprar leche, pan y huevos", new java.util.Date(), "Pendiente");
        tareaDao.insertarTarea(tarea1);

        // Listar todas las tareas
        System.out.println("Lista de tareas:");
        for (Tarea tarea : tareaDao.findAll()) {
            System.out.println(tarea);
        }

        // Actualizar una tarea
        tarea1.setDescripcion("Descripción actualizada");
        tareaDao.update(tarea1);

        //Buscar tarea por ID
        Tarea tareaBuscada = tareaDao.findById(tarea1.getId());
        System.out.println("Tarea buscada por ID: " + tareaBuscada);


        // Eliminar una tarea
        tareaDao.delete(tarea1.getId());
        System.out.println("Tarea eliminada.");

        // comprobar lista final
        System.out.println("Lista de tareas después de la eliminación:");
        for (Tarea tarea : tareaDao.findAll()) {
            System.out.println(tarea);
        }
    }
}