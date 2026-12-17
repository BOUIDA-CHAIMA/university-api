package edu.poytechmonastir.demo.Repository;

import edu.poytechmonastir.demo.entities.Logs;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface LogsRepository extends CrudRepository<Logs, Integer> {

    // Naming Method : tous les logs d'un user (Logs.user.id)
    List<Logs> findByUserId(Integer userId);
}
