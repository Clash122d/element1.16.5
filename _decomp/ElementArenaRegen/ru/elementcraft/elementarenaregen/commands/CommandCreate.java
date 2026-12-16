// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementarenaregen.commands;

import ru.elementcraft.elementarenaregen.region.Zone;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.session.SessionManager;
import org.bukkit.World;
import ru.elementcraft.elementarenaregen.blocks.BlockPosition;
import com.sk89q.worldedit.session.SessionOwner;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldedit.WorldEdit;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.Collections;
import java.util.List;
import ru.elementcraft.elementarenaregen.managers.ConfigManager;
import ru.elementcraft.elementarenaregen.ElementArenaRegen;

public class CommandCreate extends CommandNodeBukkit
{
    private final ElementArenaRegen elementArenaRegen;
    
    public CommandCreate(final ConfigManager configManager, final CommandNodeBukkit root, final ElementArenaRegen elementArenaRegen) {
        super(configManager, root, "create", "elementarenaregen.command.create");
        this.elementArenaRegen = elementArenaRegen;
    }
    
    @Override
    public List<String> getDescription() {
        return Collections.singletonList(this.configManager.getMessage("command_create"));
    }
    
    @Override
    public void onExecute(final CommandSender sender, final String[] args) {
        if (args.length > 1) {
            this.sendCurrentHelp(sender);
            return;
        }
        if (sender instanceof final Player pl) {
            String zoneName;
            if (args.length > 0) {
                zoneName = args[0];
            }
            else {
                zoneName = null;
            }
            final World world = pl.getWorld();
            final SessionManager sessionManager = WorldEdit.getInstance().getSessionManager();
            try {
                final LocalSession session = sessionManager.get((SessionOwner)BukkitAdapter.adapt(sender));
                final Region region = session.getSelection();
                final BlockVector3 min = region.getMinimumPoint();
                final BlockVector3 max = region.getMaximumPoint();
                final Zone zone = (zoneName == null) ? this.elementArenaRegen.getZone() : this.elementArenaRegen.getZoneManager().registerZone(zoneName);
                zone.save(world, new BlockPosition(min.getBlockX(), min.getBlockY(), min.getBlockZ()), new BlockPosition(max.getBlockX(), max.getBlockY(), max.getBlockZ())).thenAccept(isSaved -> {
                    if (isSaved) {
                        sender.sendMessage(this.configManager.getMessage("arena_successfully_created"));
                    }
                });
            }
            catch (final Exception e) {
                sender.sendMessage(this.configManager.getMessage("arena_create_failed") + ": " + e.getMessage());
            }
            return;
        }
        sender.sendMessage(this.configManager.getMessage("only_player"));
    }
}
