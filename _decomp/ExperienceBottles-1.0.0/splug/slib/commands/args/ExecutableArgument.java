// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.args;

import org.bukkit.command.CommandSender;
import splug.slib.commands.data.CommandData;

public interface ExecutableArgument<T extends CommandData>
{
    void execute(final CommandSender p0, final String[] p1, final T p2);
}
