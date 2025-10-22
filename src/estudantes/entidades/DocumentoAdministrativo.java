package estudantes.entidades;

import professor.entidades.CodigoCurso;

/**
 * Classe que representa um documento administrativo.
 * <br><br>
 *
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class DocumentoAdministrativo extends Documento {
    /**
     * Construtor da classe DocumentoAdministrativo.
     * 
     * @param criador nome do criador do documento.
     * @param codigoCurso código do curso associado ao documento.
     * @param paginas número de páginas do documento.
     */
    public DocumentoAdministrativo(String criador, CodigoCurso codigoCurso, int paginas) {
        super(criador, codigoCurso, paginas);
    }
    
    /**
     * Compara este documento administrativo com outro objeto.
     * <br>
     * Essa classe não adiciona novos atributos, a comparação é
     * designada inteiramente para a superclasse {@link Documento}.
     * 
     * @param obj objeto a ser comparado.
     * @return true se os objetos forem iguais (com base nos atributos da superclasse), false caso contrário.
     */
    public boolean equals(Object obj){
        if(this == obj) return true;
        if(obj == null || this.getClass() != obj.getClass()) return false;

        DocumentoAdministrativo documentoAdministrativo = (DocumentoAdministrativo) obj;
        if(super.equals(documentoAdministrativo)){
            return true;
        } else{
            return false;
        }
    }

    /**
     * Retorna um código hash para esse documento.
     * 
     * @return código hash da superclasse.
     */
    public int hashCode(){
        return super.hashCode();
    }
}