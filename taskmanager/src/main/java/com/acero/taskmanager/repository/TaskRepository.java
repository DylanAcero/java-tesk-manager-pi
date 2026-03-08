/*Esto ya da:
Guardar
Eliminar
Buscar
Listar
Sin escribir SQL
 */
package com.acero.taskmanager.repository;

import com.acero.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends  JpaRepository<Task, Long> {
}
