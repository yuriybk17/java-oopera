import java.util.ArrayList;
public class Show {
    private final String title;
    private int duration;
    private ArrayList<Actor> listOfActors;
    private Director director;

    public Show(String title, int duration, ArrayList<Actor> listOfActors, Director director) {
        this.title = title;
        this.duration = duration;
        this.listOfActors = listOfActors;
        this.director = director;
    }

    public void printAllActors () {
        for (Actor actor : listOfActors) {
            System.out.println(actor);
        }
        System.out.println("");
    }
    public void addNewActor (Actor newActor) {
        if (listOfActors.contains(newActor)) {
            System.out.println("Данный актер уже является частью спектакля!");
        } else {
            listOfActors.add(newActor);
        }
    }
    public void replaceActor (Actor newActor, String replacedActorSurname) {
        boolean isRemoved = listOfActors.removeIf(actor -> actor.getSurname().equals(replacedActorSurname)); // возвращает true если условие выполнено и элемент удалён. Нашёл инфу на сайте https://www.w3schools.com/java/ref_arraylist_removeif.asp
        if (isRemoved) {
            listOfActors.add(newActor);
        } else {
            System.out.println("Актер с такой фамилией не является частью спектакля!");
        }
    }
    public void printDirectorInfo () {
        System.out.println(director);
    }
}