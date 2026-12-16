// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.provider.providers;

import net.essentialsx.providers.ProviderTest;
import org.bukkit.command.CommandMap;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import java.util.Map;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.KnownCommandsProvider;

@ProviderData(description = "Paper Known Commands Provider", weight = 1)
public class PaperKnownCommandsProvider implements KnownCommandsProvider
{
    @Override
    public Map<String, Command> getKnownCommands() {
        return Bukkit.getCommandMap().getKnownCommands();
    }
    
    @ProviderTest
    public static boolean test() {
        try {
            Bukkit.class.getDeclaredMethod("getCommandMap", (Class<?>[])new Class[0]);
            CommandMap.class.getDeclaredMethod("getKnownCommands", (Class<?>[])new Class[0]);
            return true;
        }
        catch (final NoSuchMethodException e) {
            return false;
        }
    }
}
