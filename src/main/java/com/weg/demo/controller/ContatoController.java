package com.weg.demo.controller;

import com.weg.demo.model.Contato;
import com.weg.demo.service.ContatoService;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/contato")
public class ContatoController {

    private ContatoService contatoService;

    public ContatoController(ContatoService contatoService){
        this.contatoService = contatoService;
    }

    @PostMapping
    public Contato postContato(
            @RequestBody Contato contato){
        try {
            return contatoService.salvarContato(contato);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping
    public List<Contato>contatos(){
        try {
            return contatoService.listarTodos();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @PutMapping("/{id}")
    public Contato atualizaContato(
            @PathVariable int id,
            @RequestBody Contato contato
    ){
        try{
            return contato = contatoService.atualizaContatos(contato,id);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @GetMapping("{id}")
    public Contato buscaContato(
            @PathVariable int id
    ){
        try {
            return contatoService.buscaContato(id);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @DeleteMapping("{id}")
    public void deletarContato(
            @PathVariable int id
    ){
        try {
            contatoService.delete(id);
        }catch (SQLException | RuntimeException e){
            throw new RuntimeException(e.getMessage());
        }
    }


}
