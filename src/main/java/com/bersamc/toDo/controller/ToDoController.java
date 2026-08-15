package com.bersamc.toDo.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bersamc.toDo.entity.Tarea;


@RestController
@RequestMapping("/api/tareas")
public class ToDoController {

    private List<Tarea> tareas = new ArrayList<>();
    public ToDoController() {
        tareas.add(new Tarea(1, "Tarea 1", false));
        tareas.add(new Tarea(2, "Tarea 2", true));
        tareas.add(new Tarea(3, "Tarea 3", false));
    }

    @GetMapping
    public List<Tarea> getTareasList() {
        return tareas;
    }

    @GetMapping("/{id}")
    public Tarea getTareaPorId(@PathVariable int id) {
        for (Tarea tarea : tareas) {
            if (tarea.getId() == id) {
                return tarea;
            }
        }
        return null;
    }

    @PostMapping
    public Tarea crearTarea(@RequestBody Tarea nuevaTarea) {
        tareas.add(nuevaTarea);
        return nuevaTarea;
    }

    @DeleteMapping("/{id}")
    public String eliminarTarea(@PathVariable int id) {
        tareas.removeIf(tarea -> tarea.getId() == id);
        return "Tarea eliminada";
    }

    @PutMapping("/{id}")
    public Tarea editarTarea(@PathVariable int id, @RequestBody Tarea tareaActualizada) {
        for (Tarea tarea : tareas) {
            if (tarea.getId() == id) {
                tarea.setNombre(tareaActualizada.getNombre());
                tarea.setCompletada(tareaActualizada.isCompletada());
                return tarea;
            }
        }
        return null;
    }


}
