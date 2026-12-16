// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.configurationUI.valueSupplier;

import ru.cwcode.tkach.refreshmenu.configurationUI.type.TypeMapper;
import java.util.List;
import java.util.Collections;
import net.kyori.adventure.text.Component;
import ru.cwcode.cwutils.items.ItemBuilderFactory;
import org.bukkit.Material;
import org.bukkit.plugin.Plugin;
import ru.cwcode.tkach.refreshmenu.RefreshMenu;
import lib.anvilgui.AnvilGUI;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import org.bukkit.entity.Player;
import java.lang.reflect.Field;

public class AnvilValueSupplier implements ValueSupplier
{
    @Override
    public void supplyValue(final Field field, final Object object, final Player player, final View view) {
        new AnvilGUI.Builder().plugin((Plugin)RefreshMenu.plugin).title("\u0412\u0432\u0435\u0434\u0438\u0442\u0435 \u043d\u043e\u0432\u043e\u0435 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435").text(getMapper(field).getValue(object, field)).itemOutput(ItemBuilderFactory.of(Material.GREEN_BANNER).name((Component)Component.text("\u0421\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c")).build()).onClick((slot, stateSnapshot) -> {
            if (slot == 2 && !this.setValue(field, object, stateSnapshot.getText(), player)) {
                return Collections.EMPTY_LIST;
            }
            else {
                return List.of(AnvilGUI.ResponseAction.close(), AnvilGUI.ResponseAction.run(() -> view.open(player)));
            }
        }).open(player);
    }
    
    private static TypeMapper getMapper(final Field field) {
        return TypeMapper.registry.getMapper(field.getType());
    }
    
    @Override
    public String getValueFancy(final Object object, final Field field) {
        return getMapper(field).getValueFancy(object, field);
    }
    
    @Override
    public boolean supports(final Class<?> type) {
        return TypeMapper.registry.hasMapper(type);
    }
    
    public boolean setValue(final Field field, final Object object, final String value, final Player player) {
        final TypeMapper.SetValueResult setValueResult = getMapper(field).setValue(object, field, value);
        if (setValueResult.hasMessage()) {
            player.sendMessage(setValueResult.getMessage());
        }
        return setValueResult.isOK();
    }
}
