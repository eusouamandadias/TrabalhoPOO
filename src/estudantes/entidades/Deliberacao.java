package estudantes.entidades;

import professor.entidades.CodigoCurso;

import java.util.Objects;

/**
 * Classe que representa uma deliberação.
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Deliberacao extends DocumentoAdministrativo{
    private String texto;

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

    public int hashCode(){
        return Objects.hash(super.hashCode(), texto);
    }
}