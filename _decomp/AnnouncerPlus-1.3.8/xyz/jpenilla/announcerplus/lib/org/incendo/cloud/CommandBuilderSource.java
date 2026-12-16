// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.meta.CommandMeta;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.description.Description;
import java.util.Collection;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface CommandBuilderSource<C>
{
    default Command.Builder<C> commandBuilder(final String name, final Collection<String> aliases, final Description description, final CommandMeta meta) {
        return this.decorateBuilder(Command.newBuilder(name, meta, description, (String[])aliases.toArray(new String[0])));
    }
    
    default Command.Builder<C> commandBuilder(final String name, final Collection<String> aliases, final CommandMeta meta) {
        return this.decorateBuilder(Command.newBuilder(name, meta, Description.empty(), (String[])aliases.toArray(new String[0])));
    }
    
    default Command.Builder<C> commandBuilder(final String name, final CommandMeta meta, final Description description, final String... aliases) {
        return this.decorateBuilder(Command.newBuilder(name, meta, description, aliases));
    }
    
    default Command.Builder<C> commandBuilder(final String name, final CommandMeta meta, final String... aliases) {
        return this.decorateBuilder(Command.newBuilder(name, meta, Description.empty(), aliases));
    }
    
    default Command.Builder<C> commandBuilder(final String name, final Description description, final String... aliases) {
        return this.decorateBuilder(Command.newBuilder(name, this.createDefaultCommandMeta(), description, aliases));
    }
    
    default Command.Builder<C> commandBuilder(final String name, final String... aliases) {
        return this.decorateBuilder(Command.newBuilder(name, this.createDefaultCommandMeta(), Description.empty(), aliases));
    }
    
    CommandMeta createDefaultCommandMeta();
    
    @API(status = API.Status.INTERNAL)
    Command.Builder<C> decorateBuilder(final Command.Builder<C> builder);
}
