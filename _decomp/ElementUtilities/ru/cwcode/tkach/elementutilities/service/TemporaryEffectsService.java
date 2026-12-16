// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.service;

import ru.cwcode.cwutils.scheduler.annotationRepeatable.Repeat;
import java.util.List;
import java.util.Collection;
import org.bukkit.Bukkit;
import ru.cwcode.tkach.minedi.extension.paper.placeholder.Placeholder;
import ru.cwcode.cwutils.datetime.TimeFormatter;
import java.time.Duration;
import java.util.function.Function;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.OfflinePlayer;
import java.util.HashMap;
import org.bukkit.entity.Player;
import org.bukkit.persistence.PersistentDataType;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.DataType;
import org.bukkit.NamespacedKey;
import org.bukkit.potion.PotionEffect;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.collections.MapDataType;
import ru.cwcode.tkach.elementutilities.config.Messages;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class TemporaryEffectsService
{
    Messages messages;
    MapDataType<Map<PotionEffect, Long>, PotionEffect, Long> EFFECTS_TYPE;
    NamespacedKey EFFECTS_KEY;
    
    public TemporaryEffectsService() {
        this.EFFECTS_TYPE = (MapDataType<Map<PotionEffect, Long>, PotionEffect, Long>)DataType.asMap(DataType.POTION_EFFECT, PersistentDataType.LONG);
        this.EFFECTS_KEY = NamespacedKey.fromString("elementutilities:temporary_effects");
    }
    
    public void addEffect(final Player player, final PotionEffect potionEffect, final long ms) {
        final Map<PotionEffect, Long> playerEffects = (Map<PotionEffect, Long>)player.getPersistentDataContainer().getOrDefault(this.EFFECTS_KEY, (PersistentDataType)this.EFFECTS_TYPE, (Object)new HashMap());
        playerEffects.keySet().removeIf(x -> x.getType().equals((Object)potionEffect.getType()) && x.getAmplifier() <= potionEffect.getAmplifier());
        playerEffects.put(potionEffect, System.currentTimeMillis() + ms);
        player.getPersistentDataContainer().set(this.EFFECTS_KEY, (PersistentDataType)this.EFFECTS_TYPE, (Object)playerEffects);
    }
    
    @Placeholder(name = "tempeffect")
    public String getEffectDurationFormatted(final OfflinePlayer player, final String[] effectSplit) {
        final String effect = String.join("_", (CharSequence[])effectSplit);
        final Player online = player.getPlayer();
        if (online == null) {
            return "offline";
        }
        final PotionEffectType effectType = PotionEffectType.getByName(effect);
        if (effectType == null) {
            return "no such effect type: " + effect;
        }
        final Map<PotionEffect, Long> playerEffects = (Map<PotionEffect, Long>)online.getPersistentDataContainer().get(this.EFFECTS_KEY, (PersistentDataType)this.EFFECTS_TYPE);
        if (playerEffects == null) {
            return this.messages.noTempEffect.getLegacy();
        }
        final long effectDuration = playerEffects.entrySet().stream().filter(x -> x.getKey().getType().equals((Object)effectType) && x.getValue() > System.currentTimeMillis()).findFirst().map((Function<? super Object, ? extends Long>)Map.Entry::getValue).orElse(-1L);
        if (effectDuration <= System.currentTimeMillis()) {
            return this.messages.noTempEffect.getLegacy();
        }
        return TimeFormatter.getFormattedTime(Duration.ofMillis(effectDuration - System.currentTimeMillis()));
    }
    
    @Repeat(delay = 40L)
    private void tick() {
        Bukkit.getOnlinePlayers().forEach(player -> {
            final Map playerEffects = (Map)player.getPersistentDataContainer().get(this.EFFECTS_KEY, (PersistentDataType)this.EFFECTS_TYPE);
            if (playerEffects != null) {
                final boolean anyRemoved = playerEffects.values().removeIf(x -> x < System.currentTimeMillis());
                final List effectsToAdd = playerEffects.keySet().stream().filter(toAdd -> player.getActivePotionEffects().stream().allMatch(exists -> !exists.getType().equals((Object)toAdd.getType()) || exists.getAmplifier() <= toAdd.getAmplifier())).toList();
                if (!effectsToAdd.isEmpty()) {
                    final double playerHealth = player.getHealth();
                    player.addPotionEffects((Collection)effectsToAdd);
                    player.setHealth(playerHealth);
                }
                if (anyRemoved) {
                    player.getPersistentDataContainer().set(this.EFFECTS_KEY, (PersistentDataType)this.EFFECTS_TYPE, (Object)playerEffects);
                }
            }
        });
    }
}
