package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Objects;

/**
 * Classe que representa um Registro Acadêmico.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Registro extends DocumentoAcademico{
    private String estudante;
    private long matricula;

    /**
     * Construtor da classe Registro.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param autenticacao código de autenticação.
     * @param estudante nome do estudante.
     * @param matricula número de matrícula do estudante.
     */
    public Registro(String criador, CodigoCurso codigoCurso, int paginas, long autenticacao, String estudante, long matricula){
        super(criador, codigoCurso, paginas, autenticacao);
        this.estudante = estudante;
        this.matricula = matricula;
    }

    /**
     * Retorna o nome do estudante.
     * @return nome do estudante.
     */
    public String getEstudante(){
        return estudante;
    }

    /**
     * Retorna o número de matrículo do estudante.
     * @return número de matrícula.
     */
    public long getMatricula(){
        return matricula;
    }
    
    /**
     * Compara esse registro com outro objeto.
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

        Registro registro = (Registro) obj;
        if(this.estudante.equals(registro.estudante) && this.matricula == registro.matricula){
            return true;
        } else{
            return false;
        }
    }

    /**
     * Retorna um código hash para esse registro.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(super.hashCode(), estudante, matricula);
    }
}