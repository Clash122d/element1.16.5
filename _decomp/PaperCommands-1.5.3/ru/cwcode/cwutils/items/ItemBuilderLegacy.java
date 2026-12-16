// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items;

import net.kyori.adventure.text.format.TextDecoration;
import java.util.Iterator;
import ru.cwcode.cwutils.messages.PaperMessage;
import java.util.ArrayList;
import net.kyori.adventure.text.Component;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;

public class ItemBuilderLegacy extends ItemBuilder
{
    public ItemBuilderLegacy(final Material material) {
        super(material);
    }
    
    public ItemBuilderLegacy(final ItemStack item) {
        super(item);
    }
    
    @Override
    public List<Component> description() {
        if (!this.hasDescription()) {
            return new ArrayList<Component>();
        }
        final List<Component> description = new ArrayList<Component>();
        for (final String line : this.meta.getLore()) {
            description.add(PaperMessage.getInstance(line).get());
        }
        return description;
    }
    
    @Override
    public ItemBuilder description(final List<Component> description) {
        final List<String> lore = new ArrayList<String>();
        for (final Component line : description) {
            lore.add(PaperMessage.getInstance(line).toString());
        }
        this.meta.setLore((List)lore);
        return this;
    }
    
    @Override
    public Component name() {
        if (!this.hasName()) {
            return Component.translatable(this.item.getType().getTranslationKey()).decoration(TextDecoration.ITALIC, TextDecoration.State.FALSE);
        }
        return PaperMessage.getInstance(this.meta.getDisplayName()).get();
    }
    
    @Override
    public ItemBuilder name(final Component name) {
        this.meta.setDisplayName(PaperMessage.getInstance(name).toString());
        return this;
    }
}
