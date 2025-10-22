package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Objects;

/**
 * Classe que representa um Diploma.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Diploma extends Certificado{
    private String habilitacao;

    /**
     * Construtor da classe Diploma.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param autenticacao código de autenticação.
     * @param estudante nome do estudante.
     * @param matricula número de matrícula do estudante.
     * @param descricao descrição do certificado.
     * @param habilitacao habilitação do diploma.
     */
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

    /**
     * Compara esse diploma com outro objeto.
     * 
     * @param obj objeto a ser comparado.
     * @return true se os objetos forem iguais, false caso contrário.
     */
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

    /**
     * Retorna um código hash para esse diploma.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(super.hashCode(), habilitacao);
    }
}