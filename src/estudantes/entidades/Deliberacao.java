package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Objects;

/**
 * Classe que representa uma deliberação.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Deliberacao extends DocumentoAdministrativo{
    private String texto;

    /**
     * Construtor da classe Deliberacao.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param texto texto da deliberação.
     */
    public Deliberacao(String criador, CodigoCurso codigoCurso, int paginas, String texto){
        super(criador, codigoCurso, paginas);
        this.texto = texto;
    }

    /**
     * Retorna o texto da deliberação.
     * @return texto da deliberação.
     */
    public String getTexto(){
        return texto;
    }

    /**
     * Compara essa deliberação com outro objeto.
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

        Deliberacao deliberacao = (Deliberacao) obj;
        if(this.texto.equals(deliberacao.texto)){
            return true;
        } else{
            return false;
        }
    }

    /**
     * Retorna um código hash para essa deliberação.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(super.hashCode(), texto);
    }
}