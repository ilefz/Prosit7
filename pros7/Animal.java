package metier;

public class Animal {
    protected String nom;
    protected String famille;
    protected int age;
    Aquatic[] aquatics = new Aquatic[10]; 
    int nb=0;
    private String espece;

    public Animal() {}


    public Animal(String nom, String espece, int age) {
        this.nom = nom;
        this.espece = espece;
        this.age = age;
    }


    public void setAge(int age) {
        this.age = age < 0 ? 0 : age;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "nom='" + nom +
                " famille='" + famille +
                ", age=" + age ;
    }




    public void addAquaticAnima(Aquatic aquatic){
        if (nb<10){
            aquatics[nb]=aquatic;
            nb++;
        }

    }


    public int getAge() {
        return age;
    }

}



