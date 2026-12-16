// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.commands;

import ru.elementcraft.elementarenaregen.region.Zone;
import java.time.Duration;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.command.CommandSender;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.elementarenaregen.managers.ConfigManager;
import ru.elementcraft.elementarenaregen.ElementArenaRegen;

public class CommandReload extends CommandNodeBukkit
{
    private final ElementArenaRegen elementArenaRegen;
    
    public CommandReload(final ConfigManager configManager, final CommandNodeBukkit root, final ElementArenaRegen elementArenaRegen) {
        super(configManager, root, "reload", "elementarenaregen.command.reload");
        this.elementArenaRegen = elementArenaRegen;
    }
    
    @Override
    public List<String> getDescription() {
        return Collections.singletonList(this.configManager.getMessage("command_reload"));
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length != 0) {
            this.sendCurrentHelp(sender);
            return;
        }
        this.configManager.load(ElementArenaRegen.getInstance());
        final Zone zone = this.elementArenaRegen.getZone();
        zone.setRegenDelay(Duration.ofSeconds(this.configManager.getTime()));
        zone.setBlocksPerTick(this.configManager.getBlockPerTick());
        zone.scheduleWaiting();
        sender.sendMessage(this.configManager.getMessage("configuration_reloaded"));
    }
}
