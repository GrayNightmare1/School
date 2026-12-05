//jacob.murray@malad.us
//For Software Development 1 assignment 3.2
//This program creates an Instrument parent class and a Piano and Guitar child class
//The main method creates a Piano and Guitar object and changes their state from new to used
public class Instrument {
    void Sound() {
        System.out.println("This instrument makes sounds");
    }
    String state = "new";
}
class Piano extends Instrument {

}
class Guitar extends Instrument {
    
}
class Run {
//The main method creates a Piano and Guitar object, calls their Sound method, and changes their state from new to used
    public static void main(String[] args) {
        Piano p = new Piano();
        Guitar g = new Guitar();
        p.Sound();
        g.Sound();
        changePianoState(p);
        System.out.println("The piano is " + p.state);
        changeGuitarState(g);
        System.out.println("The guitar is " + g.state);
    }
    //This method changes the state of the Piano object to "used"
    public static void changePianoState(Piano p) {
        p.state = "used";
    }
    //This method changes the state of the Guitar object to "used"
    public static void changeGuitarState(Guitar g) {
        g.state = "used";
    }
}
