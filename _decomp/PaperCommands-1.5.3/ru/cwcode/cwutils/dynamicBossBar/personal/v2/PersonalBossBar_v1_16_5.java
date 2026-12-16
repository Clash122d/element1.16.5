// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dynamicBossBar.personal.v2;

import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import java.util.function.Consumer;
import ru.cwcode.cwutils.bossBar.LegacyBossBarAdapter;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Supplier;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import java.util.function.Function;
import java.util.UUID;
import net.kyori.adventure.bossbar.BossBar;
import java.util.Map;

public class PersonalBossBar_v1_16_5 extends PersonalBossBar
{
    Map<BossBar, UUID> bars;
    
    public PersonalBossBar_v1_16_5(final UUID uuid, final Function<Player, Component> title, final Function<Player, Float> progress, final Function<Player, Boolean> shouldDisplay, final Function<Player, BossBar.Color> color, final Function<Player, BossBar.Overlay> overlay, final Supplier<Boolean> shouldRemove) {
        super(uuid, title, progress, shouldDisplay, color, overlay, shouldRemove);
        this.bars = new ConcurrentHashMap<BossBar, UUID>();
    }
    
    @Override
    protected void delete() {
        super.delete();
        this.bars.values().forEach(LegacyBossBarAdapter::remove);
    }
    
    @Override
    protected void remove(final Player player) {
        final BossBar bossBar = this.bossBars.get(player);
        LegacyBossBarAdapter.remove(this.bars.get(bossBar));
        this.bars.remove(bossBar);
        super.remove(player);
    }
    
    @Override
    protected void hide(final Player player, final BossBar bossBar) {
        final UUID barUUID = this.bars.get(bossBar);
        if (barUUID == null) {
            return;
        }
        final org.bukkit.boss.BossBar bossBarOld = LegacyBossBarAdapter.get(barUUID);
        if (bossBarOld == null) {
            return;
        }
        bossBarOld.removePlayer(player);
    }
    
    @Override
    protected void show(final Player player, final BossBar bossBar) {
        final org.bukkit.boss.BossBar bossBarOld = LegacyBossBarAdapter.get(this.bars.get(bossBar));
        if (bossBarOld == null) {
            return;
        }
        bossBarOld.addPlayer(player);
    }
    
    @Override
    protected BossBar createBossBar() {
        final BossBar bossBar = super.createBossBar();
        final UUID uuid = UUID.randomUUID();
        this.bars.put(bossBar, uuid);
        LegacyBossBarAdapter.createBossBar(uuid, BarColor.WHITE, BarStyle.SEGMENTED_12, new BarFlag[0]);
        return bossBar;
    }
    
    @Override
    protected void update(final Player player) {
        super.update(player);
        final BossBar bossBar = this.bossBars.get(player);
        if (bossBar == null) {
            return;
        }
        LegacyBossBarAdapter.merge(this.bars.get(bossBar), bossBar);
    }
}
