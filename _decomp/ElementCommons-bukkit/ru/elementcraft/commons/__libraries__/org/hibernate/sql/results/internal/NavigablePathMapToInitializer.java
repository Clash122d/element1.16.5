// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.ResultsLogger;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.HashMap;

public final class NavigablePathMapToInitializer
{
    private HashMap<NavigablePath, InitializerHolder> map;
    
    public NavigablePathMapToInitializer() {
        this.map = null;
    }
    
    public Initializer<?> get(final NavigablePath navigablePath) {
        if (this.map != null && navigablePath != null) {
            final InitializerHolder h = this.map.get(navigablePath);
            if (h != null) {
                return h.initializer;
            }
        }
        return null;
    }
    
    public void put(final NavigablePath navigablePath, final Initializer<?> initializer) {
        Objects.requireNonNull(navigablePath);
        Objects.requireNonNull(initializer);
        if (this.map == null) {
            this.map = new HashMap<NavigablePath, InitializerHolder>();
        }
        this.map.put(navigablePath, new InitializerHolder(initializer));
    }
    
    public void logInitializers() {
        final ResultsLogger logger = ResultsLogger.RESULTS_MESSAGE_LOGGER;
        if (!logger.isDebugEnabled()) {
            return;
        }
        if (this.map == null) {
            logger.debug("Initializer list is empty");
        }
        else {
            final StringBuilder sb = new StringBuilder("Initializer list:\n");
            for (final Map.Entry<NavigablePath, InitializerHolder> holderEntry : this.map.entrySet()) {
                final NavigablePath navigablePath = holderEntry.getKey();
                final Initializer<?> initializer = holderEntry.getValue().initializer;
                final String formatted = String.format("  %s -> %s@%s (%s)", navigablePath, initializer, initializer.hashCode(), initializer.getInitializedPart());
                sb.append('\t');
                sb.append(formatted);
                sb.append('\n');
            }
            logger.debug(sb.toString());
        }
    }
    
    private static final class InitializerHolder
    {
        final Initializer<?> initializer;
        
        private InitializerHolder(final Initializer<?> init) {
            this.initializer = init;
        }
    }
}
