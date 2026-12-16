// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.leashing;

import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.entity.leashing.LeashFlagName;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;

@LeashFlagName("LowHP")
public class LowHpFlag implements LeashFlag
{
    @Override
    public boolean check(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        return (entity.getHealth() - damage) / entity.getMaxHealth() <= 0.1;
    }
    
    @Override
    public String getMissingMessage(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        return Util.formatText(Translation.getString("Message.Command.CaptureHelper.Requirement.LowHP", player), String.format("%1.2f", entity.getMaxHealth() * 0.1));
    }
}
