package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Objects;

/**
 * Classe que representa um Ofício.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Oficio extends Deliberacao{
    private String destinatario;

    /**
     * Construtor da classe Oficio.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param texto texto da deliberação.
     * @param destinatario nome do destinatário.
     */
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

    /**
     * Compara esse ofício com outro objeto.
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

        Oficio oficio = (Oficio) obj;
        if(this.destinatario.equals(oficio.destinatario)){
            return true;
        } else{
            return false;
        }
    }

    /**
     * Retorna um código hash para esse ofício.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(super.hashCode(), destinatario);
    }
}