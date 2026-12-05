public class Director extends  Person {
    int numberOfShows;

    public Director(String name, String surname, genders gender, int numberOfShows) {
        super(name, surname, gender);
        this.numberOfShows = numberOfShows;
    }

    @Override
    public String toString() {
        return "Director{" +
                "name=" + getName() + '\'' +
                "surname=" + getSurname() + '\'' +
                "numberOfShows=" + numberOfShows +
                "numberOfShows=" + numberOfShows +
                ", gender=" + gender +
                '}';
    }
}
