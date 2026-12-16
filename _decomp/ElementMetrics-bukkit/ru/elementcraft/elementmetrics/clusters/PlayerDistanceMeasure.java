// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.clusters;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.DimensionMismatchException;
import org.bukkit.util.NumberConversions;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.ml.distance.DistanceMeasure;

public class PlayerDistanceMeasure implements DistanceMeasure
{
    public static PlayerDistanceMeasure INSTANCE;
    
    public double compute(final double[] first, final double[] second) throws DimensionMismatchException {
        if (first.length != 6 || second.length != 6) {
            return Double.MAX_VALUE;
        }
        if (first[0] != second[0]) {
            return Double.MAX_VALUE;
        }
        final double x = first[3];
        final double y = first[4];
        final double z = first[5];
        final double x2 = second[3];
        final double y2 = second[4];
        final double z2 = second[5];
        if ((first[1] != -1.0 || second[1] != -1.0) && first[1] == second[1]) {
            return NumberConversions.square(x - x2) + NumberConversions.square(y - y2) + NumberConversions.square(z - z2);
        }
        if ((first[2] != -1.0 || second[2] != -1.0) && first[2] == second[2]) {
            return NumberConversions.square(x - x2) + NumberConversions.square(y - y2) + NumberConversions.square(z - z2);
        }
        return Double.MAX_VALUE;
    }
    
    static {
        PlayerDistanceMeasure.INSTANCE = new PlayerDistanceMeasure();
    }
}
