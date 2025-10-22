package estudantes.entidades;

import java.util.HashMap;
import java.util.Map;

import professor.entidades.*;

/**
 * Classe que traz a lógica do algoritmo de organização e despacho de processos.
 * <br><br>
 * 
 * A estratégia implementada utiliza um sistema de "slots" para pré-definir
 * o tipo de documento que cada processo na mesa aceitará, com base em
 * probabilidades criadas por nós, a partir da observação geral do projeto.
 * Isso visa otimizar a organização e evitar a violação das
 * regras da secretaria.
 * <br><br>
 * 
 * @author Amanda Dias(2510101045) e Rafaela Pacheco(2510101040)
 */
public class Burocrata {
    private int estresse = 0;
    private Mesa mesa;
    private Universidade universidade;

    private Map<Processo, String[]> slotProcessos = new HashMap<>();
    private Map<Processo, Integer> contadoresOciosidade = new HashMap<>();
    
    /**
     * Probabilidades para definição dos slots
     * Como definimos essas probabilidades:
     * Observamos que a maioria dos documentos são de graduação, visto que temos
     * 7/10 cursos.
     * Portanto, definimos uma probabilidade maior para processos de graduação.
     */
    final double PROB_GRADUACAO = 0.7;
    final double PROB_POS_GRADUACAO = 0.3;

    /**
     * Probabilidades para tipos de documentos
     */
    final double PROB_DOC_ADMINISTRATIVO = 0.45;
    final double PROB_DOC_ACADEMICO = 0.25;
    final double PROB_DIPLOMA_CERTIFICADO_ATA = 0.15;
    final double PROB_ATESTADO = 0.10;
    final double PROB_DOC_SUBSTANCIAL = 0.05;

    /**
     * Vezes que trabalhar() pode ser chamado sem que um processo seja alterado
     */
    final int LIMITE_DE_CHAMADAS_SEM_TRABALHO = 10;

    /**
     * Definindo valor máximo de páginas por processo
     */
    final int MAX_PAGINAS_POR_PROCESSO = 250;

    /**
     * Construtor de Burocrata.
     * 
     * @param m mesa com os processos
     * @param u universidade com os montes dos cursos e a secretaria
     */
    public Burocrata(Mesa m, Universidade u) {
        this.mesa = m;
        this.universidade = u;

        // Inicializando os slots de processos
        for (Processo processo : mesa.getProcessos()) {
            definirSlotProcesso(processo);
        }
    }

    /**
     * Retorna o nível de estresse atual do burocrata.
     * 
     * @return valor inteiro de estresse.
     */
    public int getEstresse() {
        return estresse;
    }

    /**
     * Define ou redefine o "slot" de um processo.
     * <br><br>
     * 
     * Um slot é composto pelo nível do curso (GRAD/POS) e pelo tipo de documento
     * (ex: "atestado", "documento_substancial").
     * A redefinição ocorre se o processo é novo (ainda não está no mapa) ou
     * se atingiu o limite de ociosidade.
     * <b>
     * Regra (1):
     * </b>
     * Um processo não pode conter Documentos de cursos de graduação e
     * cursos de pós-graduação ao mesmo tempo quando for despachado.
     * 
     * @param processo
     */
    private void definirSlotProcesso(Processo processo) {
        double random = Math.random();

        // Verificando se o processo precisa ser alterado:
        // Opção 1: Não foi definido ainda
        // Opção 2: Está ocioso há muito tempo (LIMITE_DE_CHAMADAS_SEM_TRABALHO)
        boolean foiDefinido = slotProcessos.containsKey(processo);
        boolean estaOciosoDemais = false;
        if (foiDefinido) {
            estaOciosoDemais = contadoresOciosidade.get(processo) >= LIMITE_DE_CHAMADAS_SEM_TRABALHO;
        }
        if (!foiDefinido || estaOciosoDemais) {
            String[] slot = new String[2];

            // Definindo se o processo é de graduação ou pós-graduação
            if (random < PROB_GRADUACAO) {
                slot[0] = "GRADUACAO";
            } else {
                slot[0] = "POS_GRADUACAO";
            }

            /* começo de código gerado por IA */

            // Tivemos dificuldade em definir as probabilidades para os tipos de documentos,
            // então pedimos para o ChatGPT.

            // Cálculo soma as probabilidades anteriores para criar "limites" ou "tetos"
            // sequenciais, permitindo que o
            // código verifique de forma eficiente em qual faixa de probabilidade o número
            // aleatório se encaixa, da menor para a maior.

            // Definindo o tipo de slot reservado para o processo

            // 5% de chance
            if (random < PROB_DOC_SUBSTANCIAL) {
                slot[1] = "documento_substancial";
            }
            // 10% de chance (entre 0.05 e 0.15)
            else if (random < PROB_DOC_SUBSTANCIAL + PROB_ATESTADO) {
                slot[1] = "atestado";
            }
            // 15% de chance (entre 0.15 e 0.30)
            else if (random < PROB_DOC_SUBSTANCIAL + PROB_ATESTADO + PROB_DIPLOMA_CERTIFICADO_ATA) {
                slot[1] = "diploma_certificado_ata";
            }
            // 25% de chance (entre 0.30 e 0.55)
            else if (random < PROB_DOC_SUBSTANCIAL + PROB_ATESTADO + PROB_DIPLOMA_CERTIFICADO_ATA
                    + PROB_DOC_ACADEMICO) {
                slot[1] = "documento_academico";
            }
            // 45% de chance restante
            else {
                slot[1] = "documento_administrativo";
            }
            /* fim de código gerado por IA */

            // Adicionando o slot definido para o processo
            slotProcessos.put(processo, slot);

            // Definindo o contador de ociosidade do processo como 0 (foi alterado agora)
            // A cada chamada de trabalhar() que não alterar o processo, esse contador será
            // incrementado em 1 para que possamos controlar a ociosidade
            contadoresOciosidade.put(processo, 0);
        }
    }

    /**
     * Verifica se um documento é compatível com o slot pré-definido para um processo.
     * <br><br>
     * 
     * Designa a verificação para métodos auxiliares (verificarSlot*) com base no tipo
     * de slot.
     * 
     * @param documento documento a ser verificado.
     * @param processo processo com o slot definido.
     * @return true se o documento for compatível, false caso contrário.
     */
    private boolean verificarCompatibilidadeDocumentoProcesso(Documento documento, Processo processo) {
        String[] slot = slotProcessos.get(processo);

        // Se o slot for "atestado", aceita apenas atestados
        if (slot[1].equals("atestado")) {
            return verificarSlotAtestado(processo, documento);
        }
        // Se o slot for "diploma_certificado_ata", aceita apenas diplomas
        else if (slot[1].equals("diploma_certificado_ata")) {
            return verificarSlotDiplomaCertificadoAta(processo, documento);
        }
        // Se o slot for "documento_substancial", aceita apenas documentos
        // administrativos com 100 ou mais páginas
        else if (slot[1].equals("documento_substancial")) {
            return verificarSlotDocumentoSubstancial(processo, documento);
        }
        // Se o slot for "documento_academico", aceita apenas documentos acadêmicos
        else if (slot[1].equals("documento_academico")) {
            return verificarSlotDocumentoAcademico(processo, documento);
        }
        // Se o slot for "documento_administrativo", aceita
        // apenas documentos administrativos
        else {
            return verificarSlotDocumentoAdministrativo(processo, documento);
        }

    }

    /**
     * Verifica a compatibilidade para o slot "atestado".
     * <br>
     * <b>
     * Regra (7):
     * </b>
     * Aceita apenas Atestados e todos devem ser da mesma
     * categoria.
     * 
     * @param processo processo (para verificar documentos existentes).
     * @param documento novo documento.
     * @return true se compatível, false caso contrário.
     */
    private boolean verificarSlotAtestado(Processo processo, Documento documento) {
        // Verificando se o documento é um atestado e se não for, retorna false
        if (!(documento instanceof Atestado)) {
            return false;
        }

        // Atestados de diferentes categorias não podem estar em um mesmo processo
        for (Documento doc : processo.pegarCopiaDoProcesso()) {
            // Verificando se o documento no processo é um atestado
            if (doc instanceof Atestado) {
                Atestado atestadoExistente = (Atestado) doc;
                Atestado atestadoNovo = (Atestado) documento;

                // Verificando se as categorias são iguais
                return atestadoExistente.getCategoria().equals(atestadoNovo.getCategoria());
            }
        }

        // Caso o processo seja do tipo atestado e não
        // haja nenhum atestado nele, aceita o novo atestado
        return true;
    }

    /**
     * Verifica a compatibilidade para o slot "diploma_certificado_ata".
     * <br>
     * <b>
     * Regra (6):
     * </b>
     * Aceita apenas Diplomas, Certificados ou Atas.
     * 
     * @param processo
     * @param documento
     * @return true se compatível, false caso contrário.
     */
    private boolean verificarSlotDiplomaCertificadoAta(Processo processo, Documento documento) {
        return documento instanceof Diploma || documento instanceof Certificado || documento instanceof Ata;
    }

    /**
     * Verifica a compatibilidade para o slot "documento_substancial".
     * <br>
     * <b>
     * Regra (4):
     * </b>
     * Aceita apenas Portarias ou Editais com 100+ páginas.
     * (A regra de validade é checada na Secretaria).
     * 
     * @param processo
     * @param documento
     * @return true se compatível, false caso contrário.
     */
    private boolean verificarSlotDocumentoSubstancial(Processo processo, Documento documento) {
        return (documento instanceof Portaria || documento instanceof Edital) && documento.getPaginas() >= 100;
    }

    /**
     * Verifica a compatibilidade para o slot "documento_academico".
     * <br>
     * <b>
     * Regra (2):
     * </b>
     * Aceita apenas documentos acadêmicos (neste caso, Histórico
     * ou Plano, já que Atestado e Diploma/Certificado têm slots próprios).
     * 
     * @param processo
     * @param documento
     * @return true se compatível, false caso contrário.
     */
    private boolean verificarSlotDocumentoAcademico(Processo processo, Documento documento) {
        return documento instanceof Historico || documento instanceof Plano;
    }

    /**
     * Verifica a compatibilidade para o slot "documento_administrativo".
     * <br>
     * <b>
     * Regra (2):
     * </b>
     * Aceita apenas documentos administrativos.
     * <br>
     * <b>
     * Regra (5):
     * </b>
     * Se o documento for Circular ou Ofício, verifica se possui
     * um destinatário em comum com outros Circulares/Ofícios já no processo.
     * 
     * @param processo
     * @param documento
     * @return true se compatível, false caso contrário.
     */
    private boolean verificarSlotDocumentoAdministrativo(Processo processo, Documento documento) {
        if (!(documento instanceof Edital) && !(documento instanceof Portaria) && !(documento instanceof Circular)
                && !(documento instanceof Oficio) && !(documento instanceof Norma)) {
            return false;
        }

        /* Diferentes Circulares e Ofícios só podem ser despachados no mesmo processo se
         * tiverem um destinatário em comum. Por exemplo, um Ofício para “Ana Moura”,
         * uma Circular para “Dulce Pontes” e “Ana Moura”, e uma Circular para “Ana
         * Moura”, “António Variações” e “Amália Rodrigues” podem ser despachados juntos
         * no mesmo processo, porque Ana Moura é o destinatário comum entre todos.
        */
        if (documento instanceof Circular || documento instanceof Oficio) {
            String[] destinatariosNovoDocumento;

            // Pegando os destinatários do novo documento
            if (documento instanceof Circular) {
                destinatariosNovoDocumento = ((Circular) documento).getDestinatarios();
            } else {
                destinatariosNovoDocumento = new String[] { ((Oficio) documento).getDestinatario() };
            }

            for (Documento doc : processo.pegarCopiaDoProcesso()) {
                // Pegando os destinatários do documento existente no processo
                if (doc instanceof Circular || doc instanceof Oficio) {
                    String[] destinatariosExistentes;
                    if (doc instanceof Circular) {
                        destinatariosExistentes = ((Circular) doc).getDestinatarios();
                    } else {
                        destinatariosExistentes = new String[] { ((Oficio) doc).getDestinatario() };
                    }

                    // Verificando se há pelo menos um destinatário em comum
                    boolean temDestinatarioComum = false;
                    for (String destExistente : destinatariosExistentes) {
                        for (String destNovo : destinatariosNovoDocumento) {
                            if (destExistente.equals(destNovo)) {
                                temDestinatarioComum = true;
                                break;
                            }
                        }
                        if (temDestinatarioComum) {
                            break;
                        }
                    }
                    // Se não houver destinatário em comum, retorna false
                    // para nem precisar continuar o laço
                    if (!temDestinatarioComum) {
                        return false;
                    }
                }

            }
        }

        // Se passou por todas as verificações, retorna true
        return true;
    }

    /**
     * Calcula e imprime no console a eficiência do burocrata.
     */
    private void mostrarEficiencia() {
        double eficiencia;
        int documentosDespachados = universidade.contarDocumentosDespachados();
        int processosDespachados = universidade.contarProcessosDespachados();
        int documentosCriados = universidade.contarDocumentosCriados();
        int estresse = universidade.verificarEstresseDoBurocrata();

        eficiencia = ((double) documentosDespachados / processosDespachados)
                * ((double) documentosDespachados / documentosCriados)
                / Math.pow((estresse + 1), 0.5);

        System.out.println("Eficiência do Burocrata: " + eficiencia);
    }

    /**
     * Executa a lógica de criação e despacho dos processos.
     * <br>
     * <br>
     * Esse método é o único método de controle invocado durante a simulação
     * da universidade.
     * <br>
     * <br>
     * Aqui podem ser feitas todas as verificações sobre os documentos nos
     * montes dos cursos e dos processos abertos na mesa do Burocrata. A partir
     * dessas informações, você pode colocar documentos nos processos abertos
     * e despachar os processos para a secretaria acadêmica.
     * <br>
     * <br>
     * Cuidado com a complexidade do seu algoritmo, porque se ele demorar muito
     * serão criados menos documentos na sua execução e sua produtividade geral
     * vai cair.
     * <br>
     * <br>
     * Esse método será chamado a cada 100 milissegundos pelo simulador da
     * universidade.
     * <br>
     * <br>
     * <strong>O burocrata não pode manter documentos com ele</strong> depois
     * que o método trabalhar terminar de executar, ou seja, você deve devolver
     * para os montes dos cursos todos os documentos que você removeu dos montes
     * dos cursos.
     * 
     * @see professor.entidades.Universidade#despachar(Processo)
     * @see professor.entidades.Universidade#removerDocumentoDoMonteDoCurso(estudantes.entidades.Documento,
     *      professor.entidades.CodigoCurso)
     * @see professor.entidades.Universidade#devolverDocumentoParaMonteDoCurso(estudantes.entidades.Documento,
     *      professor.entidades.CodigoCurso)
     */
    public void trabalhar() {
        for (Processo processo : mesa.getProcessos()) {
            definirSlotProcesso(processo);

            // Criando variável auxiliar para verificar se o processo foi alterado
            boolean processoAlterado = false;

            // Criando variável auxiliar para parar os laços
            // quando o processo precisar ser despachado
            boolean processoPrecisaSerDespachado = false;

            // Iterando sobre os documentos do monte de todos os cursos
            for (CodigoCurso codigo : CodigoCurso.values()) {
                // Pegando uma cópia do monte do curso para iterar sobre ele
                Documento[] documentosNoMonte = universidade.pegarCopiaDoMonteDoCurso(codigo);

                for (Documento documento : documentosNoMonte) {
                    // Verificando se o documento é compatível com o processo
                    boolean compatibilidade = verificarCompatibilidadeDocumentoProcesso(documento, processo);
                    boolean processoTemEspaco = true;

                    // Iniciando contador de páginas do processo com
                    // o número de páginas do documento sendo avaliado
                    int numeroPaginas = documento.getPaginas();
                    for (Documento doc : processo.pegarCopiaDoProcesso()) {
                        numeroPaginas += doc.getPaginas();
                    }
                    if (numeroPaginas > MAX_PAGINAS_POR_PROCESSO) {
                        processoTemEspaco = false;
                    }

                    if (compatibilidade && processoTemEspaco) {
                        // Removendo o documento do monte do curso
                        universidade.removerDocumentoDoMonteDoCurso(documento, codigo);

                        // Adicionando o documento ao processo
                        processo.adicionarDocumento(documento);

                        processoAlterado = true;
                    }

                    // Despachando o processo se tivermos tido problema de espaço
                    if (!processoTemEspaco) {
                        processoAlterado = true;
                        processoPrecisaSerDespachado = true;
                        break;
                    }
                }

                if (processoPrecisaSerDespachado) {
                    break;
                }
            }

            // Verificando se o processo foi alterado e atualizando o contador de ociosidade
            if (processoAlterado) {
                contadoresOciosidade.put(processo, 0);
            } else {
                int contadorAtual = contadoresOciosidade.get(processo);
                contadoresOciosidade.put(processo, contadorAtual + 1);
            }
            // Despachando o processo se necessário
            if (processoPrecisaSerDespachado) {
                universidade.despachar(processo);
            }
        }

        // Mostrando a eficiência do burocrata
        mostrarEficiencia();

    }

    /**
     * Aumenta o estresse do burocrata em 1 ponto.
     * <br><br>
     * 
     * Chamado pela Secretaria quando uma regra (exceto limite de páginas) é
     * violada.
     */
    public void estressar() {
        this.estresse++;

    }

    /**
     * Aumenta o estresse do burocrata em 10 pontos.
     * <br><br>
     * 
     * Chamado pela Secretaria quando um processo excede o limite de páginas.
     */
    public void estressarMuito() {
        this.estresse += 10;

    }
}