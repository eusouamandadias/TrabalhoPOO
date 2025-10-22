package estudantes.entidades;

import professor.entidades.CodigoCurso;

import java.util.Objects;

/**
 * Classe que representa um Certificado.
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class Certificado extends Registro{
    private String descricao;

    public Certificado(String criador, CodigoCurso codigoCurso, int paginas, long autenticacao, String estudante, long matricula, String descricao){
        super(criador, codigoCurso, paginas, autenticacao, estudante, matricula);
        this.descricao = descricao;
    }

    /**
     * Retorna a descrição do certificado.
     * @return descrição do certificado.
     */
    public String getDescricao(){
        return descricao;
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

        Certificado certificado = (Certificado) obj;
        if(this.descricao.equals(certificado.descricao)){
            return true;
        } else{
            return false;
        }
    }

    public int hashCode(){
        return Objects.hash(super.hashCode(), descricao);
    }
}