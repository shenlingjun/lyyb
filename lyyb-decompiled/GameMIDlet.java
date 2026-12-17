import javax.microedition.midlet.MIDlet;

public class GameMIDlet
extends MIDlet {
    public static h a;
    public static GameMIDlet b;

    protected void startApp() {
        if (a == null) {
            b = this;
            a = new h(this);
        }
    }

    protected void pauseApp() {
    }

    protected void destroyApp(boolean bl) {
        this.notifyDestroyed();
    }
}
