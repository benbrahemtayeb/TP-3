import java.util.*;
public class StudentGroup {
    HashSet<Student> set;
    String id;
    public StudentGroup(String id) {
        this.id = id;
        set = new HashSet<Student>() ;
    }
    public HashSet<Student> getSet() {
        return set;
    }
    public String getId() {
        return id;
    }
    public void addStudent (Student st){
        set.add(st);
    }
    public void sort() {
        TreeSet<Student> setTrie=new TreeSet<>(set);
        for(Student s: setTrie){
            System.out.println(s.getId()+" : "+s.average());
        }
    }
}