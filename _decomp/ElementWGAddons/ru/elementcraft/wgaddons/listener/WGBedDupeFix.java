// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.listener;

import org.bukkit.event.EventHandler;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.LocalPlayer;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.Block;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.Keyed;
import org.bukkit.Tag;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000&
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\b\u001a\u00020	J\u0010\u0010
                                                   \u001a\u00020	2\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006""" }, d2 = { "Lru/elementcraft/wgaddons/listener/WGBedDupeFix;", "Lorg/bukkit/event/Listener;", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;)V", "setup", "", "onBedClick", "e", "Lorg/bukkit/event/player/PlayerInteractEvent;", "element-wg-addons" })
public final class WGBedDupeFix implements Listener
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    
    @Inject
    public WGBedDupeFix(@NotNull final Plugin plugin, @NotNull final Server server) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        this.plugin = plugin;
        this.server = server;
    }
    
    public final void setup() {
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    @EventHandler
    public final void onBedClick(@NotNull final PlayerInteractEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        if (e.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        final Block clickedBlock = e.getClickedBlock();
        if (clickedBlock == null) {
            return;
        }
        final Block block = clickedBlock;
        final ItemStack item2 = e.getItem();
        if (item2 == null) {
            return;
        }
        final ItemStack item = item2;
        if (!Tag.BEDS.isTagged((Keyed)item.getType())) {
            return;
        }
        final LocalPlayer localPlayer = WorldGuardPlugin.inst().wrapPlayer(e.getPlayer());
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        final Location location = BukkitAdapter.adapt(block.getLocation());
        if (!query.testBuild(location, localPlayer, new StateFlag[0])) {
            e.setCancelled(true);
        }
    }
}
