package estudantes.entidades;

import professor.entidades.CodigoCurso;

import java.util.Objects;

/**
 * Classe que representa um Diploma.
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Diploma extends Certificado{
    private String habilitacao;

    public Diploma(String criador, CodigoCurso codigoCurso, int paginas, long autenticacao, String estudante, long matricula, String descricao, String habilitacao){
        super(criador, codigoCurso, paginas, autenticacao, estudante, matricula, descricao);
        this.habilitacao = habilitacao;
    }

    /**
     * Retorna a habilitação do diploma.
     * @return habilitação do diploma.
     */
    public String getHabilitacao(){
        return habilitacao;
    }

    public boolean equals(Object obj){ 
        if(obj == null){
            return false;
        }

        if(this == obj){
            return true;
        }

        if(this.getClass() != obj.getClass()){
            return false;
        }

        Diploma diploma = (Diploma) obj;
        if(this.habilitacao.equals(diploma.habilitacao)){
            return true;
        } else{
            return false;
        }
    }

    public int hashCode(){
        return Objects.hash(super.hashCode(), habilitacao);
    }
}