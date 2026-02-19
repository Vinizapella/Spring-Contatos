package com.weg.demo.service;

import com.weg.demo.model.Contato;
import com.weg.demo.repository.ContatoRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class ContatoService {

    private ContatoRepository contatoRepository;

    public ContatoService(ContatoRepository contatoRepository){
        this.contatoRepository = contatoRepository;
    }

    public Contato salvarContato(Contato contato)throws SQLException {
        return contatoRepository.cadastrarContato(contato);
    }

    public List<Contato> listarTodos()throws SQLException {
        return contatoRepository.contatos();
    }

    public Contato atualizaContatos(Contato contato, int id)throws SQLException{
        contato.setId(id);
        contatoRepository.atualiza(contato);
        return contato;
    }

    public Contato buscaContato(int id)throws SQLException{
        return contatoRepository.buscarContato(id);
    }

    public void delete(int id)throws SQLException{
        try {
            contatoRepository.deletar(id);
        }catch (SQLException e){
            throw new RuntimeException(e.getMessage());
        }
    }

}
