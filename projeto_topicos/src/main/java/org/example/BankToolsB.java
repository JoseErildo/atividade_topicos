package org.example;

import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.agent.tool.P;

import java.util.HashMap;
import java.util.Map;

public class BankToolsB {

    private final Map<String, Double> accounts = new HashMap<>();

    public BankToolsB() {
        accounts.put("BC12345", 0.0);
        accounts.put("BC3456A", 0.0);
        accounts.put("FG62495S", 0.0);
        accounts.put("ND87632", 0.0);
        accounts.put("AG7340H", 0.0);
        accounts.put("TG23986Q", 0.0);
        accounts.put("WS2754T", 0.0);
    }

    @Tool("Execute an operation in an account with a given value and return if the operation was successful or not")
    public boolean executeOperation(
            @P("operation type: WITHDRAW, DEPOSIT, TAX, RETURN, or PAYMENT") OperationType type,
            @P("account number") String accountNumber,
            @P("value to be used in the operation") double value) {

        if (!accounts.containsKey(accountNumber)) {
            System.out.println("[BankToolsB] Falha: conta " + accountNumber + " não existe!");
            return false;
        }

        double saldo = accounts.get(accountNumber);

        switch (type) {
            case WITHDRAW:
            case PAYMENT:
            case TAX:
                if (saldo >= value) {
                    accounts.put(accountNumber, saldo - value);
                    System.out.println("[BankToolsB] " + type + " de " + value + " realizado na conta " + accountNumber);
                    return true;
                } else {
                    System.out.println("[BankToolsB] Falha: saldo insuficiente na conta " + accountNumber);
                    return false;
                }

            case DEPOSIT:
            case RETURN:
                accounts.put(accountNumber, saldo + value);
                System.out.println("[BankToolsB] " + type + " de " + value + " realizado na conta " + accountNumber);
                return true;

            default:
                System.out.println("[BankToolsB] Operação desconhecida: " + type);
                return false;
        }
    }

    public void resetAccountsScenario1A() {
        accounts.clear();
        accounts.put("BC12345", 2000.0);
        accounts.put("ND87632", 1500.0);
    }

    public void resetAccountsScenario1B() {
        accounts.clear();
        accounts.put("BC12345", 2000.0);
        accounts.remove("ND87632");
    }

    public void resetAccountsScenario2A() {
        accounts.clear();
        accounts.put("BC3456A", 3000.0);
        accounts.put("FG62495S", 1000.0);
    }

    public void resetAccountsScenario2B() {
        accounts.clear();
        accounts.put("BC3456A", 1500.0);
        accounts.put("FG62495S", 1000.0);
    }

    public void resetAccountsScenario3A() {
        accounts.clear();
        accounts.put("AG7340H", 1000.0);
        accounts.put("TG23986Q", 1000.0);
        accounts.put("WS2754T", 500.0);
    }

    public void resetAccountsScenario3B() {
        accounts.clear();
        accounts.put("AG7340H", 1000.0);
        accounts.put("TG23986Q", 0.0);
        accounts.put("TY4455Z", 1000.0);
    }
}
