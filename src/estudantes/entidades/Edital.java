package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Arrays;
import java.util.Objects;

/**
 * Classe que representa um Edital.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Edital extends Norma{
    private String[] responsaveis;

    /**
     * Construtor da classe Edital.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param numero número da norma.
     * @param valido status de validade da norma.
     * @param texto texto da norma.
     * @param responsaveis vetor com os nomes dos responsáveis.
     */
    public Edital(String criador, CodigoCurso codigoCurso, int paginas, int numero, boolean valido, String texto, String[] responsaveis){
        super(criador, codigoCurso, paginas, numero, valido, texto);
        this.responsaveis = responsaveis;
    }

    /**
     * Retorna o vetor de nomes dos responsáveis.
     * @return vetor de nomes.
     */
    public String[] getResponsaveis(){
        return responsaveis;
    }

    /**
     * Compara esse edital com outro objeto.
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

        Edital edital = (Edital) obj;
        if(Arrays.equals(this.responsaveis, edital.responsaveis)){
            return true;
        } else{
            return false;
        }
    }

    /**
     * Retorna um código hash para essa edital.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(super.hashCode(), Arrays.hashCode(responsaveis));
    }
}