package atividade.dudaeliv5.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import atividade.dudaeliv5.Model.ClienteModel;

public interface ClienteRepository extends JpaRepository<ClienteModel, Long> {

}