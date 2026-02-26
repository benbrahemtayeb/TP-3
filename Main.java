public class Main {
    public static void main(String[] args) {
        System.out.println("=== FORMATION ===");
        Curriculum medecine = new Curriculum("MED1");
        medecine.addModCoef("Anatomie", 4);
        medecine.addModCoef("Chimie", 3);
        medecine.addModCoef("Biologie", 2);
        System.out.println(medecine);
        System.out.println("Identifiant          : " + medecine.getId());
        System.out.println("Modules (Ensemble)   : " + medecine.getModSet());
        System.out.println("Module-Coef (Map)    : " + medecine.getMod_Coef());
        System.out.println("Coeff Anatomie       : " + medecine.getCoefMod("Anatomie"));
        System.out.println("\n=== ETUDIANTS ===");
        Student karim = new Student("Karim", medecine);
        karim.addNote("Anatomie", 16.0);
        karim.addNote("Anatomie", 5.0);
        karim.addNote("Chimie", 11.0);
        karim.addNote("Chimie", 20.0);
        karim.addNote("Biologie", 18.0);
        Student sonia = new Student("Sonia", medecine);
        sonia.addNote("Anatomie", 9.0);
        sonia.addNote("Chimie", 15.0);
        sonia.addNote("Biologie", 12.0);
        Student med = new Student("Med", medecine);
        med.addNote("Anatomie", 20.0);
        med.addNote("Chimie", 19.0);
        med.addNote("Biologie", 17.0);
        System.out.println(karim);
        System.out.println(sonia);
        System.out.println(med);
        System.out.println("\n=== MOYENNES GENERALES ===");
        System.out.println("Karim : " + karim.average());
        System.out.println("Sonia : " + sonia.average());
        System.out.println("Med   : " + med.average());
        System.out.println("\n=== COMPARAISON ===");
        System.out.println("Karim.compareTo(Sonia) = " + karim.compareTo(sonia));
        System.out.println("Sonia.compareTo(Med)   = " + sonia.compareTo(med));
        System.out.println("\n=== GROUPE D'ETUDIANTS ===");
        StudentGroup promo = new StudentGroup("MED1-2024");
        promo.addStudent(karim);
        promo.addStudent(sonia);
        promo.addStudent(med);
        System.out.println("Identifiant du groupe : " + promo.getId());
        System.out.println("Etudiants inscrits :");
        for (Student st : promo.getSet()) {
            System.out.println("  " + st.getId());
        }
        System.out.println("\n=== CLASSEMENT (moyenne croissante) ===");
        promo.sort();
    }
}