// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.standard;

import java.util.Objects;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.type.range.Range;

@API(status = API.Status.STABLE)
public abstract class NumberParser<C, N extends Number, R extends Range<N>> implements ArgumentParser<C, N>
{
    private final R range;
    
    protected NumberParser(final R range) {
        this.range = Objects.requireNonNull(range, "range");
    }
    
    public final R range() {
        return this.range;
    }
    
    public abstract boolean hasMax();
    
    public abstract boolean hasMin();
}
