package semester1.practice12;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

public class SmartHomeHub implements Iterable<AbstractSensor>{
    private final Set<AbstractSensor> sensors = new LinkedHashSet<>();

    public boolean addSensor(AbstractSensor sensor) {
        return sensors.add(sensor);
    }

    public int removeOfflineSensors() {
        int removed = 0;
        Iterator<AbstractSensor> it = sensors.iterator();
        while (it.hasNext()) {
            AbstractSensor s = it.next();
            if (!s.isActive()) {
                it.remove();
                removed++;
            }
        }
        return removed;
    }

    public void calibrateAllSupported() {
        for (AbstractSensor s : sensors) {
            if (s instanceof Calibratable c) {
                c.calibrate();
            }
        }
    }

    @Override
    public Iterator<AbstractSensor> iterator() {
        return sensors.iterator();
    }
}
