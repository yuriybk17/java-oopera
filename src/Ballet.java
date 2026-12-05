import java.util.ArrayList;

public class Ballet extends MusicalShow {
    private Choreographer choreographer;

    public Ballet(String title, int duration, ArrayList<Actor> listOfActors, Director director, MusicAuthor musicAuthor, String librettoText, Choreographer choreographer) {
        super(title, duration, listOfActors, director, musicAuthor, librettoText);
        this.choreographer = choreographer;
    }
}
