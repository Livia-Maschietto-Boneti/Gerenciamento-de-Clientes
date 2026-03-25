package atividade.dudaeliv5.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import atividade.dudaeliv5.Model.ClienteModel;
import atividade.dudaeliv5.Repository.ClienteRepository;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    public ClienteModel criar(ClienteModel cliente){
        return repository.save(cliente);
    }

    public List<ClienteModel> listar(){
        return repository.findAll();
    }

    public ClienteModel buscar(Long id){
        return repository.findById(id).orElse(null);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }
}