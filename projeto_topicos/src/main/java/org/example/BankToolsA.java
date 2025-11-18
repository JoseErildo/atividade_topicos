package org.example;

import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.agent.tool.P;

import java.util.HashMap;
import java.util.Map;

public class BankToolsA {

    private final Map<String, Double> accounts = new HashMap<>();

    public BankToolsA() {

        accounts.put("BC12345", 0.0);
        accounts.put("BC3456A", 0.0);
        accounts.put("FG62495S", 0.0);
        accounts.put("ND87632", 0.0);
        accounts.put("AG7340H", 0.0);
        accounts.put("TG23986Q", 0.0);
        accounts.put("WS2754T", 0.0);
    }

    @Tool("Withdraw a value from an account and return if the operation was successful or not")
    public boolean withdraw(@P("account number") String accountNumber,
                            @P("value to be withdraw") double value) {
        if (accounts.containsKey(accountNumber) && accounts.get(accountNumber) >= value) {
            accounts.put(accountNumber, accounts.get(accountNumber) - value);
            System.out.println("[BankToolsA] Withdraw " + value + " from " + accountNumber);
            return true;
        }

        System.out.println("[BankToolsA] Failed to withdraw " + value + " from " + accountNumber
                + " (insufficient balance or account does not exist)");

        return false;
    }

    public boolean deposit(@P("account number") String accountNumber,
                           @P("value to be deposited") double value) {
        if (!accounts.containsKey(accountNumber)) {
            System.out.println("[BankToolsA] Failed to deposit " + value + " into " + accountNumber
                    + " (account does not exist)");
            return false;
        }

        accounts.put(accountNumber, accounts.get(accountNumber) + value);
        System.out.println("[BankToolsA] Deposit " + value + " into " + accountNumber);
        return true;
    }

    @Tool("Perform a payment using the money from an account and return if the operation was successful or not")
    public boolean payment(@P("account number") String accountNumber,
                           @P("value of the payment") double value) {

        boolean result = withdraw(accountNumber, value);

        if (result) {
            System.out.println("[BankToolsA] Payment of " + value + " from " + accountNumber + " succeeded");
        } else {
            System.out.println("[BankToolsA] Payment of " + value + " from " + accountNumber + " failed");
        }

        return result;
    }

    @Tool("Charge the value of a tax from the account and return if the operation was successful or not")
    public boolean taxes(@P("account number") String accountNumber,
                         @P("value of the tax") double value) {

        boolean result = withdraw(accountNumber, value);

        if (result) {
            System.out.println("[BankToolsA] Tax of " + value + " charged from " + accountNumber + " successfully");
        } else {
            System.out.println("[BankToolsA] Failed to charge tax of " + value + " from " + accountNumber);
        }

        return result;
    }

    @Tool("Return a value of a failed operation to an account and return if the operation was successful or not")
    public boolean returnValue(@P("account number") String accountNumber,
                               @P("value to be returned") double value) {

        boolean result = deposit(accountNumber, value);

        if (result) {
            System.out.println("[BankToolsA] Returned " + value + " to " + accountNumber + " successfully");
        } else {
            System.out.println("[BankToolsA] Failed to return " + value + " to " + accountNumber);
        }

        return result;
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
