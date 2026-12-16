// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bean;

import javax.annotation.Nullable;
import java.util.Objects;
import java.util.Collection;
import javax.annotation.concurrent.Immutable;
import org.immutables.value.Generated;
import org.apiguardian.api.API;
import javax.annotation.CheckReturnValue;
import javax.annotation.ParametersAreNonnullByDefault;

@ParametersAreNonnullByDefault
@CheckReturnValue
@API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "CommandProperties", generator = "Immutables")
@Immutable
final class CommandPropertiesImpl implements CommandProperties
{
    private final String name;
    private final Collection<String> aliases;
    
    private CommandPropertiesImpl(final String name, final Collection<String> aliases) {
        this.name = Objects.requireNonNull(name, "name");
        this.aliases = Objects.requireNonNull(aliases, "aliases");
    }
    
    private CommandPropertiesImpl(final CommandPropertiesImpl original, final String name, final Collection<String> aliases) {
        this.name = name;
        this.aliases = aliases;
    }
    
    @Override
    public String name() {
        return this.name;
    }
    
    @Override
    public Collection<String> aliases() {
        return this.aliases;
    }
    
    public final CommandPropertiesImpl withName(final String value) {
        final String newValue = Objects.requireNonNull(value, "name");
        if (this.name.equals(newValue)) {
            return this;
        }
        return new CommandPropertiesImpl(this, newValue, this.aliases);
    }
    
    public final CommandPropertiesImpl withAliases(final Collection<String> value) {
        if (this.aliases == value) {
            return this;
        }
        final Collection<String> newValue = Objects.requireNonNull(value, "aliases");
        return new CommandPropertiesImpl(this, this.name, newValue);
    }
    
    @Override
    public boolean equals(@Nullable final Object another) {
        return this == another || (another instanceof CommandPropertiesImpl && this.equalTo(0, (CommandPropertiesImpl)another));
    }
    
    private boolean equalTo(final int synthetic, final CommandPropertiesImpl another) {
        return this.name.equals(another.name) && this.aliases.equals(another.aliases);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.name.hashCode();
        h += (h << 5) + this.aliases.hashCode();
        return h;
    }
    
    @Override
    public String toString() {
        return "CommandProperties{name=" + this.name + ", aliases=" + this.aliases + "}";
    }
    
    public static CommandPropertiesImpl of(final String name, final Collection<String> aliases) {
        return new CommandPropertiesImpl(name, aliases);
    }
    
    public static CommandPropertiesImpl copyOf(final CommandProperties instance) {
        if (instance instanceof CommandPropertiesImpl) {
            return (CommandPropertiesImpl)instance;
        }
        return of(instance.name(), instance.aliases());
    }
}
