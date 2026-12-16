// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.leashing;

import java.util.Iterator;
import de.Keyle.MyPet.api.Util;
import de.Keyle.MyPet.api.util.configuration.settings.Setting;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import java.util.Random;
import de.Keyle.MyPet.api.entity.leashing.LeashFlagName;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;

@LeashFlagName("Chance")
public class ChanceFlag implements LeashFlag
{
    Random random;
    
    public ChanceFlag() {
        this.random = new Random();
    }
    
    @Override
    public boolean check(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        final int r = this.random.nextInt(100);
        for (final Setting setting : settings.all()) {
            if (Util.isInt(setting.getKey().replace("%", "").trim())) {
                final int chance = Integer.parseInt(setting.getValue().replace("%", "").trim());
                return r <= chance;
            }
        }
        return true;
    }
    
    @Override
    public boolean ignoredByHelper() {
        return true;
    }
}
