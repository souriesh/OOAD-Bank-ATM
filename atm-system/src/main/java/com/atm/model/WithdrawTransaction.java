package com.atm.model;

import jakarta.persistence.*;

/**
 * ============================================================
 * DESIGN PATTERN 1 — TEMPLATE METHOD (Concrete Step)
 * ============================================================
 * WithdrawTransaction provides the concrete implementation of
 * the execute() hook defined in the Transaction base class.
 * The template guarantees this class has an ID, timestamp,
 * amount, and status — this class only fills in HOW to execute.
 *
 * ============================================================
 * DESIGN PATTERN 2 — STRATEGY (Concrete Strategy)
 * ============================================================
 * This class is the WITHDRAW strategy. When a customer selects
 * "Withdraw" at the ATM, TransactionService instantiates THIS
 * class — not DepositTransaction or TransferTransaction.
 * Swapping to a different strategy (e.g. DepositTransaction)
 * requires no changes here or in the service.
 *
 * ============================================================
 * SOLID PRINCIPLE 3 — LISKOV SUBSTITUTION (LSP)
 * ============================================================
 * WithdrawTransaction IS-A Transaction. It can be used anywhere
 * a Transaction reference is expected (e.g. in the receipt
 * page, the audit table, the manager approval view) without
 * breaking anything. The subclass does NOT weaken or contradict
 * the contract set by Transaction.
 */
@Entity
@DiscriminatorValue("WITHDRAW")
public class WithdrawTransaction extends Transaction {

    /**
     * STRATEGY execute() — The withdraw-specific algorithm:
     * 1. Verify the account has enough funds.
     * 2. Dispense the cash.
     *
     * (Actual debit is handled by TransactionService before this
     * method is reached, so dispenseCash() here simulates the
     * physical hardware step.)
     */
    @Override
    public boolean execute() {
        if (!verifySufficientFunds()) return false;
        return dispenseCash();
    }

    /** Step 1 of the withdraw strategy — fund check. */
    public boolean verifySufficientFunds() {
        return getAccount() != null && getAccount().verifyFunds(getAmount());
    }

    /** Step 2 of the withdraw strategy — physical cash dispense simulation. */
    public boolean dispenseCash() {
        return true;
    }
}
