// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.commands.content;

import org.bukkit.command.CommandSender;
import java.util.Set;
import splug.slib.commands.data.CommandData;

public interface ArgumentContent<T extends CommandData>
{
    Set<String> getArgs();
    
    @Deprecated
    Set<String> getArgs(final String p0);
    
    Set<String> getTapCompleteArgs(final String p0);
    
    boolean isTargetArg(final String p0);
    
    boolean hasPermission(final CommandSender p0);
    
    void handleArgumentData(final ArgumentHandleData<T> p0);
}
