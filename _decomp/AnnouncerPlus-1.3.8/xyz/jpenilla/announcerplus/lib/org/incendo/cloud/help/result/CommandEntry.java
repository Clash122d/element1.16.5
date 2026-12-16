// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help.result;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface CommandEntry<C> extends Comparable<CommandEntry<C>>
{
    default <C> CommandEntry<C> of(final Command<C> command, final String syntax) {
        return CommandEntryImpl.of(command, syntax);
    }
    
    Command<C> command();
    
    String syntax();
    
    default int compareTo(final CommandEntry<C> other) {
        return this.syntax().compareTo(other.syntax());
    }
}
