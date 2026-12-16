// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description;

import javax.annotation.Nullable;
import java.util.Objects;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "Description", generator = "Immutables")
@Immutable
final class DescriptionImpl implements Description
{
    private final String textDescription;
    
    private DescriptionImpl(final String textDescription) {
        this.textDescription = Objects.requireNonNull(textDescription, "textDescription");
    }
    
    private DescriptionImpl(final DescriptionImpl original, final String textDescription) {
        this.textDescription = textDescription;
    }
    
    @Override
    public String textDescription() {
        return this.textDescription;
    }
    
    public final DescriptionImpl withTextDescription(final String value) {
        final String newValue = Objects.requireNonNull(value, "textDescription");
        if (this.textDescription.equals(newValue)) {
            return this;
        }
        return new DescriptionImpl(this, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof DescriptionImpl && this.equalTo(0, (DescriptionImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final DescriptionImpl another) {
        return this.textDescription.equals(another.textDescription);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.textDescription.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "Description{textDescription=" + this.textDescription + "}";
    }
    
    public static DescriptionImpl of(final String textDescription) {
        return new DescriptionImpl(textDescription);
    }
    
    public static DescriptionImpl copyOf(final Description instance) {
        if (instance instanceof DescriptionImpl) {
            return (DescriptionImpl)instance;
        }
        return of(instance.textDescription());
    }
}
