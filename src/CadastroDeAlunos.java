import java.util.ArrayList;
import java.util.Scanner;

public class CadastroDeAlunos {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        int opcao = 0;

        ArrayList <String> nomeAluno = new ArrayList <> ();
        ArrayList <Integer> matriculaAluno = new ArrayList<>();

        while(opcao != 5){
            // Menu de opções
            System.out.println("Escolha uma opção: ");
            System.out.println();
            System.out.println("1 - Cadastrar novo aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Buscar aluno por matrícula");
            System.out.println("4 - Excluir aluno");
            System.out.println("5 - Sair");

            opcao = entrada.nextInt();


            switch (opcao){
                case 1:
                    //Cadastra o nome e a matrícula do aluno
                    System.out.println("Informe o nome do aluno");
                    entrada.nextLine();
                    String nome = entrada.next();
                    nomeAluno.add(nome);
                    System.out.println("Informe o número da matrícula do aluno");
                    int matricula = entrada.nextInt();
                    matriculaAluno.add(matricula);
                    break;
                case 2:
                    //Lista os alunos os cadastrados com suas respectivas matrículas
                    if(nomeAluno.isEmpty()){
                        System.out.println("Aluno não encontrado!");
                        continue;
                    } else {

                        for(int i = 0; i < nomeAluno.size(); i++){
                            System.out.println(
                                    "Nome: " + nomeAluno.get(i) +
                                            " | Matrícula: " + matriculaAluno.get(i)
                            );
                        }
                    }
                    break;
                case 3:
                    //Faz a busca de um aluno pelo número da matrícula
                    System.out.println("Informe a matrícula para busca:");
                    int buscaMatricula = entrada.nextInt();

                    boolean encontrado = false;

                    for (int i = 0; i < matriculaAluno.size(); i++) {

                        if (matriculaAluno.get(i) == buscaMatricula) {
                            System.out.println("Aluno encontrado!");
                            System.out.println("Nome: " + nomeAluno.get(i));
                            System.out.println("Matrícula: " + matriculaAluno.get(i));
                            encontrado = true;
                            break;
                        }
                    }

                    if (!encontrado) {
                        System.out.println("Matrícula não encontrada.");
                        continue;
                    }

                    break;

                case 4:
                    //Faz a exclusão de um aluno, buscando pelo número da matrícula
                    System.out.println("Informe o número da matrícula a ser excluída");
                    int matriculaRemove = entrada.nextInt();

                    Boolean excluir = false;

                    for(int i = 0; i < matriculaAluno.size(); i++) {

                        if (matriculaAluno.get(i) == matriculaRemove) {
                            System.out.println("Aluno encontrado!");
                            System.out.println("Nome: " + nomeAluno.get(i));
                            System.out.println("Matrícula: " + matriculaAluno.get(i));

                            System.out.println("Confirma? s/n");

                            char confirma = Character.toLowerCase(
                                    entrada.next().charAt(0)
                            );

                            if(confirma == 'n'){
                                System.out.println("Exclusão cancelada.");
                                continue;
                            }
                            else{
                                matriculaAluno.remove(i);
                                nomeAluno.remove(i);
                                excluir = true;

                                System.out.println("Aluno excluído");
                            }

                            break;

                        }
                    }
                    if (!excluir) {
                        System.out.println("Matrícula não encontrada!");
                    }
                    break;
                case 5:
                    //Sai do programa
                    break;

                default:
                    //Caso o usuário digite um valor inválido
                    System.out.println("Opção inválida!");
                    break;
            }


        }
    }
}
