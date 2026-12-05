import java.util.ArrayList;

public class Theatre {

    public static void main(String[] args) {
        Actor actor1 = new Actor("Василий", "Г.", genders.MALE, 138);
        Actor actor2 = new Actor("Варвара", "К.", genders.FEMALE, 205);
        Actor actor3 = new Actor("Висконтий", "С.", genders.MALE, 142);
        Director director1 = new Director("Абдул", "Р.", genders.MALE, 2);
        Director director2 = new Director("Тимур", "Л.", genders.MALE, 22);
        MusicAuthor musicAuthor = new MusicAuthor("Алексей", "Глухов", genders.MALE);
        Choreographer choreographer = new Choreographer("Владислав", "С.", genders.MALE);

        Show show = new Show("Город люберцы", 60, new ArrayList<>(), director1);
        show.addNewActor(actor1);
        show.addNewActor(actor3);
        Opera opera = new Opera("Я с тобою", 60, new ArrayList<>(), director2, musicAuthor, "текст", 12);
        opera.addNewActor(actor3);
        Ballet ballet = new Ballet("Ноутбук", 12, new ArrayList<>(), director1, musicAuthor, "текст 2", choreographer);
        ballet.addNewActor(actor2);

        show.printAllActors();
        opera.printAllActors();
        ballet.printAllActors();
        show.replaceActor(actor2, "С."); //замена актера
        show.printAllActors(); //вывод после изменения
        opera.replaceActor(actor1, "Скриликс"); //попытка удаления несуществующего актера

        opera.printLibrettoText(); //вывод либретто для оперы

        ballet.printLibrettoText(); //вывод либретто для балета

        show.printDirectorInfo(); // вывод информации о режиссере
    }
}
