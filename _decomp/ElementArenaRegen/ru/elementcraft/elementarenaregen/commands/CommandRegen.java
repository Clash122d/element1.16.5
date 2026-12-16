// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.commands;

import org.bukkit.command.CommandSender;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.elementarenaregen.managers.ConfigManager;
import ru.elementcraft.elementarenaregen.ElementArenaRegen;

public class CommandRegen extends CommandNodeBukkit
{
    private final ElementArenaRegen elementArenaRegen;
    
    public CommandRegen(final ConfigManager configManager, final CommandNodeBukkit root, final ElementArenaRegen elementArenaRegen) {
        super(configManager, root, "regen", "elementarenaregen.command.regen");
        this.elementArenaRegen = elementArenaRegen;
    }
    
    @Override
    public List<String> getDescription() {
        return Collections.singletonList(this.configManager.getMessage("command_regen"));
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 0) {
            this.sendCurrentHelp(sender);
            return;
        }
        this.elementArenaRegen.getZone().scheduleRegen();
        sender.sendMessage(this.configManager.getMessage("regen_successfully"));
    }
}
