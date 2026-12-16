// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description;

import java.util.Objects;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface Description
{
    public static final Description EMPTY = DescriptionImpl.of("");
    
    default Description empty() {
        return Description.EMPTY;
    }
    
    default Description of(final String string) {
        if (Objects.requireNonNull(string, "string").isEmpty()) {
            return empty();
        }
        return DescriptionImpl.of(string);
    }
    
    default Description description(final String string) {
        return of(string);
    }
    
    String textDescription();
    
    default boolean isEmpty() {
        return this.textDescription().isEmpty();
    }
}
