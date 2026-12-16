// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser;

import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class ParserParameter<T>
{
    private final String key;
    private final TypeToken<T> expectedType;
    
    public ParserParameter(final String key, final TypeToken<T> expectedType) {
        this.key = key;
        this.expectedType = expectedType;
    }
    
    public String key() {
        return this.key;
    }
    
    public TypeToken<T> expectedType() {
        return this.expectedType;
    }
    
    @Override
    public final boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ParserParameter<?> that = (ParserParameter<?>)o;
        return Objects.equals(this.key, that.key) && Objects.equals(this.expectedType, that.expectedType);
    }
    
    @Override
    public final int hashCode() {
        return Objects.hash(this.key, this.expectedType);
    }
}
