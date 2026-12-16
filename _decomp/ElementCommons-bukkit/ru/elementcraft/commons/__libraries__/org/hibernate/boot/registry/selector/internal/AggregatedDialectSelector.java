// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.internal;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.selector.spi.DialectSelector;

public class AggregatedDialectSelector implements DialectSelector
{
    private final List<DialectSelector> dialectSelectors;
    
    public AggregatedDialectSelector(final Iterable<DialectSelector> dialectSelectorProvider) {
        final List<DialectSelector> dialectSelectors = new ArrayList<DialectSelector>();
        for (final DialectSelector dialectSelector : dialectSelectorProvider) {
            dialectSelectors.add(dialectSelector);
        }
        dialectSelectors.add(new DefaultDialectSelector());
        this.dialectSelectors = dialectSelectors;
    }
    
    @Override
    public Class<? extends Dialect> resolve(final String name) {
        Objects.requireNonNull(name);
        if (name.isEmpty()) {
            return null;
        }
        for (final DialectSelector dialectSelector : this.dialectSelectors) {
            final Class<? extends Dialect> dialectClass = dialectSelector.resolve(name);
            if (dialectClass != null) {
                return dialectClass;
            }
        }
        return null;
    }
}
