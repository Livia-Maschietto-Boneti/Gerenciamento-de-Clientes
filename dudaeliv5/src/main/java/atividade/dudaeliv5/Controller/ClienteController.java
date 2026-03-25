package atividade.dudaeliv5.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import atividade.dudaeliv5.Model.ClienteModel;
import atividade.dudaeliv5.Service.ClienteService;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ClienteModel criar(@RequestBody ClienteModel cliente){
        return clienteService.criar(cliente);
    }

    @GetMapping
    public List<ClienteModel> listar(){
        return clienteService.listar();
    }

    @GetMapping("/{id}")
    public ClienteModel buscar(@PathVariable Long id){
        return clienteService.buscar(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        clienteService.deletar(id);
    }
}