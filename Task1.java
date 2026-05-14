import java.util.*;

public class Task1 {

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

        // FIX: Initialize result list to avoid NullPointerException
        List<LoanAccount> result = new ArrayList<>();

        // FIX: Added null check for accounts list
        if (accounts == null) {
            return result;
        }

        for (LoanAccount account : accounts) {

            // FIX: Added null checks for account and dueDate
            if (account != null &&
                account.getDueDate() != null &&
                account.getDueDate().before(new Date())) {

                // FIX: Ignore zero or negative outstanding balance
                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }

        return result;
    }
}
