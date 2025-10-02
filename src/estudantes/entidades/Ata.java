// ===================
// TESTEANDO A BRANCH 
// ===================
package estudantes.entidades;

import professor.entidades.CodigoCurso;

import java.util.Objects;
import java.util.Arrays;

public class Ata extends Documento {
    private int numero;
    private String texto;
    private String[] presentes;

    public Ata(String criador, CodigoCurso codigoCurso, int paginas, int numero, String texto, String[] presentes) {
        super(criador, codigoCurso, paginas);
        this.numero = numero;
        this.texto = texto;
        this.presentes = presentes;
    }

    public int getNumero() {
        return numero;
    }

    public String getTexto() {
        return texto;
    }

    public String[] getPresentes() {
        return presentes;
    }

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
        if (this.numero == ata.numero && this.texto.equals(ata.texto) && this.presentes.equals(ata.presentes)) {
            return true;
        } else {
            return false;
        }
    }

    public int hashCode() {
        return Objects.hash(numero, texto, Arrays.hashCode(presentes));
    }
}