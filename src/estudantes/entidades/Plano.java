package estudantes.entidades;

import professor.entidades.CodigoCurso;

import java.util.Objects;
import java.util.Arrays;

/**
 * Classe que representa um Plano.
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Plano extends DocumentoAcademico{
    private String responsavel;
    private String[] planejamento;

    public Plano(String criador, CodigoCurso codigoCurso, int paginas, long autenticacao, String responsavel, String[] planejamento){
        super(criador, codigoCurso, paginas, autenticacao);
        this.responsavel = responsavel;
        this.planejamento = planejamento;
    }

    /**
     * Retorna o nome do responsável.
     * @return nome do responsável.
     */
    public String getResponsavel(){
        return responsavel;
    }

    /**
     * Retorna o vetor de planejamento.
     * @return planejamentos.
     */
    public String[] getPlanejamento(){
        return planejamento;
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

        Plano plano = (Plano) obj;
        if(this.responsavel.equals(plano.responsavel) && Arrays.equals(this.planejamento, plano.planejamento)){
            return true;
        } else{
            return false;
        }
    }

    public int hashCode(){
        return Objects.hash(super.hashCode(), responsavel, Arrays.hashCode(planejamento));
    }
}