package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Arrays;

//@author Amanda Dias(2510101045) e Rafaela Pacheco(2510101040)

public class Circular extends Deliberacao{
    private String[] destinatarios;

    public Circular(String criador, CodigoCurso codigoCurso, int paginas, String texto, String[] destinatarios){
        super(criador, codigoCurso, paginas, texto);
        this.destinatarios = destinatarios;
    }

    public String[] getDestinatarios(){
        return destinatarios;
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

        Circular circular = (Circular) obj;
        if(this.destinatarios.equals(circular.destinatarios)){
            return true;
        } else{
            return false;
        }
    }

    public int hashCode(){
        return Arrays.hashCode(destinatarios);
    }
}