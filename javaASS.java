import java.util.List;
import java.util.ArrayList;
import java.util.Scanner;

class Student {
    private int theoryMarks;
    private int labMarks;

    public Student(int theoryMarks, int labMarks) {
        this.theoryMarks = theoryMarks;
        this.labMarks = labMarks;
    }

    public int getTheoryMarks() {
        return theoryMarks;
    }

    public int getLabMarks() {
        return labMarks;
    }
}

enum Grade {
    A, B, C, D, F
}

interface ModerationRule {
    int apply(int theory, int lab);
}

class AttendanceModeration implements ModerationRule {
    public int apply(int theory, int lab) {
        return theory + lab + 5;
    }
}

class DifficultyModeration implements ModerationRule {
    public int apply(int theory, int lab) {
        return theory + lab + 10;
    }
}

class ManualModeration implements ModerationRule {
    public int apply(int theory, int lab) {
        return theory + lab + 3;
    }
}

class CombinedModeration implements ModerationRule {
    private List<ModerationRule> rules;

    public CombinedModeration(List<ModerationRule> rules) {
        this.rules = rules;
    }

    public int apply(int theory, int lab) {
        int total = theory + lab;
        for (ModerationRule rule : rules) {
            total = rule.apply(total, 0);
        }
        return total;
    }
}

abstract class EvaluationEngine {
    protected ModerationRule moderationRule;

    public EvaluationEngine(ModerationRule moderationRule) {
        this.moderationRule = moderationRule;
    }

    public final Grade evaluate(Student student) {
        int theory = collectTheoryMarks(student);
        int lab = collectLabMarks(student);
        int moderatedScore = moderationRule.apply(theory, lab);
        int finalScore = calculateFinalScore(moderatedScore);
        return generateGrade(finalScore);
    }

    protected abstract int collectTheoryMarks(Student student);
    protected abstract int collectLabMarks(Student student);
    protected abstract int calculateFinalScore(int score);
    protected abstract Grade generateGrade(int score);
}

class BTechEvaluation extends EvaluationEngine {

    public BTechEvaluation(ModerationRule rule) {
        super(rule);
    }

    protected int collectTheoryMarks(Student student) {
        return student.getTheoryMarks();
    }

    protected int collectLabMarks(Student student) {
        return student.getLabMarks();
    }

    protected int calculateFinalScore(int score) {
        return (int)(score * 0.7);
    }

    protected Grade generateGrade(int score) {
        if (score >= 85) return Grade.A;
        if (score >= 70) return Grade.B;
        if (score >= 55) return Grade.C;
        return Grade.F;
    }
}

public class javaASS {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter theory marks: ");
        int theory = sc.nextInt();

        System.out.print("Enter lab marks: ");
        int lab = sc.nextInt();

        Student student = new Student(theory, lab);

        List<ModerationRule> rules = new ArrayList<>();
        rules.add(new AttendanceModeration());
        rules.add(new DifficultyModeration());
        rules.add(new ManualModeration());

        ModerationRule moderation = new CombinedModeration(rules);

        EvaluationEngine engine = new BTechEvaluation(moderation);
        Grade grade = engine.evaluate(student);

        System.out.println("Final Grade: " + grade);

        sc.close();
    }
}
