// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.leashing;

import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.entity.Tameable;
import org.bukkit.entity.Horse;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.entity.leashing.LeashFlagName;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;

@LeashFlagName("Tamed")
public class TamedFlag implements LeashFlag
{
    @Override
    public boolean check(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        if (entity instanceof Horse) {
            return ((Horse)entity).isTamed() && ((Horse)entity).getOwner() == player;
        }
        return !(entity instanceof Tameable) || (((Tameable)entity).isTamed() && ((Tameable)entity).getOwner() == player);
    }
    
    @Override
    public String getMissingMessage(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        return Translation.getString("Message.Command.CaptureHelper.Requirement.Tamed", player);
    }
}
