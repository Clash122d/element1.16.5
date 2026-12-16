// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.commands;

import ru.elementcraft.elementarenaregen.region.Zone;
import org.bukkit.command.CommandSender;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.elementarenaregen.managers.ConfigManager;
import ru.elementcraft.elementarenaregen.ElementArenaRegen;

public class CommandInfo extends CommandNodeBukkit
{
    private final ElementArenaRegen elementArenaRegen;
    
    public CommandInfo(final ConfigManager configManager, final CommandNodeBukkit root, final ElementArenaRegen elementArenaRegen) {
        super(configManager, root, "info", "elementarenaregen.command.info");
        this.elementArenaRegen = elementArenaRegen;
    }
    
    @Override
    public List<String> getDescription() {
        return Collections.singletonList(this.configManager.getMessage("command_info"));
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 0) {
            this.sendCurrentHelp(sender);
            return;
        }
        final Zone zone = this.elementArenaRegen.getZone();
        sender.sendMessage("Info: " + String.valueOf(zone));
    }
}
