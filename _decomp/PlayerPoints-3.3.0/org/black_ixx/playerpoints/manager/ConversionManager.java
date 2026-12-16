// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.manager;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Set;
import java.util.HashMap;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.conversion.CurrencyConverter;
import org.black_ixx.playerpoints.conversion.CurrencyPlugin;
import java.util.Map;
import org.black_ixx.playerpoints.libs.rosegarden.manager.Manager;

public class ConversionManager extends Manager
{
    private final Map<CurrencyPlugin, CurrencyConverter> converters;
    
    public ConversionManager(final RosePlugin rosePlugin) {
        super(rosePlugin);
        this.converters = new HashMap<CurrencyPlugin, CurrencyConverter>();
    }
    
    @Override
    public void reload() {
        for (final CurrencyPlugin currencyPlugin : CurrencyPlugin.values()) {
            this.converters.put(currencyPlugin, currencyPlugin.getConverter());
        }
    }
    
    @Override
    public void disable() {
        this.converters.clear();
    }
    
    public boolean convert(final CurrencyPlugin currencyPlugin) {
        final CurrencyConverter converter = this.converters.get(currencyPlugin);
        if (!converter.canConvert()) {
            return false;
        }
        try {
            converter.convert();
            return true;
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public Set<CurrencyPlugin> getEnabledConverters() {
        return this.converters.entrySet().stream().filter(x -> x.getValue().canConvert()).map((Function<? super Object, ?>)Map.Entry::getKey).collect((Collector<? super Object, ?, Set<CurrencyPlugin>>)Collectors.toSet());
    }
}
