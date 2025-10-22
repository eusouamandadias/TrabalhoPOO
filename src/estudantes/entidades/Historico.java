package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Objects;
import java.util.Arrays;

/**
 * Classe que representa um Histórico escolar.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Historico extends Registro{
    private double coeficiente;
    private String[] componentes;
    
    /**
     * Construtor da classe Historico.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param autenticacao código de autenticação.
     * @param estudante nome do estudante.
     * @param matricula número de matrícula do estudante.
     * @param coeficiente coeficiente de rendimento.
     * @param componentes vetor com os nomes dos componentes curriculares.
     */
    public Historico(String criador, CodigoCurso codigoCurso, int paginas, long autenticacao, String estudante, long matricula, double coeficiente, String[] componentes){
        super(criador, codigoCurso, paginas, autenticacao, estudante, matricula);
        this.coeficiente = coeficiente;
        this.componentes = componentes;
    }

    /**
     * Retorna o coeficiente de rendimento.
     * @return coeficiente de rendimento.
     */
    public double getCoeficiente(){
        return coeficiente;
    }

    /**
     * Retorna o vetor de nomes dos componentes curriculares.
     * @return nomes dos componentes curriculares.
     */
    public String[] getComponentes(){
        return componentes;
    }
    
    /**
     * Compara esse histórico com outro objeto.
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

        Historico historico = (Historico) obj;
        if(this.coeficiente == historico.coeficiente && Arrays.equals(this.componentes, historico.componentes)){
            return true;
        } else{
            return false;
        }
    }

    /**
     * Retorna um código hash para esse histórico.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(super.hashCode(), coeficiente, Arrays.hashCode(componentes));
    }
}