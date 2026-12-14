package semester1.practice09;

public class EmergencySiren {
    private boolean sounding = false;

    public void activate() { this.sounding = true; }
    public boolean isSounding() { return sounding; }
}
