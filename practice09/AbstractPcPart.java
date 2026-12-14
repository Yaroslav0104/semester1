package semester1.practice09;

abstract class AbstractPcPart {
    private final String model;
    private final double priceUah;

    public AbstractPcPart(String model, double priceUah) {
        this.model = model;
        this.priceUah = priceUah;
    }

    public abstract int getPowerConsumptionWatts();

    @Override
    public String toString() {
        return model + " (" + getPowerConsumptionWatts() + "W, " + priceUah + " грн)";
    }
}
class ProcessorPart extends AbstractPcPart {
    private final int cores;
    private final int watts;

    public ProcessorPart(String model, double priceUah, int cores, int watts) {
        super(model, priceUah);
        this.cores = cores;
        this.watts = watts;
    }

    @Override
    public int getPowerConsumptionWatts() { return watts; }
}

class VideoCardPart extends AbstractPcPart {
    private final int vramGb;
    private final int watts;

    public VideoCardPart(String model, double priceUah, int vramGb, int watts) {
        super(model, priceUah);
        this.vramGb = vramGb;
        this.watts = watts;
    }

    @Override
    public int getPowerConsumptionWatts() { return watts; }
}
