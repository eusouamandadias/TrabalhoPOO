package estudantes.entidades;

import professor.entidades.CodigoCurso;

/**
 * Classe que representa um documento genérico.
 * <br><br>
 * <strong>Seu trabalho começa aqui...</strong>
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
    
    public String getCriador(){
        return criador;
    }

    public CodigoCurso getCodigoCurso(){
        return codigoCurso;
    }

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
}