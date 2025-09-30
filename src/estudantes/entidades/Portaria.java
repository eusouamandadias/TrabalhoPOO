package estudantes.entidades;

import professor.entidades.CodigoCurso;

public class Portaria extends Norma{
    private int anoInicio;
    
    public Portaria(String criador, CodigoCurso codigoCurso, int paginas, int numero, boolean valido, String texto, int anoInicio){
        super(criador, codigoCurso, paginas, numero, valido, texto);
        this.anoInicio = anoInicio;
    }

    public int getAnoInicio(){
        return anoInicio;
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

        Portaria portaria = (Portaria) obj;
        if(this.anoInicio == portaria.anoInicio){
            return true;
        } else{
            return false;
        }
    }
}