// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.leashing;

import de.Keyle.MyPet.api.util.locale.Translation;
import java.util.Iterator;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.configuration.settings.Setting;
import org.bukkit.entity.Slime;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.entity.leashing.LeashFlagName;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;

@LeashFlagName("Size")
public class SizeFlag implements LeashFlag
{
    @Override
    public boolean check(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        if (entity instanceof Slime) {
            for (final Setting setting : settings.all()) {
                if (Util.isInt(setting.getKey())) {
                    return ((Slime)entity).getSize() >= Integer.parseInt(setting.getKey());
                }
            }
            boolean correctSize = true;
            if (settings.map().containsKey("min") && Util.isInt(settings.map().get("min").getValue())) {
                correctSize = (((Slime)entity).getSize() >= Integer.parseInt(settings.map().get("min").getValue()));
            }
            if (settings.map().containsKey("max") && Util.isInt(settings.map().get("max").getValue())) {
                correctSize = (correctSize && ((Slime)entity).getSize() <= Integer.parseInt(settings.map().get("max").getValue()));
            }
            return correctSize;
        }
        return true;
    }
    
    @Override
    public String getMissingMessage(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        if (entity instanceof Slime) {
            for (final Setting setting : settings.all()) {
                if (Util.isInt(setting.getKey())) {
                    return Util.formatText(Translation.getString("Message.Command.CaptureHelper.Requirement.Size.Equal", player), setting.getKey());
                }
            }
            String message = null;
            if (settings.map().containsKey("min") && Util.isInt(settings.map().get("min").getValue())) {
                message = Util.formatText(Translation.getString("Message.Command.CaptureHelper.Requirement.Size.Min", player), settings.map().get("min").getValue());
            }
            if (settings.map().containsKey("max") && Util.isInt(settings.map().get("max").getValue())) {
                if (message != null) {
                    message += ", ";
                }
                else {
                    message = "";
                }
                message += Util.formatText(Translation.getString("Message.Command.CaptureHelper.Requirement.Size.Min", player), settings.map().get("max").getValue());
            }
            return message;
        }
        return null;
    }
}
