import java.util.ArrayList;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        Cabecalho cabecalho = new Cabecalho();
        cabecalho.exibir();

        // Cria uma lista com as 15 questões do quiz.
        ArrayList<Questao> questoes = criarQuestoes();
        int acertos = 0;

        // Percorre a lista, exibe as questões e verifica as respostas.
        for (int i = 0; i < questoes.size(); i++) {
            System.out.println("--------------------------------------------");
            System.out.println("QUESTÃO " + (i + 1) + " DE " + questoes.size());
            Questao questao = questoes.get(i);
            questao.escrevaQuestao();
            String resposta = questao.leiaResposta();

            if (questao.isCorreta(resposta)) {
                acertos++;
            }
        }

        // Usa 100.0 para calcular a porcentagem sem divisão inteira.
        int erros = questoes.size() - acertos;
        double media = acertos * 100.0 / questoes.size();

        System.out.println("============================================");
        System.out.println("             RESULTADO FINAL");
        System.out.println("============================================");
        System.out.println("Total de questões: " + questoes.size());
        System.out.println("Total de acertos: " + acertos);
        System.out.println("Total de erros: " + erros);
        System.out.printf(Locale.forLanguageTag("pt-BR"), "Média de acertos: %.2f%%%n", media);
        System.out.println("Obrigado por participar do nosso quiz!");
        System.out.println("============================================");
    }

    // Cadastra todas as perguntas e retorna a lista.
    public static ArrayList<Questao> criarQuestoes() {
        ArrayList<Questao> questoes = new ArrayList<>();

        // Nível fácil
        // Questão 1
        questoes.add(criarQuestao(
                "O que significa a sigla CPU?",
                "A) Central de Programação Universal",
                "B) Unidade Central de Processamento",
                "C) Controle Principal de Usuários",
                "D) Unidade de Comunicação Pessoal",
                "E) Central de Processamento USB",
                "B"
        ));

        // Questão 2
        questoes.add(criarQuestao(
                "Qual destes componentes é responsável pelo armazenamento temporário de dados durante a execução de programas?",
                "A) SSD",
                "B) Placa-mãe",
                "C) Fonte de alimentação",
                "D) Memória RAM",
                "E) Monitor",
                "D"
        ));

        // Questão 3
        questoes.add(criarQuestao(
                "Qual destes é um sistema operacional?",
                "A) Windows",
                "B) Google Chrome",
                "C) Microsoft Word",
                "D) Photoshop",
                "E) Java",
                "A"
        ));

        // Questão 4
        questoes.add(criarQuestao(
                "Qual destes dispositivos é considerado um periférico de entrada?",
                "A) Monitor",
                "B) Impressora",
                "C) Teclado",
                "D) Projetor",
                "E) Caixa de som",
                "C"
        ));

        // Questão 5
        questoes.add(criarQuestao(
                "Qual destes componentes é especializado no processamento gráfico?",
                "A) Memória RAM",
                "B) Fonte de alimentação",
                "C) SSD",
                "D) Placa de rede",
                "E) GPU",
                "E"
        ));


        // Nível intermediário
        // Questão 6
        questoes.add(criarQuestao(
                "Qual é a principal função de um firewall?",
                "A) Aumentar a velocidade do processador",
                "B) Armazenar arquivos",
                "C) Controlar o tráfego de rede conforme regras de segurança",
                "D) Aumentar a memória RAM",
                "E) Compactar arquivos",
                "C"
        ));

        // Questão 7
        questoes.add(criarQuestao(
                "Qual é a principal diferença entre um SSD e um HD tradicional?",
                "A) O SSD não possui partes mecânicas móveis",
                "B) O SSD precisa de internet para funcionar",
                "C) O HD não armazena arquivos",
                "D) O SSD funciona como memória RAM",
                "E) O HD é sempre mais rápido",
                "A"
        ));

        // Questão 8
        questoes.add(criarQuestao(
                "O que é phishing?",
                "A) Uma linguagem de programação",
                "B) Um sistema operacional",
                "C) Uma técnica de compactação",
                "D) Um tipo de armazenamento",
                "E) Uma tentativa de obter informações através de fraudes e enganos",
                "E"
        ));

        // Questão 9
        questoes.add(criarQuestao(
                "Qual protocolo permite uma comunicação criptografada entre um navegador e um site?",
                "A) FTP",
                "B) HTTPS",
                "C) HTTP",
                "D) DHCP",
                "E) SMTP",
                "B"
        ));

        // Questão 10
        questoes.add(criarQuestao(
                "Qual linguagem é utilizada principalmente para estruturar páginas da web?",
                "A) Python",
                "B) Java",
                "C) SQL",
                "D) HTML",
                "E) C++",
                "D"
        ));


        // Nível difícil
        // Questão 11
        questoes.add(criarQuestao(
                "Qual é a principal função do DNS?",
                "A) Criptografar arquivos",
                "B) Bloquear vírus",
                "C) Gerenciar a memória RAM",
                "D) Criar bancos de dados",
                "E) Traduzir nomes de domínio em endereços IP",
                "E"
        ));

        // Questão 12
        questoes.add(criarQuestao(
                "Qual é o valor decimal do número binário 1010?",
                "A) 8",
                "B) 12",
                "C) 10",
                "D) 15",
                "E) 20",
                "C"
        ));

        // Questão 13
        questoes.add(criarQuestao(
                "Na programação orientada a objetos, qual conceito permite que uma classe herde características de outra?",
                "A) Encapsulamento",
                "B) Compilação",
                "C) Recursividade",
                "D) Herança",
                "E) Iteração",
                "D"
        ));

        // Questão 14
        questoes.add(criarQuestao(
                "Qual comando SQL é utilizado para consultar dados de uma tabela?",
                "A) SELECT",
                "B) DELETE",
                "C) UPDATE",
                "D) INSERT",
                "E) DROP",
                "A"
        ));

        // Questão 15
        questoes.add(criarQuestao(
                "Qual é a função da JVM (Java Virtual Machine)?",
                "A) Criar páginas HTML",
                "B) Executar o bytecode Java",
                "C) Gerenciar exclusivamente bancos de dados",
                "D) Substituir o sistema operacional",
                "E) Configurar redes de computadores",
                "B"
        ));

        return questoes;
    }

    // Preenche os atributos da classe Questao para evitar código repetido.
    public static Questao criarQuestao(String pergunta, String opcaoA,
                                       String opcaoB, String opcaoC,
                                       String opcaoD, String opcaoE, String correta) {
        Questao questao = new Questao();
        questao.pergunta = pergunta;
        questao.opcaoA = opcaoA;
        questao.opcaoB = opcaoB;
        questao.opcaoC = opcaoC;
        questao.opcaoD = opcaoD;
        questao.opcaoE = opcaoE;
        questao.correta = correta;
        return questao;
    }
}
