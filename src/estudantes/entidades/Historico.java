package estudantes.entidades;

import professor.entidades.CodigoCurso;

import java.util.Objects;
import java.util.Arrays;

/**
 * Classe que representa um Histórico escolar.
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Historico extends Registro{
    private double coeficiente;
    private String[] componentes;
    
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

    public int hashCode(){
        return Objects.hash(super.hashCode(), coeficiente, Arrays.hashCode(componentes));
    }
}