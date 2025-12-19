package java_training;
import java.util.*;


/* ================= ABSTRACTION ================= */
interface SkillOperations {
    void addSkill(String skillName, int level);
    void updateSkillLevel(String skillName, int newLevel);
    boolean hasSkill(String skillName);
}

/* ================= INHERITANCE ================= */
class Person {
    protected int id;
    protected String name;

    Person(int id, String name) {
        this.id = id;
        this.name = name;
    }
}

/* ================= ENCAPSULATION ================= */
class Skill {
    private String skillName;
    private int level;

    Skill(String skillName, int level) {
        this.skillName = skillName;
        this.level = level;
    }

    public String getSkillName() {
        return skillName;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String toString() {
        return skillName + " (Level " + level + ")";
    }
}

/* ================= STUDENT CLASS ================= */
class skillStudent extends Person implements SkillOperations {

    private List<Skill> skills;

    skillStudent(int id, String name) {
        super(id, name);
        skills = new ArrayList<>();
    }

    public void addSkill(String skillName, int level) {
        skills.add(new Skill(skillName, level));
    }

    public void updateSkillLevel(String skillName, int newLevel) {
        for (Skill s : skills) {
            if (s.getSkillName().equalsIgnoreCase(skillName)) {
                s.setLevel(newLevel);
                return;
            }
        }
    }

    public boolean hasSkill(String skillName) {
        for (Skill s : skills) {
            if (s.getSkillName().equalsIgnoreCase(skillName)) {
                return true;
            }
        }
        return false;
    }

    public void displayStudent() {
        System.out.println(id + " " + name + " " + skills);
    }
}

/* ================= MAIN CLASS ================= */
public class StudentSkillTrackingSystem {

    public static void main(String[] args) {

        skillStudent s1 = new skillStudent(1, "Alice");
        skillStudent s2 = new skillStudent(2, "Bob");

        s1.addSkill("Java", 8);
        s1.addSkill("Python", 7);

        s2.addSkill("Java", 6);
        s2.addSkill("C++", 9);

        s2.updateSkillLevel("Java", 9);

        System.out.println("Students with Java skill:");
        if (s1.hasSkill("Java")) s1.displayStudent();
        if (s2.hasSkill("Java")) s2.displayStudent();
    }
}
