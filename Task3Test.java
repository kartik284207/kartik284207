import org.junit.*;
import java.util.*;

public class Task3Test {
    @Test
    public void testProcessedCount() throws InterruptedException {
        Task3.BankStatementBatchProcessor processor = new Task3.BankStatementBatchProcessor();
        List<StatementRecord> records = new ArrayList<>();
        for (int i = 0; i < 1000; i++) records.add(new StatementRecord());

        processor.process(records);
        Assert.assertEquals(records.size(), processor.getProcessedCount());
    }
}