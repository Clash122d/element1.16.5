// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.platforms.bukkit.features;

import org.bukkit.entity.Player;
import org.bukkit.Location;
import java.util.Iterator;
import me.neznamy.tab.platforms.bukkit.BukkitPacketBuilder;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.bossbar.BossBar;
import me.neznamy.tab.shared.features.interfaces.RespawnEventListener;

public class BossBar_legacy implements RespawnEventListener
{
    private final int WITHER_DISTANCE = 75;
    private BossBar mainFeature;
    
    public BossBar_legacy(final BossBar mainFeature, final TAB tab) {
        this.mainFeature = mainFeature;
        tab.getCPUManager().startRepeatingMeasuredTask(900, "refreshing bossbar", TabFeature.BOSSBAR, UsageType.TELEPORTING_ENTITY, new Runnable() {
            @Override
            public void run() {
                for (final TabPlayer all : tab.getPlayers()) {
                    for (final me.neznamy.tab.api.bossbar.BossBar l : all.getActiveBossBars()) {
                        try {
                            all.sendPacket(((BukkitPacketBuilder)tab.getPacketBuilder()).buildEntityTeleportPacket(l.getEntityId(), BossBar_legacy.this.getWitherLocation(all)), TabFeature.BOSSBAR);
                        }
                        catch (final Exception e) {
                            tab.getErrorManager().printError("Failed to create PacketPlayOutEntityTeleport", e);
                        }
                    }
                }
            }
        });
    }
    
    @Override
    public void onRespawn(final TabPlayer respawned) {
        this.mainFeature.detectBossBarsAndSend(respawned);
    }
    
    public Location getWitherLocation(final TabPlayer p) {
        final Player pl = (Player)p.getPlayer();
        final Location loc = pl.getEyeLocation().add(pl.getEyeLocation().getDirection().normalize().multiply(75));
        if (loc.getY() < 1.0) {
            loc.setY(1.0);
        }
        return loc;
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.BOSSBAR;
    }
}
