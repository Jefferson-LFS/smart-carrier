package email;

import jakarta.mail.MessagingException;

import java.util.Scanner;

public class SendTaksEmail {


    public static void main(String[] args) throws MessagingException {

        Scanner scanner = new Scanner(System.in);

        StringBuilder taks = new StringBuilder();

        MailCarrier mailCarrier = new MailCarrier();

        boolean solicitouEncerramentoDoProgama = false;

        System.out.println("- Informe os dados solicitados a seguir: ");

        System.out.println("Endereço de e-mail do remetente: ");
        mailCarrier.setSenderAddress(scanner.nextLine());

        System.out.println("Senha de App do Gmail (xxxx xxxx xxxx xxxx): ");
        mailCarrier.setSenderAppPassword(scanner.nextLine());

        System.out.println("Endereço de e-mail destinatário: ");
        mailCarrier.setRecipientAddress(scanner.nextLine());


        System.out.println("Assunto de e-mail: ");
        mailCarrier.setSubject(scanner.nextLine());

        System.out.println("- Informe a lista de tarefas a ser enviada, ou digite 'x' para sair e enviar o e-mail: ");

        while (!solicitouEncerramentoDoProgama) {

            String input = scanner.nextLine();
            solicitouEncerramentoDoProgama = input.equals("x") ?
                    solicitouEncerramentoDoProgama = true : solicitouEncerramentoDoProgama;
            if(solicitouEncerramentoDoProgama) {
                break;
            }
            taks.append("• ").append(input).append("\n");

        }
        scanner.close();

        mailCarrier.setBody(taks.toString());
        mailCarrier.sendMessage();

        System.out.println("Email enviado com sucesso!");

    }


}