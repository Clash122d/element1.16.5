// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.firebending.passive;

import com.projectkorra.projectkorra.earthbending.Tremorsense;
import com.projectkorra.projectkorra.ability.CoreAbility;
import com.projectkorra.projectkorra.firebending.Illumination;
import com.projectkorra.projectkorra.BendingPlayer;
import com.projectkorra.projectkorra.configuration.ConfigManager;
import com.projectkorra.projectkorra.command.Commands;
import org.bukkit.entity.Player;

public class FirePassive
{
    public static void handle(final Player player) {
        if (Commands.isToggledForAll && ConfigManager.defaultConfig.get().getBoolean("Properties.TogglePassivesWithAllBending")) {
            return;
        }
        final BendingPlayer bPlayer = BendingPlayer.getBendingPlayer(player);
        if (bPlayer != null && bPlayer.canBendPassive(CoreAbility.getAbility(Illumination.class)) && bPlayer.canUsePassive(CoreAbility.getAbility(Illumination.class)) && !CoreAbility.hasAbility(player, Illumination.class) && (!CoreAbility.hasAbility(player, Tremorsense.class) || !bPlayer.isTremorSensing()) && bPlayer.canBendIgnoreBinds(CoreAbility.getAbility("Illumination")) && ConfigManager.defaultConfig.get().getBoolean("Abilities.Fire.Illumination.Passive") && bPlayer.isIlluminating()) {
            new Illumination(player);
        }
    }
}
