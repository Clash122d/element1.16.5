// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.syntax;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.internal.CommandNode;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.List;
import org.apiguardian.api.API;

@FunctionalInterface
@API(status = API.Status.STABLE)
public interface CommandSyntaxFormatter<C>
{
    String apply(final C sender, final List<CommandComponent<C>> commandComponents, final CommandNode<C> node);
}
