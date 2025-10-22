package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Objects;

/**
 * Classe que representa um Certificado.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Certificado extends Registro{
    private String descricao;

    /**
     * Construtor da classe Certificado.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param autenticacao código de autenticação.
     * @param estudante nome do estudante.
     * @param matricula número de matrícula do estudante.
     * @param descricao descrição do certificado.
     */
    public Certificado(String criador, CodigoCurso codigoCurso, int paginas, long autenticacao, String estudante, long matricula, String descricao){
        super(criador, codigoCurso, paginas, autenticacao, estudante, matricula);
        this.descricao = descricao;
    }

    /**
     * Retorna a descrição do certificado.
     * @return descrição do certificado.
     */
    public String getDescricao(){
        return descricao;
    }

    /**
     * Compara esse certificado com outro objeto.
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

        Certificado certificado = (Certificado) obj;
        if(this.descricao.equals(certificado.descricao)){
            return true;
        } else{
            return false;
        }
    }

    /**
     * Retorna um código hash para esse certificado.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(super.hashCode(), descricao);
    }
}