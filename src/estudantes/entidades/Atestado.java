package estudantes.entidades;

import professor.entidades.CodigoCurso;

import java.util.Objects;

/**
 * Classe que representa um Atestado.
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Atestado extends Registro{
    private String descricao;
    private String categoria;
    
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

    public int hashCode(){
        return Objects.hash(super.hashCode(), descricao, categoria);
    }
}