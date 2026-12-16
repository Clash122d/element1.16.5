// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.modern.placeholders;

import net.kyori.adventure.text.minimessage.tag.Tag;
import ru.cwcode.cwutils.items.ItemStackUtils;
import org.bukkit.inventory.ItemStack;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import ru.cwcode.tkach.locale.placeholders.PlaceholderType;

public class ItemStackPlaceholderType implements PlaceholderType<TagResolver>
{
    @Override
    public boolean isSupports(final Object value) {
        return value instanceof ItemStack;
    }
    
    @Override
    public TagResolver convert(final String key, final Object value) {
        return (TagResolver)TagResolver.resolver(key, Tag.selfClosingInserting(ItemStackUtils.getDisplayNameWithoutBrackets((ItemStack)value)));
    }
}
