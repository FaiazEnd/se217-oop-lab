// Name: Faiaz Ul Islam | ID: 252-35-597 | Section: H2
// SE 217 Object Oriented Programming Lab — Fix the Lab Mark Sheet

public class MarkSheet {
    private static final String DIVIDER = "------------------------------";

    public static void main(String[] args) {
        LabRecord[] records = {
            new LabRecord("Shanto", 9, 22, 23, 32),
            new LabRecord("Pial", 8, 18, 19, 27),
            new LabRecord("Abesh", 10, 20, 21, 25),
            new LabRecord("Sabbir", 4, 10, 11, 12),
            new LabRecord("Tamal", 7, 15, 17, 24)
        };

        System.out.println(DIVIDER);
        System.out.println("SE 217 Lab Mark Sheet");
        System.out.println(DIVIDER);

        for (LabRecord record : records) {
            printRecord(record);
        }

        printSummary(records);
    }

    private static void printRecord(LabRecord record) {
        System.out.println(
            record.getName() + ": " + record.getTotal() + " (" + record.getGrade() + ")"
        );
    }

    private static void printSummary(LabRecord[] records) {
        int totalSum = 0;
        int passedCount = 0;
        LabRecord topScorer = records[0];

        for (LabRecord record : records) {
            int total = record.getTotal();
            totalSum += total;
            if (record.hasPassed()) {
                passedCount++;
            }
            if (total > topScorer.getTotal()) {
                topScorer = record;
            }
        }

        System.out.println(DIVIDER);
        System.out.println("Class average: " + (double) totalSum / records.length);
        System.out.println("Passed: " + passedCount + " of " + records.length);
        System.out.println("Top scorer: " + topScorer.getName() + " (" + topScorer.getTotal() + ")");
        System.out.println(DIVIDER);
    }
}
