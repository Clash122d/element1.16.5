// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.bossBar;

import org.jetbrains.annotations.NotNull;
import ru.cwcode.cwutils.text.nanoid.NanoID;
import net.kyori.adventure.text.Component;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import org.bukkit.boss.BarFlag;
import java.util.Set;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.Bukkit;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.NamespacedKey;
import org.bukkit.boss.BossBar;
import java.util.UUID;
import java.util.HashMap;

public class LegacyBossBarAdapter
{
    private static final HashMap<UUID, BossBar> cachedBossBars;
    private static final HashMap<UUID, NamespacedKey> cachedBossBarsKeys;
    private static final LegacyComponentSerializer LEGACY_COMPONENT_SERIALIZER;
    
    public static void remove(final UUID uuid) {
        LegacyBossBarAdapter.cachedBossBars.remove(uuid);
        final NamespacedKey key = LegacyBossBarAdapter.cachedBossBarsKeys.remove(uuid);
        if (key != null) {
            Bukkit.removeBossBar(key);
        }
    }
    
    public static BossBar get(final UUID uuid) {
        return LegacyBossBarAdapter.cachedBossBars.get(uuid);
    }
    
    public static BossBar merge(final UUID uuid, final net.kyori.adventure.bossbar.BossBar bossBar) {
        final Component name = bossBar.name();
        final float progress = bossBar.progress();
        final Set<net.kyori.adventure.bossbar.BossBar.Flag> flags = bossBar.flags();
        final net.kyori.adventure.bossbar.BossBar.Color color = bossBar.color();
        final net.kyori.adventure.bossbar.BossBar.Overlay overlay = bossBar.overlay();
        final BarStyle barStyle = switch (overlay) {
            case NOTCHED_6 -> BarStyle.SEGMENTED_6;
            case NOTCHED_10 -> BarStyle.SEGMENTED_10;
            case NOTCHED_12 -> BarStyle.SEGMENTED_12;
            case NOTCHED_20 -> BarStyle.SEGMENTED_20;
            default -> BarStyle.SOLID;
        };
        final BarColor barColor = BarColor.valueOf(color.name());
        final Set<BarFlag> barFlags = flags.stream().map(flag -> {
            return switch (flag) {
                default -> throw new IncompatibleClassChangeError();
                case PLAY_BOSS_MUSIC -> BarFlag.PLAY_BOSS_MUSIC;
                case DARKEN_SCREEN -> BarFlag.DARKEN_SKY;
                case CREATE_WORLD_FOG -> BarFlag.CREATE_FOG;
            };
        }).collect((Collector<? super Object, ?, Set<BarFlag>>)Collectors.toSet());
        BossBar bossBarLegacy = LegacyBossBarAdapter.cachedBossBars.get(uuid);
        if (bossBarLegacy == null) {
            bossBarLegacy = createBossBar(uuid, barColor, barStyle, (BarFlag[])barFlags.toArray(BarFlag[]::new));
        }
        bossBarLegacy.setProgress((double)progress);
        bossBarLegacy.setStyle(barStyle);
        bossBarLegacy.setTitle(LegacyBossBarAdapter.LEGACY_COMPONENT_SERIALIZER.serialize(name));
        bossBarLegacy.setColor(barColor);
        for (final BarFlag value : BarFlag.values()) {
            final boolean shouldBe = barFlags.contains(value);
            final boolean actual = bossBarLegacy.hasFlag(value);
            if (shouldBe && !actual) {
                bossBarLegacy.addFlag(value);
            }
            else if (!shouldBe && actual) {
                bossBarLegacy.removeFlag(value);
            }
        }
        return bossBarLegacy;
    }
    
    @NotNull
    public static BossBar createBossBar(final UUID uuid, final BarColor barColor, final BarStyle barStyle, final BarFlag... barFlags) {
        final NamespacedKey namespacedKey = NamespacedKey.fromString("cwutils:" + NanoID.randomNanoId().toLowerCase());
        final BossBar bossBarLegacy = (BossBar)Bukkit.createBossBar(namespacedKey, "loading...", barColor, barStyle, barFlags);
        LegacyBossBarAdapter.cachedBossBars.put(uuid, bossBarLegacy);
        LegacyBossBarAdapter.cachedBossBarsKeys.put(uuid, namespacedKey);
        return bossBarLegacy;
    }
    
    static {
        cachedBossBars = new HashMap<UUID, BossBar>();
        cachedBossBarsKeys = new HashMap<UUID, NamespacedKey>();
        LEGACY_COMPONENT_SERIALIZER = LegacyComponentSerializer.builder().hexColors().useUnusualXRepeatedCharacterHexFormat().character('§').build();
    }
}
