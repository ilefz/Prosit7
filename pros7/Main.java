public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo(3);

        Animal a1 = new Animal("Simba", "Lion", 5);
        Animal a2 = new Animal("Manny", "Mammouth", -2);
        Animal a3 = new Animal("Diego", "Tigre", 4);
        Animal a4 = new Animal("Sid", "Paresseux", 3);

        Animal[] liste = {a1, a2, a3, a4};

        for (int i = 0; i < liste.length; i++) {
            try {
                zoo.addAnimal(liste[i]);
            } catch (InvalidAgeException e) {
                System.out.println("Erreur : " + e.getMessage());
            } catch (ZooFullException e) {
                System.out.println("Erreur : " + e.getMessage());
            }
            System.out.println("Nombre d’animaux dans le zoo : " + zoo.getNbAnimals());
            System.out.println("----------------------------");
        }
    }
}
