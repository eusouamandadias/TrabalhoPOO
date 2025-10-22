package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Arrays;
import java.util.Objects;

/**
 * Classe que representa uma Circular.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Circular extends Deliberacao{
    private String[] destinatarios;

    /**
     * Construtor da classe Circular.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param texto texto da deliberação.
     * @param destinatarios vetor com os nomes dos destinatários.
     */
    public Circular(String criador, CodigoCurso codigoCurso, int paginas, String texto, String[] destinatarios){
        super(criador, codigoCurso, paginas, texto);
        this.destinatarios = destinatarios;
    }

    /**
     * Retorna o vetor de nomes dos destinatários.
     * @return nomes dos destinatários.
     */
    public String[] getDestinatarios(){
        return destinatarios;
    }

    /**
     * Compara essa circular com outro objeto.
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

        Circular circular = (Circular) obj;
        if(Arrays.equals(this.destinatarios, circular.destinatarios)){
            return true;
        } else{
            return false;
        }
    }

    /**
     * Retorna um código hash para essa circular.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(super.hashCode(), Arrays.hashCode(destinatarios));
    }
}