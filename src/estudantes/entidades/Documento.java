package estudantes.entidades;

import professor.entidades.CodigoCurso;

import java.util.Objects;

/**
 * Classe abstrata que representa um documento genérico.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public abstract class Documento {
    private String criador;
    private CodigoCurso codigoCurso;
    private int paginas;

    /**
     * Construtor da classe abstrata Documento.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     */
    public Documento(String criador, CodigoCurso codigoCurso, int paginas){
        this.criador = criador;
        this.codigoCurso = codigoCurso;
        this.paginas = paginas;
    }
    
    /**
     * Retorna o nome do criador do documento.
     * @return nome do criador.
     */
    public String getCriador(){
        return criador;
    }

    /**
     * Retorna o código do curso associado ao documento.
     * @return {@link CodigoCurso} do documento.
     */
    public CodigoCurso getCodigoCurso(){
        return codigoCurso;
    }

    /**
     * Retorna o número de páginas do documento.
     * @return total de páginas.
     */
    public int getPaginas(){
        return paginas;
    }
    
    /**
     * Compara esse documento com outro objeto para verificar se são iguais, 
     * baseando-se no criador, código do curso e número de páginas.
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

        Documento documento = (Documento) obj;
        if(this.criador.equals(documento.criador) && this.codigoCurso == documento.codigoCurso && this.paginas == documento.paginas){
            return true;
        } else{
            return false;
        }
    }

    /**
     * Retorna um código hash para esse documento, baseado no criador, código do curso e páginas.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(criador, codigoCurso, paginas);
    }
}