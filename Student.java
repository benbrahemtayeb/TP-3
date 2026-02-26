import java.util.*;

public class Student implements Comparable<Student> {
    private String id;
    private Curriculum myCurriculum;
    private HashMap<String, ArrayList<Double>> resultats;

    public Student(String i, Curriculum myCurriculum) {
        id = i;
        this.myCurriculum=myCurriculum;
        this.resultats=new HashMap<>();
    }
    public String toString() {

        return "Student [id=" + id + ", myCurriculum=" + myCurriculum

                + ", resultats=" + resultats + "]";

    }
    public String getId() {
        return id;
    }
    public Curriculum getMyCurriculum() {
        return myCurriculum;
    }
    public boolean addNote(String s, Double d) {
        if (!myCurriculum.getModSet().contains(s))
            return false;
        if (!resultats.containsKey(s)) {
            resultats.put(s, new ArrayList<>());
        }
        resultats.get(s).add(d);
        return true;
    }
    public double average(String s){
        double m=0;
        for(double note: resultats.get(s)){
            m+=note;      
        }
        return m/resultats.get(s).size();
    }
    public Double average(){
        double somme=0;
        int sommeCoef=0;
        for(String module: myCurriculum.getModSet()){
            int coef=myCurriculum.getCoefMod(module);
            somme+=average(module)*coef;
            sommeCoef+=coef;
        }
        return somme/sommeCoef;
    }

    // comparer selon la moyenne générale
    public int compareTo(Student st) {
        return this.average().compareTo(st.average());
    }
}