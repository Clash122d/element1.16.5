// 
// Decompiled by Procyon v0.6.0
// 

package net.ess3.nms.refl.providers;

import java.lang.reflect.Field;
import org.bukkit.Server;
import org.bukkit.Bukkit;
import org.bukkit.command.SimpleCommandMap;
import net.ess3.nms.refl.ReflUtil;
import java.util.HashMap;
import org.bukkit.command.Command;
import java.util.Map;
import net.essentialsx.providers.ProviderData;
import net.ess3.provider.KnownCommandsProvider;

@ProviderData(description = "Reflection Known Commands Provider")
public class ReflKnownCommandsProvider implements KnownCommandsProvider
{
    private final Map<String, Command> knownCommands;
    
    public ReflKnownCommandsProvider() {
        Map<String, Command> knownCommands = new HashMap<String, Command>();
        try {
            final Class<? extends Server> craftServerClass = (Class<? extends Server>)ReflUtil.getOBCClass("CraftServer");
            if (craftServerClass != null) {
                final Field commandMapField = ReflUtil.getFieldCached(craftServerClass, "commandMap");
                if (commandMapField != null) {
                    final SimpleCommandMap simpleCommandMap = (SimpleCommandMap)commandMapField.get(Bukkit.getServer());
                    final Field knownCommandsField = ReflUtil.getFieldCached(SimpleCommandMap.class, "knownCommands");
                    if (knownCommandsField != null) {
                        knownCommands = (Map)knownCommandsField.get(simpleCommandMap);
                    }
                }
            }
        }
        catch (final Exception exception) {
            exception.printStackTrace();
        }
        finally {
            this.knownCommands = knownCommands;
        }
    }
    
    @Override
    public Map<String, Command> getKnownCommands() {
        return this.knownCommands;
    }
}
