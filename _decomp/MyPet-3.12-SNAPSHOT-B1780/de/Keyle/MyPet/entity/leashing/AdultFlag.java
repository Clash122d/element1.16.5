// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.leashing;

import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.entity.Zombie;
import org.bukkit.entity.Ageable;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.entity.leashing.LeashFlagName;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;

@LeashFlagName("Adult")
public class AdultFlag implements LeashFlag
{
    @Override
    public boolean check(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        if (entity instanceof Ageable) {
            return ((Ageable)entity).isAdult();
        }
        return !(entity instanceof Zombie) || !((Zombie)entity).isBaby();
    }
    
    @Override
    public String getMissingMessage(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        return Translation.getString("Message.Command.CaptureHelper.Requirement.Adult", player);
    }
}
