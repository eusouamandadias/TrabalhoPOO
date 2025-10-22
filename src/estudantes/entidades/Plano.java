package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Objects;
import java.util.Arrays;

/**
 * Classe que representa um Plano.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Plano extends DocumentoAcademico{
    private String responsavel;
    private String[] planejamento;

    /**
     * Construtor da classe Plano.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param autenticacao código de autenticação.
     * @param responsavel nome do responsável pelo plano.
     * @param planejamento vetor de planejamento.
     */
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

    
    /**
     * Compara esse plano com outro objeto.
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

        Plano plano = (Plano) obj;
        if(this.responsavel.equals(plano.responsavel) && Arrays.equals(this.planejamento, plano.planejamento)){
            return true;
        } else{
            return false;
        }
    }

    /**
     * Retorna um código hash para esse plano.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(super.hashCode(), responsavel, Arrays.hashCode(planejamento));
    }
}