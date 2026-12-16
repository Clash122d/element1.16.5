// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.util;

import java.util.concurrent.ConcurrentHashMap;
import com.projectkorra.projectkorra.ability.util.PassiveManager;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.command.Commands;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import com.projectkorra.projectkorra.chiblocking.passive.ChiSaturation;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.airbending.passive.AirSaturation;
import org.bukkit.entity.Player;
import java.util.Map;

public class PassiveHandler
{
    private static final Map<Player, Float> FOOD;
    
    public static float getExhaustion(final Player player, float level, final double factor) {
        if (!PassiveHandler.FOOD.containsKey(player)) {
            PassiveHandler.FOOD.put(player, level);
            return level;
        }
        final float oldlevel = PassiveHandler.FOOD.get(player);
        if (level < oldlevel) {
            level = 0.0f;
        }
        else {
            level = (float)((level - oldlevel) * factor + oldlevel);
        }
        PassiveHandler.FOOD.put(player, level);
        return level;
    }
    
    public static void checkExhaustionPassives(final Player player) {
        final CoreAbility airSaturation = CoreAbility.getAbility(AirSaturation.class);
        final CoreAbility chiSaturation = CoreAbility.getAbility(ChiSaturation.class);
        if (airSaturation != null && !airSaturation.isEnabled() && chiSaturation != null && !chiSaturation.isEnabled()) {
            return;
        }
        double air = AirSaturation.getExhaustionFactor();
        double chi = ChiSaturation.getExhaustionFactor();
        if (ConfigManager.defaultConfig.get().getStringList("Properties.DisabledWorlds").contains(player.getWorld().getName())) {
            return;
        }
        if (Commands.isToggledForAll && ConfigManager.defaultConfig.get().getBoolean("Properties.TogglePassivesWithAllBending")) {
            return;
        }
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer == null) {
            return;
        }
        if (!PassiveManager.hasPassive(player, CoreAbility.getAbility(AirSaturation.class))) {
            air = 0.0;
        }
        if (!PassiveManager.hasPassive(player, CoreAbility.getAbility(ChiSaturation.class))) {
            chi = 0.0;
        }
        final double max = Math.max(air, chi);
        if (max == 0.0) {
            return;
        }
        player.setExhaustion(getExhaustion(player, player.getExhaustion(), max));
    }
    
    static {
        FOOD = new ConcurrentHashMap<Player, Float>();
    }
}
