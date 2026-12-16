// 
// Decompiled by Procyon v0.6.0
// 

package me.element.customdeathmessages.other;

import org.apache.commons.lang.WordUtils;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.TextComponent;
import java.lang.reflect.Method;
import org.bukkit.inventory.ItemStack;

public class JsonChat
{
    private static String convertItemStackToJson(final ItemStack itemStack) {
        final Class<?> craftItemStackClazz = ReflectionUtil.getOBCClass("inventory.CraftItemStack");
        final Method asNMSCopyMethod = ReflectionUtil.getMethod(craftItemStackClazz, "asNMSCopy", ItemStack.class);
        final Class<?> nmsItemStackClazz = ReflectionUtil.getNMSClass("ItemStack");
        final Class<?> nbtTagCompoundClazz = ReflectionUtil.getNMSClass("NBTTagCompound");
        final Method saveNmsItemStackMethod = ReflectionUtil.getMethod(nmsItemStackClazz, "save", nbtTagCompoundClazz);
        Object itemAsJsonObject = null;
        try {
            final Object nmsNbtTagCompoundObj = nbtTagCompoundClazz.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
            final Object nmsItemStackObj = asNMSCopyMethod.invoke(null, itemStack);
            itemAsJsonObject = saveNmsItemStackMethod.invoke(nmsItemStackObj, nmsNbtTagCompoundObj);
        }
        catch (final Throwable t) {}
        return itemAsJsonObject.toString();
    }
    
    public TextComponent getTextComponent(final String message, final ItemStack item, final String replace) {
        final String itemJson = convertItemStackToJson(item);
        final BaseComponent[] hoverEventComponents = { (BaseComponent)new TextComponent(itemJson) };
        final HoverEvent event = new HoverEvent(HoverEvent.Action.SHOW_ITEM, hoverEventComponents);
        final TextComponent component = new TextComponent(item.getItemMeta().hasDisplayName() ? item.getItemMeta().getDisplayName() : WordUtils.capitalize(item.getType().name().replaceAll("_", " ").toLowerCase()));
        component.setHoverEvent(event);
        final TextComponent returnValue = new TextComponent();
        for (final String split : message.split("%")) {
            if (split.equalsIgnoreCase(replace)) {
                returnValue.addExtra((BaseComponent)component);
            }
            else {
                returnValue.addExtra((BaseComponent)new TextComponent(split));
            }
        }
        return returnValue;
    }
}
