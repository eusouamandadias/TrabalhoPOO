package estudantes.entidades;

import professor.entidades.CodigoCurso;

/**
 * Classe abstrata que representa um documento administrativo.
 * <br>
 * <br>
 *
 *
 * @author Amanda Dias (2510101045) e Rafaela Pacheco (2510101040)
 */
public class DocumentoAdministrativo extends Documento {
    public DocumentoAdministrativo(String criador, CodigoCurso codigoCurso, int paginas) {
        super(criador, codigoCurso, paginas);
    }
}