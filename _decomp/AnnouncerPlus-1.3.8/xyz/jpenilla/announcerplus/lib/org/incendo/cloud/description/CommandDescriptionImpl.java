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
@Generated(from = "CommandDescription", generator = "Immutables")
@Immutable
final class CommandDescriptionImpl implements CommandDescription
{
    private final Description description;
    private final Description verboseDescription;
    
    private CommandDescriptionImpl(final Description description, final Description verboseDescription) {
        this.description = Objects.requireNonNull(description, "description");
        this.verboseDescription = Objects.requireNonNull(verboseDescription, "verboseDescription");
    }
    
    private CommandDescriptionImpl(final CommandDescriptionImpl original, final Description description, final Description verboseDescription) {
        this.description = description;
        this.verboseDescription = verboseDescription;
    }
    
    @Override
    public Description description() {
        return this.description;
    }
    
    @Override
    public Description verboseDescription() {
        return this.verboseDescription;
    }
    
    public final CommandDescriptionImpl withDescription(final Description value) {
        if (this.description == value) {
            return this;
        }
        final Description newValue = Objects.requireNonNull(value, "description");
        return new CommandDescriptionImpl(this, newValue, this.verboseDescription);
    }
    
    public final CommandDescriptionImpl withVerboseDescription(final Description value) {
        if (this.verboseDescription == value) {
            return this;
        }
        final Description newValue = Objects.requireNonNull(value, "verboseDescription");
        return new CommandDescriptionImpl(this, this.description, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof CommandDescriptionImpl && this.equalTo(0, (CommandDescriptionImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final CommandDescriptionImpl another) {
        return this.description.equals(another.description) && this.verboseDescription.equals(another.verboseDescription);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.description.hashCode();
        h += (h << 5) + this.verboseDescription.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "CommandDescription{description=" + this.description + ", verboseDescription=" + this.verboseDescription + "}";
    }
    
    public static CommandDescriptionImpl of(final Description description, final Description verboseDescription) {
        return new CommandDescriptionImpl(description, verboseDescription);
    }
    
    public static CommandDescriptionImpl copyOf(final CommandDescription instance) {
        if (instance instanceof CommandDescriptionImpl) {
            return (CommandDescriptionImpl)instance;
        }
        return of(instance.description(), instance.verboseDescription());
    }
}
