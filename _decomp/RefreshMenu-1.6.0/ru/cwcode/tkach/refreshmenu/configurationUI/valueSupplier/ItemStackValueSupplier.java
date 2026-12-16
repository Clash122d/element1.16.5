// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.configurationUI.valueSupplier;

import org.bukkit.inventory.ItemStack;
import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import org.bukkit.entity.Player;
import java.lang.reflect.Field;

public class ItemStackValueSupplier implements ValueSupplier
{
    @Override
    public void supplyValue(final Field field, final Object object, final Player player, final View view) {
        final ItemStack item = player.getInventory().getItemInMainHand();
        if (item.getType().isAir()) {
            player.sendMessage((Component)Component.text("\u0412\u043e\u0437\u044c\u043c\u0438\u0442\u0435 \u043f\u0440\u0435\u0434\u043c\u0435\u0442 \u0432 \u0440\u0443\u043a\u0443"));
            return;
        }
        try {
            field.set(object, item.clone());
            view.open(player);
        }
        catch (final Exception e) {
            player.sendMessage(e.getMessage());
        }
    }
    
    @Override
    public String getValueFancy(final Object object, final Field field) {
        try {
            return field.get(object).toString();
        }
        catch (final IllegalAccessException e) {
            return "\u041d\u0435 \u0437\u0430\u0434\u0430\u043d\u043e";
        }
    }
    
    @Override
    public boolean supports(final Class<?> type) {
        return type == ItemStack.class;
    }
}
