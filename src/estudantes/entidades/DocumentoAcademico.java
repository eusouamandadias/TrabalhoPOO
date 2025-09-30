package estudantes.entidades;

import professor.entidades.CodigoCurso;

public class DocumentoAcademico extends Documento{
    private long autenticacao;

    public DocumentoAcademico(String criador, CodigoCurso codigoCurso, int paginas, long autenticacao){
        super(criador, codigoCurso, paginas);
        this.autenticacao = autenticacao;
    }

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
}