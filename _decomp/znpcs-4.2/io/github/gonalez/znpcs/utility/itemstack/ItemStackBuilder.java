// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.utility.itemstack;

import java.util.Arrays;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.stream.StreamSupport;
import java.util.List;
import io.github.gonalez.znpcs.utility.Utils;
import org.bukkit.Material;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;

public class ItemStackBuilder
{
    private final ItemStack itemStack;
    private final ItemMeta itemMeta;
    
    protected ItemStackBuilder(final ItemStack stack) {
        this.itemStack = stack;
        this.itemMeta = stack.getItemMeta();
    }
    
    public static ItemStackBuilder forMaterial(final Material material) {
        if (material == null || material == Material.AIR) {
            throw new IllegalStateException("can't create builder for a NULL material.");
        }
        return new ItemStackBuilder(new ItemStack(material, 1));
    }
    
    public ItemStackBuilder setName(final String name) {
        this.itemMeta.setDisplayName(Utils.toColor(name));
        return this;
    }
    
    public ItemStackBuilder setLore(final Iterable<String> lore) {
        this.itemMeta.setLore((List)StreamSupport.stream(lore.spliterator(), false).map((Function<? super String, ?>)Utils::toColor).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
        this.itemStack.setItemMeta(this.itemMeta);
        return this;
    }
    
    public ItemStackBuilder setLore(final String... lore) {
        return this.setLore(Arrays.asList(lore));
    }
    
    public ItemStackBuilder setAmount(final int amount) {
        this.itemStack.setAmount(amount);
        return this;
    }
    
    public ItemStack build() {
        this.itemStack.setItemMeta(this.itemMeta);
        return this.itemStack;
    }
}
