// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.dynamicBossBar.personal;

import ru.cwcode.cwutils.bossBar.LegacyBossBarAdapter;
import org.bukkit.entity.Player;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import java.util.function.Supplier;
import org.jetbrains.annotations.NotNull;
import java.util.UUID;

public class DynamicBossBar_v1_16_5 extends DynamicBossBar
{
    DynamicBossBar_v1_16_5(@NotNull final UUID uuid, @NotNull final Supplier<Component> title, @NotNull final Supplier<Float> progress, @NotNull final Supplier<Boolean> shouldRemove, @NotNull final Supplier<Boolean> shouldDisplay, @NotNull final Supplier<BossBar.Color> color, @NotNull final Supplier<BossBar.Overlay> overlay) {
        super(uuid, title, progress, shouldRemove, shouldDisplay, color, overlay);
    }
    
    @Override
    public void hide(final Player player) {
        final org.bukkit.boss.BossBar bossBar = LegacyBossBarAdapter.get(this.getUUID());
        if (bossBar == null) {
            return;
        }
        bossBar.removePlayer(player);
    }
    
    @Override
    public void show(final Player player) {
        final org.bukkit.boss.BossBar bossBar = LegacyBossBarAdapter.get(this.getUUID());
        if (bossBar == null) {
            return;
        }
        bossBar.addPlayer(player);
    }
    
    @Override
    public void onRemove() {
        super.onRemove();
        LegacyBossBarAdapter.remove(this.getUUID());
    }
    
    @Override
    public void update(final Player onlinePlayer) {
        super.update(onlinePlayer);
        LegacyBossBarAdapter.merge(this.getUUID(), this.getBossBar());
    }
}
