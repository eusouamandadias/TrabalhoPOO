package estudantes.entidades;

import professor.entidades.CodigoCurso;

import java.util.Objects;

/**
 * Classe que representa um Ofício.
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Oficio extends Deliberacao{
    private String destinatario;

    public Oficio(String criador, CodigoCurso codigoCurso, int paginas, String texto, String destinatario){
        super(criador, codigoCurso, paginas, texto);
        this.destinatario = destinatario;
    }

    /**
     * Retorna o nome do destinatário do ofício.
     * @return nome do destinatário.
     */
    public String getDestinatario(){
        return destinatario;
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

        Oficio oficio = (Oficio) obj;
        if(this.destinatario.equals(oficio.destinatario)){
            return true;
        } else{
            return false;
        }
    }

    public int hashCode(){
        return Objects.hash(super.hashCode(), destinatario);
    }
}