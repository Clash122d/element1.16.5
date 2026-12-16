// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.help;

import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.Command;
import java.util.function.Predicate;

@FunctionalInterface
@API(status = API.Status.STABLE)
public interface CommandPredicate<C> extends Predicate<Command<C>>
{
    default <C> CommandPredicate<C> acceptAll() {
        return cmd -> true;
    }
    
    boolean test(final Command<C> command);
}
