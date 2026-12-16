// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.items;

import lombok.Generated;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.Color;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.persistence.PersistentDataContainer;
import java.util.UUID;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.attribute.AttributeModifier;
import org.bukkit.attribute.Attribute;
import java.util.List;
import org.bukkit.Material;
import lombok.NonNull;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;

public class ItemStackBuilder
{
    private final ItemStack itemStack;
    private final ItemMeta itemMeta;
    
    private ItemStackBuilder(@NonNull final ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        this.itemStack = itemStack;
        this.itemMeta = itemStack.getItemMeta();
    }
    
    @NonNull
    public static ItemStackBuilder of(@NonNull final Material material) {
        if (material == null) {
            throw new NullPointerException("material is marked non-null but is null");
        }
        final ItemStack itemStack = new ItemStack(material);
        return new ItemStackBuilder(itemStack);
    }
    
    @NonNull
    public static ItemStackBuilder of(@NonNull final Material material, final int amount) {
        if (material == null) {
            throw new NullPointerException("material is marked non-null but is null");
        }
        final ItemStack itemStack = new ItemStack(material, Math.min(amount, 64));
        return new ItemStackBuilder(itemStack);
    }
    
    @NonNull
    public static ItemStackBuilder of(@NonNull final ItemStack itemStack) {
        if (itemStack == null) {
            throw new NullPointerException("itemStack is marked non-null but is null");
        }
        return new ItemStackBuilder(itemStack);
    }
    
    @NonNull
    public static ItemStackBuilder air() {
        final ItemStack itemStack = new ItemStack(Material.AIR, 1);
        return new ItemStackBuilder(itemStack);
    }
    
    public boolean equalsMaterial(final Material material) {
        return this.itemStack.getType().equals((Object)material);
    }
    
    public boolean equalsMaterial(final Material... materials) {
        for (final Material material : materials) {
            if (this.itemStack.getType().equals((Object)material)) {
                return true;
            }
        }
        return false;
    }
    
    public boolean materialNameContainsString(final String string) {
        return this.itemStack.getType().name().toUpperCase().contains(string.toUpperCase());
    }
    
    @NonNull
    public ItemStackBuilder amount(final int amount) {
        this.itemStack.setAmount(Math.min(amount, 64));
        return this;
    }
    
    @NonNull
    public ItemStackBuilder material(@NonNull final Material material) {
        if (material == null) {
            throw new NullPointerException("material is marked non-null but is null");
        }
        this.itemStack.setType(material);
        return this;
    }
    
    @NonNull
    public ItemStackBuilder lore(final String string) {
        this.itemMeta.setLore((List)List.of(string));
        return this;
    }
    
    @NonNull
    public ItemStackBuilder lore(final List<String> strings) {
        this.itemMeta.setLore((List)strings);
        return this;
    }
    
    @NonNull
    public ItemStackBuilder displayName(final String string) {
        this.itemMeta.setDisplayName(string);
        return this;
    }
    
    @NonNull
    public ItemStackBuilder unbreakable(final boolean unbreakable) {
        this.itemMeta.setUnbreakable(unbreakable);
        return this;
    }
    
    @NonNull
    public ItemStackBuilder customModelData(final int customModelData) {
        if (customModelData == 0) {
            return this;
        }
        this.itemMeta.setCustomModelData(Integer.valueOf(customModelData));
        return this;
    }
    
    @NonNull
    public ItemStackBuilder localizedName(final String localizedName) {
        this.itemMeta.setLocalizedName(localizedName);
        return this;
    }
    
    @NonNull
    public ItemStackBuilder attributeModifier(@NonNull final Attribute attribute, @NonNull final AttributeModifier attributeModifier) {
        if (attribute == null) {
            throw new NullPointerException("attribute is marked non-null but is null");
        }
        if (attributeModifier == null) {
            throw new NullPointerException("attributeModifier is marked non-null but is null");
        }
        this.itemMeta.addAttributeModifier(attribute, attributeModifier);
        return this;
    }
    
    @NonNull
    public ItemStackBuilder removeAttributeModifier(@NonNull final Attribute attribute, @NonNull final AttributeModifier attributeModifier) {
        if (attribute == null) {
            throw new NullPointerException("attribute is marked non-null but is null");
        }
        if (attributeModifier == null) {
            throw new NullPointerException("attributeModifier is marked non-null but is null");
        }
        this.itemMeta.removeAttributeModifier(attribute, attributeModifier);
        return this;
    }
    
    @NonNull
    public ItemStackBuilder removeAttributeModifier(@NonNull final Attribute attribute) {
        if (attribute == null) {
            throw new NullPointerException("attribute is marked non-null but is null");
        }
        this.itemMeta.removeAttributeModifier(attribute);
        return this;
    }
    
    @NonNull
    public ItemStackBuilder removeAttributeModifier(@NonNull final EquipmentSlot equipmentSlot) {
        if (equipmentSlot == null) {
            throw new NullPointerException("equipmentSlot is marked non-null but is null");
        }
        this.itemMeta.removeAttributeModifier(equipmentSlot);
        return this;
    }
    
    @NonNull
    public ItemStackBuilder itemFlags(@NonNull final ItemFlag... itemFlags) {
        if (itemFlags == null) {
            throw new NullPointerException("itemFlags is marked non-null but is null");
        }
        this.itemMeta.addItemFlags(itemFlags);
        return this;
    }
    
    @NonNull
    public ItemStackBuilder removeItemFlags(@NonNull final ItemFlag... itemFlags) {
        if (itemFlags == null) {
            throw new NullPointerException("itemFlags is marked non-null but is null");
        }
        this.itemMeta.removeItemFlags(itemFlags);
        return this;
    }
    
    @NonNull
    public ItemStackBuilder unStackable(final boolean unStackable) {
        if (!unStackable) {
            return this;
        }
        final PersistentDataContainer pdc = this.itemMeta.getPersistentDataContainer();
        pdc.set(UnStackableItem.getNamespaceKey(), PersistentDataType.STRING, (Object)String.valueOf(UUID.randomUUID()));
        return this;
    }
    
    @NonNull
    public ItemStackBuilder enchant(@NonNull final Enchantment enchantment, final int level) {
        if (enchantment == null) {
            throw new NullPointerException("enchantment is marked non-null but is null");
        }
        this.itemMeta.addEnchant(enchantment, level, true);
        return this;
    }
    
    @NonNull
    public ItemStackBuilder removeEnchant(@NonNull final Enchantment enchantment) {
        if (enchantment == null) {
            throw new NullPointerException("enchantment is marked non-null but is null");
        }
        this.itemMeta.removeEnchant(enchantment);
        return this;
    }
    
    @NonNull
    public ItemStackBuilder fakeEnchantment(final boolean yes) {
        if (yes) {
            this.itemMeta.addEnchant(Enchantment.LUCK, 0, true);
            this.itemMeta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        }
        else {
            this.itemMeta.removeEnchant(Enchantment.LUCK);
            this.itemMeta.removeItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        }
        return this;
    }
    
    @NonNull
    public ItemStack build(final int red, final int green, final int blue) {
        this.itemStack.setItemMeta(this.itemMeta);
        if (this.itemStack.getType().name().toUpperCase().contains("LEATHER")) {
            final LeatherArmorMeta colorItemMeta = (LeatherArmorMeta)this.itemStack.getItemMeta();
            if (colorItemMeta == null) {
                return this.build();
            }
            colorItemMeta.setColor(Color.fromRGB(red, green, blue));
            this.itemStack.setItemMeta((ItemMeta)colorItemMeta);
            return this.itemStack;
        }
        else {
            if (!this.itemStack.getType().name().toUpperCase().contains("POTION") && !this.itemStack.getType().equals((Object)Material.TIPPED_ARROW)) {
                return this.build();
            }
            final PotionMeta potionMeta = (PotionMeta)this.itemStack.getItemMeta();
            if (potionMeta == null) {
                return this.build();
            }
            potionMeta.setColor(Color.fromRGB(red, green, blue));
            this.itemStack.setItemMeta((ItemMeta)potionMeta);
            return this.itemStack;
        }
    }
    
    @NonNull
    public ItemStack build() {
        this.itemStack.setItemMeta(this.itemMeta);
        return this.itemStack;
    }
    
    @Generated
    public ItemStack getItemStack() {
        return this.itemStack;
    }
    
    @Generated
    public ItemMeta getItemMeta() {
        return this.itemMeta;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ItemStackBuilder)) {
            return false;
        }
        final ItemStackBuilder other = (ItemStackBuilder)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$itemStack = this.getItemStack();
        final Object other$itemStack = other.getItemStack();
        Label_0065: {
            if (this$itemStack == null) {
                if (other$itemStack == null) {
                    break Label_0065;
                }
            }
            else if (this$itemStack.equals(other$itemStack)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$itemMeta = this.getItemMeta();
        final Object other$itemMeta = other.getItemMeta();
        if (this$itemMeta == null) {
            if (other$itemMeta == null) {
                return true;
            }
        }
        else if (this$itemMeta.equals(other$itemMeta)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof ItemStackBuilder;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $itemStack = this.getItemStack();
        result = result * 59 + (($itemStack == null) ? 43 : $itemStack.hashCode());
        final Object $itemMeta = this.getItemMeta();
        result = result * 59 + (($itemMeta == null) ? 43 : $itemMeta.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "ItemStackBuilder(itemStack=" + String.valueOf(this.getItemStack()) + ", itemMeta=" + String.valueOf(this.getItemMeta());
    }
}
