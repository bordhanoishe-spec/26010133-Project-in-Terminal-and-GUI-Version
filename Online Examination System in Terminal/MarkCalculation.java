
public class MarkCalculation extends BaseFeature {

    @Override 
    public void run() {
    int correct = 8;
    int marks = 5;

    int total = correct * marks;

    message("Automatic Mark Calculation");
    message("Total Marks: " + total);
    }

}
