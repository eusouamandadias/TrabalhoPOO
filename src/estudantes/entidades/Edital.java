package estudantes.entidades;

import professor.entidades.CodigoCurso;

public class Edital extends Norma{
    private String[] responsaveis;

    public Edital(String criador, CodigoCurso codigoCurso, int paginas, int numero, boolean valido, String texto, String[] responsaveis){
        super(criador, codigoCurso, paginas, numero, valido, texto);
        this.responsaveis = responsaveis;
    }

    public String[] getResponsaveis(){
        return responsaveis;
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

        Edital edital = (Edital) obj;
        if(this.responsaveis.equals(edital.responsaveis)){
            return true;
        } else{
            return false;
        }
    }
}