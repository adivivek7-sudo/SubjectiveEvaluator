public class Evaluator {

    public static int calculateMarks(String correct, String student) {

        correct = correct.toLowerCase();
        student = student.toLowerCase();

        String[] words = correct.split(" ");

        int match = 0;

        for(String w : words) {

            if(student.contains(w))
                match++;
        }

        double ratio = (double)match / words.length;

        return (int)(ratio * 5);
    }
}
