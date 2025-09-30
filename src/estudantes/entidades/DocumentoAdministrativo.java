package estudantes.entidades;

import professor.entidades.CodigoCurso;

public class DocumentoAdministrativo extends Documento{
    
    public DocumentoAdministrativo(String criador, CodigoCurso codigoCurso, int paginas){
        super(criador, codigoCurso, paginas);
    }

    /* public boolean equals(Object obj){
        if(obj == null){
            return false;
        }

        if(this == obj){
            return true;
        }

        if(this.getClass() != obj.getClass()){
            return false;
        }

        DocumentoAdministrativo documentoAdministrativo = (DocumentoAdministrativo) obj;
    }  */
}