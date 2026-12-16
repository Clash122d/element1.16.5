// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.leashing;

import de.Keyle.MyPet.api.util.locale.Translation;
import java.util.Iterator;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.configuration.settings.Setting;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.entity.leashing.LeashFlagName;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;

@LeashFlagName("BelowHP")
public class BelowHpFlag implements LeashFlag
{
    @Override
    public boolean check(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        for (final Setting setting : settings.all()) {
            final boolean isPercent = setting.getValue().endsWith("%");
            String valueString = setting.getValue();
            if (isPercent) {
                valueString = valueString.substring(0, valueString.length() - 1);
            }
            if (isPercent) {
                if (Util.isInt(valueString)) {
                    final int percent = Integer.parseInt(valueString);
                    return (entity.getHealth() - damage) * 100.0 / entity.getMaxHealth() <= percent;
                }
                continue;
            }
            else {
                if (Util.isDouble(valueString)) {
                    final double below = Double.parseDouble(valueString);
                    return entity.getHealth() - damage <= below;
                }
                continue;
            }
        }
        return true;
    }
    
    @Override
    public String getMissingMessage(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        double health = 0.0;
        for (final Setting setting : settings.all()) {
            final boolean isPercent = setting.getValue().endsWith("%");
            String valueString = setting.getValue();
            if (isPercent) {
                valueString = valueString.substring(0, valueString.length() - 1);
            }
            if (isPercent) {
                if (Util.isInt(valueString)) {
                    final int percent = Integer.parseInt(valueString);
                    health = entity.getMaxHealth() * percent / 100.0;
                    break;
                }
                continue;
            }
            else {
                if (Util.isDouble(valueString)) {
                    health = Double.parseDouble(valueString);
                    break;
                }
                continue;
            }
        }
        return Util.formatText(Translation.getString("Message.Command.CaptureHelper.Requirement.BelowHP", player), String.format("%1.2f", health));
    }
}
