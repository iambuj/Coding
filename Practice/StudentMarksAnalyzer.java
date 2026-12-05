package Practice;

class StudentAnalyzer{
    public void MarksAnalysis(double marks[]) {
        double highest = marks[0];
        double lowest = marks[0];
        double sum = 0;
        int passed = 0;
        int failed = 0;
        for(int i = 1; i < marks.length; i++) {
            if(highest < marks[i]){
                highest = marks[i];
            }
            if(lowest > marks[i]){
                lowest = marks[i];
            }
        }
        for(int i = 0; i < marks.length; i++) {
            if(marks[i] < 40) {
                failed++;
            }
            else{
                passed++;
            }
            sum += marks[i];
        }
        double average = sum/marks.length;
        System.out.println("Total Students: " + marks.length);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
        System.out.println("Average Marks: " + average);
        System.out.println("Passed Students: " + passed);
        System.out.println("Failed Students: " + failed);
    }
}
public class StudentMarksAnalyzer {
    public static void main(String[] args) {
        StudentAnalyzer s = new StudentAnalyzer();
        double marks[] = {40,88,90,28,2};
        s.MarksAnalysis(marks);
    }
}
