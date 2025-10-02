package estudantes.entidades;

import professor.entidades.CodigoCurso;

import java.util.Objects;

public class Diploma extends Certificado{
    private String habilitacao;

    public Diploma(String criador, CodigoCurso codigoCurso, int paginas, long autenticacao, String estudante, long matricula, String descricao, String habilitacao){
        super(criador, codigoCurso, paginas, autenticacao, estudante, matricula, descricao);
        this.habilitacao = habilitacao;
    }

    public String getHabilitacao(){
        return habilitacao;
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

        Diploma diploma = (Diploma) obj;
        if(this.habilitacao.equals(diploma.habilitacao)){
            return true;
        } else{
            return false;
        }
    }

    public int hashCode(){
        return Objects.hash(habilitacao);
    }
}