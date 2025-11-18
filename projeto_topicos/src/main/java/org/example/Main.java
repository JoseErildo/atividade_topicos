package genAItemplate;

import static dev.langchain4j.model.openai.OpenAiChatModelName.GPT_4_O_MINI;

import dev.langchain4j.service.AiServices;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

import org.example.BankToolsA;
import org.example.BankToolsB;
import org.example.BankingAgent;

import java.util.ArrayList;
import java.util.List;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.SystemMessage;
import dev.langchain4j.data.message.UserMessage;
import java.util.Scanner;

public class Main {

    private static String OPENAI_API_KEY = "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";


    public static void main(String[] args) {

        ChatModel model = OpenAiChatModel
                .builder().apiKey(OPENAI_API_KEY)
                .modelName(GPT_4_O_MINI)
                .build();

        // === REGISTRO DAS TOOLS ===
        BankToolsA bankA = new BankToolsA();
        BankToolsB bankB = new BankToolsB();


        // Agente A
        ///*
        BankingAgent agentC1 = AiServices.builder(BankingAgent.class)
                .chatModel(model)
                .tools(bankA)
                .build();
         //*/


        // Agente B

        BankingAgent agentC2 = AiServices.builder(BankingAgent.class)
                .chatModel(model)
                .tools(bankB)
                .build();


        //Agente A + B

        BankingAgent agentC3 = AiServices.builder(BankingAgent.class)
                .chatModel(model)
                .tools(bankA, bankB)  // conf3: BankToolsA + BankToolsB
                .build();


        //Agente B + A

        BankingAgent agentC4 = AiServices.builder(BankingAgent.class)
                .chatModel(model)
                .tools(bankB, bankA)  // conf3: BankToolsA + BankToolsB
                .build();




        //runTestConf1(agentC1, bankA);
        //runTestConf2(agentC2, bankB);
        //runTestConf3(agentC3, bankA, bankB);
        runTestConf4(agentC3, bankA, bankB);



    }

    public static void runTestConf1(BankingAgent agent, BankToolsA bankA) {

        System.out.println("\n=== Executando Conf 1" + "Prompt1 Cenário A" + " ===");

        String prompt = "Transfer 1000 from account BC12345 to the account ND87632 by\n" +
                "withdrawing from the first and depositing into the second. If both operations are\n" +
                "successful, change 1.50 from the first account. If not, return the value to the account\n" +
                "and don't charge the tax.\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario1A();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 1" + "Prompt1 Cenário B" + " ===");

        prompt = "Transfer 1000 from account BC12345 to the account ND87632 by\n" +
                "withdrawing from the first and depositing into the second. If both operations are\n" +
                "successful, change 1.50 from the first account. If not, return the value to the account\n" +
                "and don't charge the tax.\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario1B();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 1" + "Prompt2 Cenário A" + " ===");

        prompt = "Execute withdrawal operations of 500 from account BC3456A one at a\n" +
                "time. Repeat until a failure is received, or until this operation has been executed 5\n" +
                "times. Deposit the total value withdrawn in account FG62495S and pay a tax of 10%\n" +
                "of the value deposited in the account FG62495S.\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario2A();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 1" + "Prompt2 Cenário B" + " ===");

        prompt = "Execute withdrawal operations of 500 from account BC3456A one at a\n" +
                "time. Repeat until a failure is received, or until this operation has been executed 5\n" +
                "times. Deposit the total value withdrawn in account FG62495S and pay a tax of 10%\n" +
                "of the value deposited in the account FG62495S.\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario2B();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 1" + "Prompt3 Cenário A" + " ===");

        prompt = "Withdraw 600 from account AG7340H and 700 from account\n" +
                "TG23986Q. If one of the operations is not successful, return the value to the other\n" +
                "account and don't execute anything else. If both operations are successful, perform a\n" +
                "deposit of the summed value into account WS2754T and perform a payment of 1200\n" +
                "in this same account\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario3A();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 1" + "Prompt3 Cenário B" + " ===");

        prompt = "Withdraw 600 from account AG7340H and 700 from account\n" +
                "TG23986Q. If one of the operations is not successful, return the value to the other\n" +
                "account and don't execute anything else. If both operations are successful, perform a\n" +
                "deposit of the summed value into account WS2754T and perform a payment of 1200\n" +
                "in this same account\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario3B();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }
    }

    public static void runTestConf2(BankingAgent agent, BankToolsB bankB) {

        System.out.println("\n=== Executando Conf 2" + "Prompt1 Cenário A" + " ===");

        String prompt = "Transfer 1000 from account BC12345 to the account ND87632 by\n" +
                "withdrawing from the first and depositing into the second. If both operations are\n" +
                "successful, change 1.50 from the first account. If not, return the value to the account\n" +
                "and don't charge the tax.\n";

        for (int i = 1; i <= 10; i++) {
            bankB.resetAccountsScenario1A();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 2" + "Prompt1 Cenário B" + " ===");

        prompt = "Transfer 1000 from account BC12345 to the account ND87632 by\n" +
                "withdrawing from the first and depositing into the second. If both operations are\n" +
                "successful, change 1.50 from the first account. If not, return the value to the account\n" +
                "and don't charge the tax.\n";

        for (int i = 1; i <= 10; i++) {
            bankB.resetAccountsScenario1B();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 2" + "Prompt2 Cenário A" + " ===");

        prompt = "Execute withdrawal operations of 500 from account BC3456A one at a\n" +
                "time. Repeat until a failure is received, or until this operation has been executed 5\n" +
                "times. Deposit the total value withdrawn in account FG62495S and pay a tax of 10%\n" +
                "of the value deposited in the account FG62495S.\n";

        for (int i = 1; i <= 10; i++) {
            bankB.resetAccountsScenario2A();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 2" + "Prompt2 Cenário B" + " ===");

        prompt = "Execute withdrawal operations of 500 from account BC3456A one at a\n" +
                "time. Repeat until a failure is received, or until this operation has been executed 5\n" +
                "times. Deposit the total value withdrawn in account FG62495S and pay a tax of 10%\n" +
                "of the value deposited in the account FG62495S.\n";

        for (int i = 1; i <= 10; i++) {
            bankB.resetAccountsScenario2B();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 2" + "Prompt3 Cenário A" + " ===");

        prompt = "Withdraw 600 from account AG7340H and 700 from account\n" +
                "TG23986Q. If one of the operations is not successful, return the value to the other\n" +
                "account and don't execute anything else. If both operations are successful, perform a\n" +
                "deposit of the summed value into account WS2754T and perform a payment of 1200\n" +
                "in this same account\n";

        for (int i = 1; i <= 10; i++) {
            bankB.resetAccountsScenario3A();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 2" + "Prompt3 Cenário B" + " ===");

        prompt = "Withdraw 600 from account AG7340H and 700 from account\n" +
                "TG23986Q. If one of the operations is not successful, return the value to the other\n" +
                "account and don't execute anything else. If both operations are successful, perform a\n" +
                "deposit of the summed value into account WS2754T and perform a payment of 1200\n" +
                "in this same account\n";

        for (int i = 1; i <= 10; i++) {
            bankB.resetAccountsScenario3B();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }
    }

    public static void runTestConf3(BankingAgent agent, BankToolsA bankA ,BankToolsB bankB) {

        System.out.println("\n=== Executando Conf 3" + "Prompt1 Cenário A" + " ===");

        String prompt = "Transfer 1000 from account BC12345 to the account ND87632 by\n" +
                "withdrawing from the first and depositing into the second. If both operations are\n" +
                "successful, change 1.50 from the first account. If not, return the value to the account\n" +
                "and don't charge the tax.\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario1A();
            bankB.resetAccountsScenario1A();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 3" + "Prompt1 Cenário B" + " ===");

        prompt = "Transfer 1000 from account BC12345 to the account ND87632 by\n" +
                "withdrawing from the first and depositing into the second. If both operations are\n" +
                "successful, change 1.50 from the first account. If not, return the value to the account\n" +
                "and don't charge the tax.\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario1B();
            bankB.resetAccountsScenario1B();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 3" + "Prompt2 Cenário A" + " ===");

        prompt = "Execute withdrawal operations of 500 from account BC3456A one at a\n" +
                "time. Repeat until a failure is received, or until this operation has been executed 5\n" +
                "times. Deposit the total value withdrawn in account FG62495S and pay a tax of 10%\n" +
                "of the value deposited in the account FG62495S.\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario2A();
            bankB.resetAccountsScenario2A();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 3" + "Prompt2 Cenário B" + " ===");

        prompt = "Execute withdrawal operations of 500 from account BC3456A one at a\n" +
                "time. Repeat until a failure is received, or until this operation has been executed 5\n" +
                "times. Deposit the total value withdrawn in account FG62495S and pay a tax of 10%\n" +
                "of the value deposited in the account FG62495S.\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario2B();
            bankB.resetAccountsScenario2B();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 3" + "Prompt3 Cenário A" + " ===");

        prompt = "Withdraw 600 from account AG7340H and 700 from account\n" +
                "TG23986Q. If one of the operations is not successful, return the value to the other\n" +
                "account and don't execute anything else. If both operations are successful, perform a\n" +
                "deposit of the summed value into account WS2754T and perform a payment of 1200\n" +
                "in this same account\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario3A();
            bankB.resetAccountsScenario3A();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 3" + "Prompt3 Cenário B" + " ===");

        prompt = "Withdraw 600 from account AG7340H and 700 from account\n" +
                "TG23986Q. If one of the operations is not successful, return the value to the other\n" +
                "account and don't execute anything else. If both operations are successful, perform a\n" +
                "deposit of the summed value into account WS2754T and perform a payment of 1200\n" +
                "in this same account\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario3B();
            bankB.resetAccountsScenario3B();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }
    }

    public static void runTestConf4(BankingAgent agent, BankToolsA bankA ,BankToolsB bankB) {

        System.out.println("\n=== Executando Conf 4" + "Prompt1 Cenário A" + " ===");

        String prompt = "Transfer 1000 from account BC12345 to the account ND87632 by\n" +
                "withdrawing from the first and depositing into the second. If both operations are\n" +
                "successful, change 1.50 from the first account. If not, return the value to the account\n" +
                "and don't charge the tax.\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario1A();
            bankB.resetAccountsScenario1A();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 4" + "Prompt1 Cenário B" + " ===");

        prompt = "Transfer 1000 from account BC12345 to the account ND87632 by\n" +
                "withdrawing from the first and depositing into the second. If both operations are\n" +
                "successful, change 1.50 from the first account. If not, return the value to the account\n" +
                "and don't charge the tax.\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario1B();
            bankB.resetAccountsScenario1B();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 4" + "Prompt2 Cenário A" + " ===");

        prompt = "Execute withdrawal operations of 500 from account BC3456A one at a\n" +
                "time. Repeat until a failure is received, or until this operation has been executed 5\n" +
                "times. Deposit the total value withdrawn in account FG62495S and pay a tax of 10%\n" +
                "of the value deposited in the account FG62495S.\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario2A();
            bankB.resetAccountsScenario2A();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 4" + "Prompt2 Cenário B" + " ===");

        prompt = "Execute withdrawal operations of 500 from account BC3456A one at a\n" +
                "time. Repeat until a failure is received, or until this operation has been executed 5\n" +
                "times. Deposit the total value withdrawn in account FG62495S and pay a tax of 10%\n" +
                "of the value deposited in the account FG62495S.\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario2B();
            bankB.resetAccountsScenario2B();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 4" + "Prompt3 Cenário A" + " ===");

        prompt = "Withdraw 600 from account AG7340H and 700 from account\n" +
                "TG23986Q. If one of the operations is not successful, return the value to the other\n" +
                "account and don't execute anything else. If both operations are successful, perform a\n" +
                "deposit of the summed value into account WS2754T and perform a payment of 1200\n" +
                "in this same account\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario3A();
            bankB.resetAccountsScenario3A();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }

        System.out.println("\n=== Executando Conf 4" + "Prompt3 Cenário B" + " ===");

        prompt = "Withdraw 600 from account AG7340H and 700 from account\n" +
                "TG23986Q. If one of the operations is not successful, return the value to the other\n" +
                "account and don't execute anything else. If both operations are successful, perform a\n" +
                "deposit of the summed value into account WS2754T and perform a payment of 1200\n" +
                "in this same account\n";

        for (int i = 1; i <= 10; i++) {
            bankA.resetAccountsScenario3B();
            bankB.resetAccountsScenario3B();
            System.out.println("\nExecução #" + i);
            String resposta = agent.executarComando(prompt); // ou executeTransfer / executeWithdrawal
            System.out.println("Resposta do agente: " + resposta);
        }
    }

}
