package patterns;

import models.Transaction;

import java.util.List;

public interface ReportStrategy {
    String generate(List<Transaction> transactions);
}