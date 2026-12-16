// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.items;

import lombok.Generated;
import java.util.Map;
import org.apache.commons.lang.Validate;
import eu.decentsoftware.holograms.libs.nbtapi.iface.ReadWriteNBT;
import eu.decentsoftware.holograms.libs.nbtapi.utils.DataFixerUtil;
import eu.decentsoftware.holograms.libs.nbtapi.iface.ReadableNBT;
import eu.decentsoftware.holograms.libs.nbtapi.NBT;
import eu.decentsoftware.holograms.api.utils.reflect.Version;
import eu.decentsoftware.holograms.api.utils.PAPI;
import eu.decentsoftware.holograms.api.utils.Log;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.SkullType;
import eu.decentsoftware.holograms.api.utils.HeadDatabaseUtils;
import org.bukkit.Bukkit;
import org.apache.commons.lang.StringUtils;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.Material;

public class HologramItem
{
    private static final String ENCHANTED_INDICATOR = "!ENCHANTED";
    private final String content;
    private String nbt;
    private String extras;
    private Material material;
    private short durability;
    private boolean enchanted;
    
    public HologramItem(final String string) {
        this.durability = 0;
        this.enchanted = false;
        this.content = string;
        this.parseContent();
    }
    
    public ItemStack parse(final Player player) {
        try {
            final ItemBuilder itemBuilder = new ItemBuilder(this.material);
            if (this.durability > 0) {
                itemBuilder.withDurability(this.durability);
            }
            if (this.material.name().contains("SKULL") || this.material.name().contains("HEAD")) {
                final String extrasFinal = this.parseExtras(player);
                if (StringUtils.isNotEmpty(extrasFinal)) {
                    if (extrasFinal.startsWith("HEADDATABASE_") && Bukkit.getPluginManager().isPluginEnabled("HeadDatabase")) {
                        final String headDatabaseId = extrasFinal.substring("HEADDATABASE_".length());
                        itemBuilder.withItemStack(HeadDatabaseUtils.getHeadItemStackById(headDatabaseId));
                    }
                    else if (extrasFinal.length() <= 16) {
                        itemBuilder.withSkullOwner(extrasFinal);
                    }
                    else {
                        itemBuilder.withSkullTexture(extrasFinal);
                    }
                    itemBuilder.withDurability((short)SkullType.PLAYER.ordinal());
                }
            }
            if (this.enchanted) {
                itemBuilder.withUnsafeEnchantment(Enchantment.DURABILITY, 1);
            }
            ItemStack itemStack = itemBuilder.toItemStack();
            if (this.nbt != null) {
                itemStack = this.applyNBT(player, itemStack);
            }
            return itemStack;
        }
        catch (final Exception e) {
            Log.warn("Error parsing item: %s", e, this.content);
            return new ItemStack(Material.STONE);
        }
    }
    
    private String parseExtras(final Player player) {
        if (this.extras == null) {
            return null;
        }
        String extrasFinal = (player == null) ? this.extras.trim() : PAPI.setPlaceholders(player, this.extras).trim();
        extrasFinal = extrasFinal.replace("{player}", (player == null) ? "" : player.getName());
        return extrasFinal;
    }
    
    private ItemStack applyNBT(final Player player, final ItemStack itemStack) {
        if (Version.afterOrEqual(Version.v1_20_R4)) {
            final ReadWriteNBT originalNBT = NBT.itemStackToNBT(itemStack);
            ReadWriteNBT modifiableNBT = NBT.itemStackToNBT(itemStack);
            modifiableNBT.getOrCreateCompound("tag").mergeCompound(NBT.parseNBT((player == null) ? this.nbt : PAPI.setPlaceholders(player, this.nbt)));
            try {
                modifiableNBT.setByte("Count", (Byte)1);
                modifiableNBT = DataFixerUtil.fixUpItemData(modifiableNBT, 3700, DataFixerUtil.getCurrentVersion());
                modifiableNBT.mergeCompound(originalNBT);
                return NBT.itemStackFromNBT(modifiableNBT);
            }
            catch (final NoSuchFieldException | IllegalAccessException ex) {
                Log.warn("Failed to apply NBT Data to Item: %s", ex, this.nbt);
                return itemStack;
            }
        }
        try {
            Bukkit.getUnsafe().modifyItemStack(itemStack, this.nbt);
        }
        catch (final Exception ex2) {
            Log.warn("Failed to apply NBT Data to Item: %s", ex2, this.nbt);
        }
        return itemStack;
    }
    
    private void parseContent() {
        String string = this.content;
        string = this.findExtras(string);
        string = this.findNBT(string);
        string = this.checkEnchanted(string);
        this.parseMaterial(string);
        if (this.material == null) {
            this.material = Material.STONE;
        }
    }
    
    private void parseMaterial(final String string) {
        String materialName;
        final String materialString = materialName = string.trim().split(" ", 2)[0];
        if (materialString.contains(":")) {
            final String[] materialStringSpl = materialString.split(":", 2);
            materialName = materialStringSpl[0];
            try {
                this.durability = Short.parseShort(materialStringSpl[1]);
            }
            catch (final Exception e) {
                this.durability = 0;
            }
        }
        this.material = DecentMaterial.parseMaterial(materialName);
    }
    
    private String checkEnchanted(String string) {
        if (string.contains("!ENCHANTED")) {
            string = string.replace("!ENCHANTED", "");
            this.enchanted = true;
        }
        return string;
    }
    
    private String findNBT(String string) {
        if (string.contains("{") && string.contains("}")) {
            final int nbtStart = string.indexOf(123);
            final int nbtEnd = string.lastIndexOf(125);
            if (nbtStart > 0 && nbtEnd > 0 && nbtEnd > nbtStart) {
                this.nbt = string.substring(nbtStart, nbtEnd + 1);
                string = string.substring(0, nbtStart) + string.substring(nbtEnd + 1);
            }
        }
        return string;
    }
    
    private String findExtras(String string) {
        if (string.contains("(") && string.contains(")")) {
            final int extrasStart = string.indexOf(40);
            final int extrasEnd = string.lastIndexOf(41);
            if (extrasStart > 0 && extrasEnd > 0 && extrasEnd > extrasStart) {
                this.extras = string.substring(extrasStart + 1, extrasEnd);
                string = string.substring(0, extrasStart) + string.substring(extrasEnd + 1);
            }
        }
        return string;
    }
    
    public static HologramItem fromItemStack(final ItemStack itemStack) {
        Validate.notNull((Object)itemStack);
        final StringBuilder stringBuilder = new StringBuilder();
        final ItemBuilder itemBuilder = new ItemBuilder(itemStack);
        final Material material = itemStack.getType();
        stringBuilder.append(material.name());
        final int durability = itemStack.getDurability();
        if (durability > 0) {
            stringBuilder.append(":").append(durability);
        }
        stringBuilder.append(" ");
        final Map<Enchantment, Integer> enchants = itemStack.getEnchantments();
        if (enchants != null && !enchants.isEmpty()) {
            stringBuilder.append("!ENCHANTED").append(" ");
        }
        if (material.name().contains("HEAD") || material.name().contains("SKULL")) {
            final String owner = itemBuilder.getSkullOwner();
            final String texture = itemBuilder.getSkullTexture();
            if (texture != null) {
                stringBuilder.append("(").append(texture).append(")");
            }
            else if (owner != null && !owner.isEmpty()) {
                stringBuilder.append("(").append(owner).append(")");
            }
        }
        final ReadWriteNBT nbtItem = NBT.itemStackToNBT(itemStack);
        int customModelData;
        if (Version.afterOrEqual(Version.v1_20_R4)) {
            customModelData = nbtItem.getOrCreateCompound("components").getInteger("minecraft:custom_model_data");
        }
        else {
            customModelData = nbtItem.getOrCreateCompound("tag").getInteger("CustomModelData");
        }
        if (customModelData > 0) {
            stringBuilder.append("{CustomModelData:").append(customModelData).append('}');
        }
        return new HologramItem(stringBuilder.toString());
    }
    
    public static ItemStack parseItemStack(String string, final Player player) {
        string = PAPI.setPlaceholders(player, string);
        return new HologramItem(string).parse(player);
    }
    
    @Generated
    public String getContent() {
        return this.content;
    }
    
    @Generated
    public String getNbt() {
        return this.nbt;
    }
    
    @Generated
    public String getExtras() {
        return this.extras;
    }
    
    @Generated
    public Material getMaterial() {
        return this.material;
    }
    
    @Generated
    public short getDurability() {
        return this.durability;
    }
    
    @Generated
    public boolean isEnchanted() {
        return this.enchanted;
    }
    
    @Generated
    public void setNbt(final String nbt) {
        this.nbt = nbt;
    }
    
    @Generated
    public void setExtras(final String extras) {
        this.extras = extras;
    }
    
    @Generated
    public void setMaterial(final Material material) {
        this.material = material;
    }
    
    @Generated
    public void setDurability(final short durability) {
        this.durability = durability;
    }
    
    @Generated
    public void setEnchanted(final boolean enchanted) {
        this.enchanted = enchanted;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof HologramItem)) {
            return false;
        }
        final HologramItem other = (HologramItem)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getDurability() != other.getDurability()) {
            return false;
        }
        if (this.isEnchanted() != other.isEnchanted()) {
            return false;
        }
        final Object this$content = this.getContent();
        final Object other$content = other.getContent();
        Label_0091: {
            if (this$content == null) {
                if (other$content == null) {
                    break Label_0091;
                }
            }
            else if (this$content.equals(other$content)) {
                break Label_0091;
            }
            return false;
        }
        final Object this$nbt = this.getNbt();
        final Object other$nbt = other.getNbt();
        Label_0128: {
            if (this$nbt == null) {
                if (other$nbt == null) {
                    break Label_0128;
                }
            }
            else if (this$nbt.equals(other$nbt)) {
                break Label_0128;
            }
            return false;
        }
        final Object this$extras = this.getExtras();
        final Object other$extras = other.getExtras();
        Label_0165: {
            if (this$extras == null) {
                if (other$extras == null) {
                    break Label_0165;
                }
            }
            else if (this$extras.equals(other$extras)) {
                break Label_0165;
            }
            return false;
        }
        final Object this$material = this.getMaterial();
        final Object other$material = other.getMaterial();
        if (this$material == null) {
            if (other$material == null) {
                return true;
            }
        }
        else if (this$material.equals(other$material)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof HologramItem;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getDurability();
        result = result * 59 + (this.isEnchanted() ? 79 : 97);
        final Object $content = this.getContent();
        result = result * 59 + (($content == null) ? 43 : $content.hashCode());
        final Object $nbt = this.getNbt();
        result = result * 59 + (($nbt == null) ? 43 : $nbt.hashCode());
        final Object $extras = this.getExtras();
        result = result * 59 + (($extras == null) ? 43 : $extras.hashCode());
        final Object $material = this.getMaterial();
        result = result * 59 + (($material == null) ? 43 : $material.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "HologramItem(content=" + this.getContent() + ", nbt=" + this.getNbt() + ", extras=" + this.getExtras() + ", material=" + this.getMaterial() + ", durability=" + this.getDurability() + ", enchanted=" + this.isEnchanted() + ")";
    }
    
    @Generated
    public HologramItem(final String content, final String nbt, final String extras, final Material material, final short durability, final boolean enchanted) {
        this.durability = 0;
        this.enchanted = false;
        this.content = content;
        this.nbt = nbt;
        this.extras = extras;
        this.material = material;
        this.durability = durability;
        this.enchanted = enchanted;
    }
}
