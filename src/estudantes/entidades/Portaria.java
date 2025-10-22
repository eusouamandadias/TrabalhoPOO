package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Objects;

/**
 * Classe que representa uma Portaria.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Portaria extends Norma{
    private int anoInicio;
    
    /**
     * Construtor da classe Portaria.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param numero número da norma.
     * @param valido status de validade da norma.
     * @param texto texto da norma.
     * @param anoInicio ano de início.
     */
    public Portaria(String criador, CodigoCurso codigoCurso, int paginas, int numero, boolean valido, String texto, int anoInicio){
        super(criador, codigoCurso, paginas, numero, valido, texto);
        this.anoInicio = anoInicio;
    }

    /**
     * Retorna o ano de início.
     * @return ano de início.
     */
    public int getAnoInicio(){
        return anoInicio;
    }

    /**
     * Compara essa portaria com outro objeto.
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

        Portaria portaria = (Portaria) obj;
        if(this.anoInicio == portaria.anoInicio){
            return true;
        } else{
            return false;
        }
    }

    /**
     * Retorna um código hash para essa portaria.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(super.hashCode(), anoInicio);
    }
}