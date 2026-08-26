public class MovieSwitch {

    Lights l;
    AC ac;
    Projector p;
    HomeTheatre ht;
    PoppcornPopper pp;

    public MovieSwitch() {
        this.l = new Lights();
        this.ac = new AC();
        this.p = new Projector();
        this.ht = new HomeTheatre();
        this.pp = new PoppcornPopper();
    }

    public void startWatchingMovie() {
        System.out.println();
        l.on();
        l.dim();
        ac.on();
        ac.setTemp(20);
        p.on();
        ht.on();
        ht.setVolume(75);
        pp.on();
        pp.startPopping();
    }

    public void stopWatchingMovie() {
        System.out.println();
        p.off();
        ht.off();
        pp.off();
        ac.off();
        l.off();
    }
    
}