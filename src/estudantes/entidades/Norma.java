package estudantes.entidades;

import professor.entidades.CodigoCurso;

import java.util.Objects;

/**
 * Classe que representa uma Norma.
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Norma extends DocumentoAdministrativo{
    private int numero;
    private boolean valido;
    private String texto;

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

    public int hashCode(){
        return Objects.hash(super.hashCode(), numero, valido, texto);
    }
}