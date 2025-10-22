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

    public int hashCode(){
        return Objects.hash(criador, codigoCurso, paginas);
    }
}