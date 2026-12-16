// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.entity.leashing;

import de.Keyle.MyPet.api.Util;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.World;
import java.util.function.Predicate;
import java.util.Objects;
import org.bukkit.Bukkit;
import de.Keyle.MyPet.api.util.locale.Translation;
import java.util.Iterator;
import de.Keyle.MyPet.api.util.configuration.settings.Setting;
import de.Keyle.MyPet.api.util.configuration.settings.Settings;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import de.Keyle.MyPet.api.entity.leashing.LeashFlagName;
import de.Keyle.MyPet.api.entity.leashing.LeashFlag;

@LeashFlagName("World")
public class WorldFlag implements LeashFlag
{
    @Override
    public boolean check(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        for (final Setting setting : settings.all()) {
            if (setting.getValue().equals(entity.getWorld().getName())) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String getMissingMessage(final Player player, final LivingEntity entity, final double damage, final Settings settings) {
        final Iterator<Setting> iterator = settings.all().iterator();
        Setting setting = null;
        while (iterator.hasNext()) {
            setting = iterator.next();
            if (setting.getValue().equals(entity.getWorld().getName())) {
                return Translation.getString("Message.Command.CaptureHelper.Requirement.World.Right", player);
            }
        }
        final String worlds = settings.all().stream().map(setting -> Bukkit.getWorld(setting.getValue())).filter(Objects::nonNull).map((Function<? super Object, ?>)World::getName).collect((Collector<? super Object, ?, String>)Collectors.joining(", "));
        return Util.formatText(Translation.getString("Message.Command.CaptureHelper.Requirement.World.Wrong", player), worlds);
    }
}
