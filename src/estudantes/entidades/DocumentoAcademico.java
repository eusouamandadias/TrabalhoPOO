package estudantes.entidades;

import professor.entidades.CodigoCurso;

import java.util.Objects;

/**
 * Classe que representa um documento acadêmico, onde este requer autenticação.
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class DocumentoAcademico extends Documento{
    private long autenticacao;

    public DocumentoAcademico(String criador, CodigoCurso codigoCurso, int paginas, long autenticacao){
        super(criador, codigoCurso, paginas);
        this.autenticacao = autenticacao;
    }

    /**
     * Retorna o código de autenticação do documento.
     * @return código de autenticação.
     */
    public long getAutenticacao(){
        return autenticacao;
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

        DocumentoAcademico documentoAcademico = (DocumentoAcademico) obj;
        if(this.autenticacao == documentoAcademico.autenticacao){
            return true;
        } else {
            return false;
        }
    }

    public int hashCode(){
        return Objects.hash(super.hashCode(), autenticacao);
    }
}