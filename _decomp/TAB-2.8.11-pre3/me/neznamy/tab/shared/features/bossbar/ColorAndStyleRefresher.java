// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.bossbar;

import java.util.Collection;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.Property;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.packets.PacketPlayOutBoss;
import me.neznamy.tab.api.TabPlayer;
import java.util.List;
import me.neznamy.tab.shared.features.interfaces.Refreshable;

public class ColorAndStyleRefresher implements Refreshable
{
    private BossBarLine line;
    private List<String> usedPlaceholders;
    
    public ColorAndStyleRefresher(final BossBarLine line) {
        this.line = line;
        this.refreshUsedPlaceholders();
    }
    
    @Override
    public void refresh(final TabPlayer refreshed, final boolean force) {
        if (!refreshed.getActiveBossBars().contains(this.line)) {
            return;
        }
        final Property color = refreshed.getProperty("bossbar-color-" + this.line.name);
        final Property style = refreshed.getProperty("bossbar-style-" + this.line.name);
        refreshed.sendCustomPacket(new PacketPlayOutBoss(this.line.uuid, this.line.parseColor(color.updateAndGet()), this.line.parseStyle(style.updateAndGet())), TabFeature.BOSSBAR);
    }
    
    @Override
    public List<String> getUsedPlaceholders() {
        return this.usedPlaceholders;
    }
    
    @Override
    public void refreshUsedPlaceholders() {
        (this.usedPlaceholders = TAB.getInstance().getPlaceholderManager().getUsedPlaceholderIdentifiersRecursive(this.line.color)).addAll(TAB.getInstance().getPlaceholderManager().getUsedPlaceholderIdentifiersRecursive(this.line.style));
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.BOSSBAR;
    }
}
