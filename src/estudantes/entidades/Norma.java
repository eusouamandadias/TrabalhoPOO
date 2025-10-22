package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Objects;

/**
 * Classe que representa uma Norma.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Norma extends DocumentoAdministrativo{
    private int numero;
    private boolean valido;
    private String texto;

    /**
     * Construtor da classe Norma.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param numero número da norma.
     * @param valido status de validade da norma.
     * @param texto texto da norma.
     */
    public Norma(String criador, CodigoCurso codigoCurso, int paginas, int numero, boolean valido, String texto){
        super(criador, codigoCurso, paginas);
        this.numero = numero;
        this.valido = valido;
        this.texto = texto;
    }

    /**
     * Retorna o número da norma.
     * @return número da norma.
     */
    public int getNumero(){
        return numero;
    }

    /**
     * Verifica se a norma é válida.
     * @return true se a norma for válida, false caso contrário.
     */
    public boolean getValido(){
        return valido;
    }

    /**
     * Retorna o texto da norma.
     * @return texto da norma.
     */
    public String getTexto(){
        return texto;
    }

    /**
     * Compara essa norma com outro objeto.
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

        Norma norma = (Norma) obj;
        if(this.numero == norma.numero && this.valido == norma.valido && this.texto.equals(norma.texto)){
            return true;
        } else {
            return false;
        }
    }

    /**
     * Retorna um código hash para essa norma.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(super.hashCode(), numero, valido, texto);
    }
}