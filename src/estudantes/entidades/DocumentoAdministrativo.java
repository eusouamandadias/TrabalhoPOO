package estudantes.entidades;

import professor.entidades.CodigoCurso;

/**
 * Classe que representa um documento administrativo.
 * <br><br>
 *
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class DocumentoAdministrativo extends Documento {
    public DocumentoAdministrativo(String criador, CodigoCurso codigoCurso, int paginas) {
        super(criador, codigoCurso, paginas);
    }
    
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

    public int hashCode(){
        return super.hashCode();
    }
}