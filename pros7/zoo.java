public class Zoo {
    Animal[] animals;
    int nbAnimals;
    int capacite;

    public Zoo(int capacite) {
        this.capacite = capacite;
        animals = new Animal[capacite];
        nbAnimals = 0;
    }

    public void addAnimal(Animal a) throws ZooFullException, InvalidAgeException {
        if (a.getAge() < 0)
            throw new InvalidAgeException();
        if (nbAnimals >= capacite)
            throw new ZooFullException();
        animals[nbAnimals] = a;
        nbAnimals++;
        System.out.println(a + " ajouté avec succès.");
    }

    public int getNbAnimals() {
        return nbAnimals;
    }
}
