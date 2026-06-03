interface Playable {
    void play();
}

class Guitar implements Playable {
    public void play() {
        System.out.println("Playing Guitar");
    }
}

class Piano implements Playable {
    public void play() {
        System.out.println("Playing Piano");
    }
}

class Drums implements Playable {
    public void play() {
        System.out.println("Playing Drums");
    }
}

public class PlayableDemo {
    public static void main(String[] args) {
        Playable[] instruments = {
            new Guitar(),
            new Piano(),
            new Drums()
        };

        for (Playable p : instruments) {
            p.play();
        }
    }
}