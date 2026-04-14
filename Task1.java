import java.util.*;

public class Task1 {
    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
        // FIX: Initialize result list to avoid NullPointerException
        List<LoanAccount> result = new ArrayList<>();

        // FIX: Null check for accounts list
        if (accounts == null) return result;

        for (LoanAccount account : accounts) {
            // FIX: Handle null account and null dueDate
            if (account != null && account.getDueDate() != null) {
                if (account.getDueDate().before(new Date())) {
                    // FIX: Only include accounts with positive outstanding balance
                    if (account.getOutstandingBalance() > 0) {
                        result.add(account);
                    }
                }
            }
        }
        return result;
    }
}