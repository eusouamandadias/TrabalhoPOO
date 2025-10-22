package estudantes.entidades;

import professor.entidades.CodigoCurso;
import java.util.Objects;

/**
 * Classe que representa um documento acadêmico, onde este requer autenticação.
 * <br><br>
 * 
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class DocumentoAcademico extends Documento{
    private long autenticacao;

    /**
     * Construtor da classe DocumentoAcademico.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     * @param autenticacao código de autenticação.
     */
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

    /**
     * Compara esse documento acadêmico com outro objeto, 
     * baseando-se na autenticação e nos atributos da superclasse.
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

        DocumentoAcademico documentoAcademico = (DocumentoAcademico) obj;
        if(this.autenticacao == documentoAcademico.autenticacao){
            return true;
        } else {
            return false;
        }
    }

    /**
     * Retorna um código hash para esse documento, baseado na autenticação e nos atributos da superclasse.
     * @return código hash.
     */
    public int hashCode(){
        return Objects.hash(super.hashCode(), autenticacao);
    }
}