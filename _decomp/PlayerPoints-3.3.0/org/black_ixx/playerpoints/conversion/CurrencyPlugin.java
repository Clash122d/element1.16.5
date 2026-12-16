// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.conversion;

import org.black_ixx.playerpoints.conversion.converter.GamePointsConverter;
import org.black_ixx.playerpoints.conversion.converter.TokenManagerConverter;
import org.black_ixx.playerpoints.PlayerPoints;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;

public enum CurrencyPlugin
{
    TOKENMANAGER((Class<? extends CurrencyConverter>)TokenManagerConverter.class), 
    GAMEPOINTS((Class<? extends CurrencyConverter>)GamePointsConverter.class);
    
    private final Class<? extends CurrencyConverter> converterClass;
    
    private CurrencyPlugin(final Class<? extends CurrencyConverter> converterClass) {
        this.converterClass = converterClass;
    }
    
    public CurrencyConverter getConverter() {
        try {
            return (CurrencyConverter)this.converterClass.getConstructor(RosePlugin.class).newInstance(PlayerPoints.getInstance());
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static CurrencyPlugin get(final String name) {
        for (final CurrencyPlugin currencyPlugin : values()) {
            if (currencyPlugin.name().equalsIgnoreCase(name)) {
                return currencyPlugin;
            }
        }
        return null;
    }
}
