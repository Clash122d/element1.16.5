// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.items;

import lombok.Generated;
import java.util.function.BiConsumer;
import java.util.Objects;
import eu.decentsoftware.holograms.api.utils.Common;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import java.util.List;
import org.bukkit.Material;

public class ItemWrapper
{
    protected Material material;
    protected String name;
    protected String skullOwner;
    protected String skullTexture;
    protected int amount;
    protected short durability;
    protected List<String> lore;
    protected Map<Enchantment, Integer> enchantments;
    protected ItemFlag[] flags;
    
    public boolean canParse() {
        return this.material != null;
    }
    
    public ItemStack parse() {
        final ItemBuilder itemBuilder = this.buildCommon();
        if (this.skullOwner != null) {
            itemBuilder.withSkullOwner(this.skullOwner);
        }
        else if (this.skullTexture != null) {
            itemBuilder.withSkullTexture(this.skullTexture);
        }
        itemBuilder.withItemFlags(this.flags);
        return itemBuilder.build();
    }
    
    public ItemStack parse(final Player player) {
        return this.parseBuilder(player).build();
    }
    
    public ItemBuilder parseBuilder(final Player player) {
        final ItemBuilder itemBuilder = this.buildCommon();
        if (this.skullOwner != null) {
            itemBuilder.withSkullOwner(this.skullOwner.equals("@") ? player.getName() : this.skullOwner);
        }
        else if (this.skullTexture != null) {
            itemBuilder.withSkullTexture(this.skullTexture);
        }
        itemBuilder.withItemFlags(this.flags);
        return itemBuilder;
    }
    
    private ItemBuilder buildCommon() {
        final ItemBuilder temp = new ItemBuilder((this.material == null) ? Material.STONE : this.material).withAmount(this.amount).withDurability(this.durability);
        if (this.name != null) {
            temp.withName(Common.colorize(this.name));
        }
        if (this.lore != null && !this.lore.isEmpty()) {
            temp.withLore(Common.colorize(this.lore));
        }
        if (this.enchantments != null && !this.enchantments.isEmpty()) {
            final Map<Enchantment, Integer> enchantments = this.enchantments;
            final ItemBuilder obj = temp;
            Objects.requireNonNull(obj);
            enchantments.forEach(obj::withEnchantment);
        }
        return temp;
    }
    
    @Generated
    public Material getMaterial() {
        return this.material;
    }
    
    @Generated
    public String getName() {
        return this.name;
    }
    
    @Generated
    public String getSkullOwner() {
        return this.skullOwner;
    }
    
    @Generated
    public String getSkullTexture() {
        return this.skullTexture;
    }
    
    @Generated
    public int getAmount() {
        return this.amount;
    }
    
    @Generated
    public short getDurability() {
        return this.durability;
    }
    
    @Generated
    public List<String> getLore() {
        return this.lore;
    }
    
    @Generated
    public Map<Enchantment, Integer> getEnchantments() {
        return this.enchantments;
    }
    
    @Generated
    public ItemFlag[] getFlags() {
        return this.flags;
    }
    
    @Generated
    public ItemWrapper(final Material material, final String name, final String skullOwner, final String skullTexture, final int amount, final short durability, final List<String> lore, final Map<Enchantment, Integer> enchantments, final ItemFlag[] flags) {
        this.material = material;
        this.name = name;
        this.skullOwner = skullOwner;
        this.skullTexture = skullTexture;
        this.amount = amount;
        this.durability = durability;
        this.lore = lore;
        this.enchantments = enchantments;
        this.flags = flags;
    }
}
