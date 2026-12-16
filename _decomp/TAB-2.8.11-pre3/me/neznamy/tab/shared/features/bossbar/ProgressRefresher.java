// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.bossbar;

import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.packets.PacketPlayOutBoss;
import me.neznamy.tab.api.TabPlayer;
import java.util.List;
import me.neznamy.tab.shared.features.interfaces.Refreshable;

public class ProgressRefresher implements Refreshable
{
    private BossBarLine line;
    private List<String> usedPlaceholders;
    
    public ProgressRefresher(final BossBarLine line) {
        this.line = line;
        this.refreshUsedPlaceholders();
    }
    
    @Override
    public void refresh(final TabPlayer refreshed, final boolean force) {
        if (!refreshed.getActiveBossBars().contains(this.line)) {
            return;
        }
        refreshed.sendCustomPacket(new PacketPlayOutBoss(this.line.uuid, this.line.parseProgress(refreshed.getProperty("bossbar-progress-" + this.line.name).updateAndGet()) / 100.0f), TabFeature.BOSSBAR);
    }
    
    @Override
    public List<String> getUsedPlaceholders() {
        return this.usedPlaceholders;
    }
    
    @Override
    public void refreshUsedPlaceholders() {
        this.usedPlaceholders = TAB.getInstance().getPlaceholderManager().getUsedPlaceholderIdentifiersRecursive(this.line.progress);
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.BOSSBAR;
    }
}
