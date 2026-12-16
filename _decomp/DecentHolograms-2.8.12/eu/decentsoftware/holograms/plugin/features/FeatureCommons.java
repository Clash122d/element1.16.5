// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.features;

import lombok.Generated;
import java.text.DecimalFormat;

public final class FeatureCommons
{
    private static final DecimalFormat FORMAT;
    
    public static String formatNumber(final double number) {
        return FeatureCommons.FORMAT.format(number);
    }
    
    @Generated
    private FeatureCommons() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    static {
        FORMAT = new DecimalFormat("#.#");
    }
}
