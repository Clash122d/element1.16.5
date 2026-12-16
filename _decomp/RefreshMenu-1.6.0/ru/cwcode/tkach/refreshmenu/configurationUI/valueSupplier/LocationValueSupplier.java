// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.configurationUI.valueSupplier;

import ru.cwcode.cwutils.numbers.NumbersUtils;
import org.bukkit.Location;
import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import org.bukkit.entity.Player;
import java.lang.reflect.Field;

public class LocationValueSupplier implements ValueSupplier
{
    @Override
    public void supplyValue(final Field field, final Object object, final Player player, final View view) {
        try {
            field.set(object, player.getLocation());
            view.open(player);
        }
        catch (final IllegalAccessException e) {
            player.sendMessage((Component)Component.text("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0443\u0441\u0442\u0430\u043d\u043e\u0432\u0438\u0442\u044c \u043b\u043e\u043a\u0430\u0446\u0438\u044e"));
        }
    }
    
    @Override
    public String getValueFancy(final Object object, final Field field) {
        try {
            final Location location = (Location)field.get(object);
            return "%s, %s %s %s, %s %s".formatted(location.getWorld().getName(), NumbersUtils.round(location.getX(), 1), NumbersUtils.round(location.getY(), 1), NumbersUtils.round(location.getZ(), 1), NumbersUtils.round((double)location.getPitch(), 1), NumbersUtils.round((double)location.getYaw(), 1));
        }
        catch (final Exception e) {
            return "\u041d\u0435 \u0437\u0430\u0434\u0430\u043d\u043e";
        }
    }
    
    @Override
    public boolean supports(final Class<?> type) {
        return type == Location.class;
    }
}
