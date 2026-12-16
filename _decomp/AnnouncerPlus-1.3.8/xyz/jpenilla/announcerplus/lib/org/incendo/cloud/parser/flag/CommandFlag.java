// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.flag;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.TypedCommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.permission.Permission;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class CommandFlag<T>
{
    private final String name;
    private final String[] aliases;
    private final Description description;
    private final Permission permission;
    private final FlagMode mode;
    private final TypedCommandComponent<?, T> commandComponent;
    
    private CommandFlag(final String name, final String[] aliases, final Description description, final Permission permission, final TypedCommandComponent<?, T> commandComponent, final FlagMode mode) {
        this.name = Objects.requireNonNull(name, "name cannot be null");
        this.aliases = Objects.requireNonNull(aliases, "aliases cannot be null");
        this.description = Objects.requireNonNull(description, "description cannot be null");
        this.permission = Objects.requireNonNull(permission, "permission cannot be null");
        this.commandComponent = commandComponent;
        this.mode = Objects.requireNonNull(mode, "mode cannot be null");
    }
    
    @API(status = API.Status.STABLE)
    public static <C> Builder<C, Void> builder(final String name) {
        return new Builder<C, Void>(name);
    }
    
    public String name() {
        return this.name;
    }
    
    public Collection<String> aliases() {
        return Arrays.asList(this.aliases);
    }
    
    @API(status = API.Status.STABLE)
    public FlagMode mode() {
        return this.mode;
    }
    
    @API(status = API.Status.STABLE)
    public Description description() {
        return this.description;
    }
    
    @API(status = API.Status.STABLE)
    public CommandComponent<?> commandComponent() {
        return this.commandComponent;
    }
    
    @API(status = API.Status.STABLE)
    public Permission permission() {
        return this.permission;
    }
    
    @Override
    public String toString() {
        return String.format("--%s", this.name);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final CommandFlag<?> that = (CommandFlag<?>)o;
        return this.name().equals(that.name());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name());
    }
    
    @API(status = API.Status.STABLE)
    public static final class Builder<C, T>
    {
        private final String name;
        private final String[] aliases;
        private final Description description;
        private final Permission permission;
        private final TypedCommandComponent<C, T> commandComponent;
        private final FlagMode mode;
        
        private Builder(final String name, final String[] aliases, final Description description, final Permission permission, final TypedCommandComponent<C, T> commandComponent, final FlagMode mode) {
            this.name = name;
            this.aliases = aliases;
            this.description = description;
            this.permission = permission;
            this.commandComponent = commandComponent;
            this.mode = mode;
        }
        
        private Builder(final String name) {
            this(name, new String[0], Description.empty(), Permission.empty(), null, FlagMode.SINGLE);
        }
        
        public Builder<C, T> withAliases(final String... aliases) {
            return this.withAliases(Arrays.asList(aliases));
        }
        
        @API(status = API.Status.STABLE)
        public Builder<C, T> withAliases(final Collection<String> aliases) {
            final Set<String> filteredAliases = new HashSet<String>();
            for (final String alias : aliases) {
                if (alias.isEmpty()) {
                    continue;
                }
                if (alias.length() > 1) {
                    throw new IllegalArgumentException(String.format("Alias '%s' has name longer than one character. This is not allowed", alias));
                }
                filteredAliases.add(alias);
            }
            return new Builder<C, T>(this.name, filteredAliases.toArray(new String[0]), this.description, this.permission, this.commandComponent, this.mode);
        }
        
        @API(status = API.Status.STABLE)
        public Builder<C, T> withDescription(final Description description) {
            return new Builder<C, T>(this.name, this.aliases, description, this.permission, this.commandComponent, this.mode);
        }
        
        public <N> Builder<C, N> withComponent(final TypedCommandComponent<C, N> component) {
            return new Builder<C, N>(this.name, this.aliases, this.description, this.permission, component, this.mode);
        }
        
        public <N> Builder<C, N> withComponent(final ParserDescriptor<? super C, N> parserDescriptor) {
            return this.withComponent((CommandComponent.Builder<C, N>)CommandComponent.builder(this.name, (ParserDescriptor<? super C, N>)parserDescriptor));
        }
        
        public <N> Builder<C, N> withComponent(final CommandComponent.Builder<C, N> builder) {
            return this.withComponent(builder.build());
        }
        
        @API(status = API.Status.STABLE)
        public Builder<C, T> withPermission(final Permission permission) {
            return new Builder<C, T>(this.name, this.aliases, this.description, permission, this.commandComponent, this.mode);
        }
        
        @API(status = API.Status.STABLE)
        public Builder<C, T> withPermission(final String permissionString) {
            return this.withPermission(Permission.of(permissionString));
        }
        
        @API(status = API.Status.STABLE)
        public Builder<C, T> asRepeatable() {
            return new Builder<C, T>(this.name, this.aliases, this.description, this.permission, this.commandComponent, FlagMode.REPEATABLE);
        }
        
        public CommandFlag<T> build() {
            return new CommandFlag<T>(this.name, this.aliases, this.description, this.permission, this.commandComponent, this.mode, null);
        }
    }
    
    @API(status = API.Status.STABLE)
    public enum FlagMode
    {
        SINGLE, 
        REPEATABLE;
    }
}
