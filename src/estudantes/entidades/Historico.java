package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Objects;
import java.util.Arrays;

//@author Amanda Dias(2510101045) e Rafaela Pacheco(2510101040)

public class Historico extends Registro{
    private double coeficiente;
    private String[] componentes;
    
    public Historico(String criador, CodigoCurso codigoCurso, int paginas, long autenticacao, String estudante, long matricula, double coeficiente, String[] componentes){
        super(criador, codigoCurso, paginas, autenticacao, estudante, matricula);
        this.coeficiente = coeficiente;
        this.componentes = componentes;
    }

    public double getCoeficiente(){
        return coeficiente;
    }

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
        if(this.coeficiente == historico.coeficiente && this.componentes.equals(historico.componentes)){
            return true;
        } else{
            return false;
        }
    }

    public int hashCode(){
        return Objects.hash(coeficiente, Arrays.hashCode(componentes));
    }
}