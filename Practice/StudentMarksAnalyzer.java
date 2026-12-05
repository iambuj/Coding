package Practice;

class StudentAnalyzer{
    public void MarksAnalysis(int marks[]) {
        int highest = marks[0];
        for(int i = 1; i < marks.length; i++) {
            if(highest < marks[i]){
                highest = marks[i];
            }
        }
        int lowest = marks[0];
        for(int i = 1; i < marks.length; i++) {
            if(lowest > marks[i]){
                lowest = marks[i];
            }
        }
        System.out.println(highest);
        System.out.println(lowest);
    }
}
public class StudentMarksAnalyzer {
    public static void main(String[] args) {
        StudentAnalyzer s = new StudentAnalyzer();
        int marks[] = {40,88,90,28,2};
        s.MarksAnalysis(marks);
    }
}
