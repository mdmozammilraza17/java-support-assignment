//Task1
//Fix: LoanAccountService.getOverdueLoans()


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Task1{

    public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {

        List<LoanAccount> result = new ArrayList<>();

        if (accounts == null) {
            return result;
        }

        for (LoanAccount account : accounts) {

            // FIX: Added null check for account and dueDate because dueDate may be null for restructured accounts
            if (account != null
                    && account.getDueDate() != null
                    && account.getDueDate().before(new Date())) {

                // FIX: Only include accounts with outstanding balance greater than zero
                if (account.getOutstandingBalance() > 0) {
                    result.add(account);
                }
            }
        }

        return result;
    }
}