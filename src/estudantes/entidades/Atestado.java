package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Objects;

/**
 * Classe que representa um Atestado.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Atestado extends Registro{
    private String descricao;
    private String categoria;
    
    /**
     * Construtor da classe Atestado.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param autenticacao código de autenticação.
     * @param estudante nome do estudante.
     * @param matricula número de matrícula do estudante.
     * @param descricao descrição do atestado.
     * @param categoria categoria do atestado.
     */
    public Atestado(String criador, CodigoCurso codigoCurso, int paginas, long autenticacao, String estudante, long matricula, String descricao, String categoria){
        super(criador, codigoCurso, paginas, autenticacao, estudante, matricula);
        this.descricao = descricao;
        this.categoria = categoria;
    }

    /**
     * Retorna a descrição do atestado.
     * @return descrição do atestado.
     */
    public String getDescricao(){
        return descricao;
    }

    /**
     * Retorna a categoria do atestado.
     * @return categoria do atestado.
     */
    public String getCategoria(){
        return categoria;
    }
    
    /**
     * Compara esse atestado com outro objeto.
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

        Atestado atestado = (Atestado) obj;
        if(this.descricao.equals(atestado.descricao) && this.categoria.equals(atestado.categoria)){
            return true;
        } else{
            return false;
        }
    }

    /**
     * Retorna um código hash para esse atestado.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(super.hashCode(), descricao, categoria);
    }
}