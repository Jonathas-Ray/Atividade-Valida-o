package br.com.example.services;

import br.com.example.entitties.Pessoa;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PessoaService {
    private List<Pessoa> cadastrados;
    private String EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$";
    private Pattern EMAIL_PATTERN = Pattern.compile(EMAIL_REGEX);

    public PessoaService(){}
    public PessoaService(ArrayList<Pessoa> pessoas){
        this.cadastrados = pessoas;
    }

    public void tryAddPessoa(Pessoa pessoa){
        if ((checkNome(pessoa)) && (checkIdade(pessoa))){
            if (checarEmail(pessoa)){
                cadastrarPessoa(pessoa);
            } else {
                System.out.println("Email Inválido");
            }
        } else {
            System.out.println("Identificação incorreta");
        }
    }

    private void cadastrarPessoa(Pessoa pessoa){
        this.cadastrados.add(pessoa);
    }

    public boolean checarEmail (Pessoa pessoa) {
        if (pessoa.getEmail() == null) {
            return false;
        }
        Matcher matcher = EMAIL_PATTERN.matcher(pessoa.getEmail());
        return matcher.matches();
    }

    public boolean checkIdade(Pessoa pessoa){
        if (pessoa.getIdade() > 0){
            return true;
        }
        return false;
    }

    public boolean checkNome(Pessoa pessoa){
        if (!pessoa.getNome().isBlank()){
            return true;
        }
        return false;
    }


}
