
package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Objects;
import java.util.Arrays;

/**
 * Classe que representa uma Ata de reunião.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Ata extends Documento {
    private int numero;
    private String texto;
    private String[] presentes;

    /**
     * Contrutor da classe Ata.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param numero número da ata.
     * @param texto texto da ata.
     * @param presentes vetor com os nomes dos presentes.
     */
    public Ata(String criador, CodigoCurso codigoCurso, int paginas, int numero, String texto, String[] presentes) {
        super(criador, codigoCurso, paginas);
        this.numero = numero;
        this.texto = texto;
        this.presentes = presentes;
    }

    /**
     * Retorna o número da ata.
     * @return número da ata.
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Retorna o texto principal da ata.
     * @return texto da ata.
     */
    public String getTexto() {
        return texto;
    }

    /**
     * Retorna um vetor de nomes dos presentes.
     * @return vetor de nomes.
     */
    public String[] getPresentes() {
        return presentes;
    }

    /**
     * Compara essa ata com outro objeto, baseando-se nos atributos da ata e da superclasse.
     * 
     * @param obj objeto a ser comparado.
     * @return true se os objetos forem iguais, false caso contrário.
     */
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }

        if (this == obj) {
            return true;
        }

        if (this.getClass() != obj.getClass()) {
            return false;
        }

        Ata ata = (Ata) obj;
        if (this.numero == ata.numero && this.texto.equals(ata.texto) && Arrays.equals(this.presentes, ata.presentes)) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Retorna um código hash para essa ata.
     * 
     * @return código hash;
     */
    public int hashCode() {
        return Objects.hash(super.hashCode(), numero, texto, Arrays.hashCode(presentes));
    }
}