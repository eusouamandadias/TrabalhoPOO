package estudantes.entidades;

import professor.entidades.CodigoCurso;

import java.util.Arrays;
import java.util.Objects;

/**
 * Classe que representa um Edital.
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Edital extends Norma{
    private String[] responsaveis;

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

    public int hashCode(){
        return Objects.hash(super.hashCode(), Arrays.hashCode(responsaveis));
    }
}