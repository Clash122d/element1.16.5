// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Items;

import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.Enchants.CMIEnchantment;
import java.util.HashSet;
import java.util.Set;
import org.bukkit.inventory.ShapedRecipe;
import org.bukkit.inventory.RecipeChoice;
import org.bukkit.inventory.ShapelessRecipe;
import net.Zrips.CMILib.Recipes.CMIRecipe;
import net.Zrips.CMILib.Recipes.CMIRecipeIngredient;
import net.Zrips.CMILib.Colors.CMIColors;
import org.bukkit.Bukkit;
import org.bukkit.inventory.Recipe;
import org.bukkit.block.CreatureSpawner;
import org.bukkit.inventory.meta.BlockStateMeta;
import org.bukkit.entity.EntityType;
import org.bukkit.potion.PotionData;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.inventory.meta.PotionMeta;
import net.Zrips.CMILib.Entities.CMIEntity;
import net.Zrips.CMILib.Version.Version;
import java.util.Map;
import java.util.HashMap;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.enchantments.Enchantment;
import java.util.Iterator;
import java.util.ArrayList;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.Zrips.CMILib.CMILib;
import net.Zrips.CMILib.Attributes.Attribute;
import java.util.List;
import net.Zrips.CMILib.NBT.CMINBT;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import net.Zrips.CMILib.Entities.CMIEntityType;
import org.bukkit.Material;

public class CMIItemStack
{
    @Deprecated
    private int id;
    @Deprecated
    private short data;
    private short durability;
    private int amount;
    private String bukkitName;
    private String mojangName;
    private CMIMaterial cmiMaterial;
    private Material material;
    private CMIEntityType entityType;
    private ItemStack item;
    
    public CMIItemStack(final Material material) {
        this.id = 0;
        this.data = 0;
        this.durability = 0;
        this.amount = 0;
        this.bukkitName = null;
        this.mojangName = null;
        this.cmiMaterial = null;
        this.material = null;
        this.entityType = null;
        this.material = material;
        this.cmiMaterial = CMIMaterial.get(material);
    }
    
    public CMIItemStack(final CMIMaterial cmiMaterial) {
        this.id = 0;
        this.data = 0;
        this.durability = 0;
        this.amount = 0;
        this.bukkitName = null;
        this.mojangName = null;
        this.cmiMaterial = null;
        this.material = null;
        this.entityType = null;
        this.cmiMaterial = cmiMaterial;
        if (cmiMaterial != null) {
            this.material = cmiMaterial.getMaterial();
        }
    }
    
    public CMIItemStack(final ItemStack item) {
        this.id = 0;
        this.data = 0;
        this.durability = 0;
        this.amount = 0;
        this.bukkitName = null;
        this.mojangName = null;
        this.cmiMaterial = null;
        this.material = null;
        this.entityType = null;
        this.setItemStack(item);
    }
    
    public CMIItemStack clone() {
        final CMIItemStack cm = new CMIItemStack(this.material);
        cm.entityType = this.entityType;
        cm.setId(this.id);
        cm.setData(this.data);
        cm.setAmount(this.amount);
        cm.setDurability(this.durability);
        cm.setBukkitName(this.bukkitName);
        cm.setMojangName(this.mojangName);
        cm.setCMIMaterial(this.cmiMaterial);
        cm.setMaterial(this.material);
        cm.setItemStack((this.item != null) ? this.item.clone() : null);
        return cm;
    }
    
    @Deprecated
    public int getId() {
        return this.id;
    }
    
    @Deprecated
    public void setId(final Integer id) {
        this.id = id;
    }
    
    @Deprecated
    public short getData() {
        return this.data;
    }
    
    public boolean isTool() {
        return this.getMaxDurability() > 0;
    }
    
    public boolean isArmor() {
        return (this.getCMIType() != null && this.getCMIType().isArmor()) || CMIMaterial.isArmor(this.getType());
    }
    
    public short getDurability() {
        return this.getItemStack().getDurability();
    }
    
    public short getMaxDurability() {
        return this.material.getMaxDurability();
    }
    
    public void setData(final short data) {
        this.data = data;
        if (this.getCMIType() != null) {
            ItemMeta meta = null;
            if (this.item != null && this.item.hasItemMeta()) {
                meta = this.item.getItemMeta();
            }
            this.item = null;
            if (meta != null && this.getItemStack() != null) {
                this.getItemStack().setItemMeta(meta);
            }
        }
    }
    
    public CMIItemStack setUnbreakable(final Boolean state) {
        if (state == null) {
            return this;
        }
        this.item = (ItemStack)new CMINBT(this.getItemStack()).setByte("Unbreakable", (byte)(((boolean)state) ? 1 : 0));
        return this;
    }
    
    public CMIItemStack addAttributes(final List<Attribute> attList) {
        if (attList == null || attList.isEmpty()) {
            return this;
        }
        this.item = CMILib.getInstance().getReflectionManager().addAttributes(attList, this.getItemStack());
        return this;
    }
    
    public CMIItemStack setTag(final String tag) {
        if (tag == null || tag.isEmpty()) {
            return this;
        }
        this.item = CMINBT.modifyItemStack(this.getItemStack(), tag);
        return this;
    }
    
    public CMIItemStack setDisplayName(final String name) {
        final ItemMeta meta = this.getItemStack().getItemMeta();
        if (meta != null) {
            if (name == null) {
                meta.setDisplayName((String)null);
            }
            else {
                meta.setDisplayName(CMIChatColor.translate(name));
            }
        }
        this.getItemStack().setItemMeta(meta);
        return this;
    }
    
    public String getDisplayName() {
        final ItemMeta meta = this.getItemStack().getItemMeta();
        return (meta == null || meta.getDisplayName() == null || meta.getDisplayName().isEmpty()) ? this.getRealName() : meta.getDisplayName();
    }
    
    public CMIItemStack addLore(final String string) {
        if (string == null) {
            return this;
        }
        final ItemMeta meta = this.getItemStack().getItemMeta();
        List<String> lore = meta.getLore();
        if (lore == null) {
            lore = new ArrayList<String>();
        }
        lore.add(CMIChatColor.translate(string));
        meta.setLore((List)lore);
        this.getItemStack().setItemMeta(meta);
        return this;
    }
    
    public CMIItemStack clearLore() {
        final ItemMeta meta = this.getItemStack().getItemMeta();
        if (meta != null) {
            final List<String> t = new ArrayList<String>();
            meta.setLore((List)t);
            this.getItemStack().setItemMeta(meta);
        }
        return this;
    }
    
    public CMIItemStack setLore(final List<String> lore) {
        if (lore == null || lore.isEmpty()) {
            return this;
        }
        final ItemMeta meta = this.getItemStack().getItemMeta();
        final List<String> t = new ArrayList<String>();
        for (final String one : lore) {
            t.add(CMIChatColor.translate(one));
        }
        meta.setLore((List)t);
        this.getItemStack().setItemMeta(meta);
        return this;
    }
    
    public CMIItemStack addEnchant(final Enchantment enchant, final Integer level) {
        if (enchant == null) {
            return this;
        }
        if (this.getItemStack().getItemMeta() instanceof EnchantmentStorageMeta) {
            final EnchantmentStorageMeta meta = (EnchantmentStorageMeta)this.getItemStack().getItemMeta();
            meta.addStoredEnchant(enchant, (int)level, true);
            this.getItemStack().setItemMeta((ItemMeta)meta);
        }
        else {
            final ItemMeta meta2 = this.getItemStack().getItemMeta();
            meta2.addEnchant(enchant, (int)level, true);
            this.getItemStack().setItemMeta(meta2);
        }
        return this;
    }
    
    public CMIItemStack addEnchant(final HashMap<Enchantment, Integer> enchants) {
        if (enchants == null || enchants.isEmpty()) {
            return this;
        }
        for (final Map.Entry<Enchantment, Integer> oneEnch : enchants.entrySet()) {
            this.addEnchant(oneEnch.getKey(), oneEnch.getValue());
        }
        return this;
    }
    
    public CMIItemStack clearEnchants() {
        final ItemMeta meta = this.getItemStack().getItemMeta();
        meta.getEnchants().clear();
        this.getItemStack().setItemMeta(meta);
        return this;
    }
    
    public List<String> getLore() {
        final ItemMeta meta = this.getItemStack().getItemMeta();
        if (meta != null) {
            List<String> lore = meta.getLore();
            if (lore == null) {
                lore = new ArrayList<String>();
                meta.setLore((List)lore);
            }
            return (meta.getLore() == null) ? new ArrayList<String>() : meta.getLore();
        }
        return new ArrayList<String>();
    }
    
    public String getRealName() {
        return (this.getCMIType() == null || this.getCMIType() == CMIMaterial.NONE) ? this.getType().name() : ((this.getCMIType().getTranslatedName() != null) ? this.getCMIType().getTranslatedName() : this.getCMIType().getName());
    }
    
    public String getBukkitName() {
        return (this.bukkitName == null || this.bukkitName.isEmpty()) ? null : this.bukkitName;
    }
    
    public void setBukkitName(final String bukkitName) {
        this.bukkitName = bukkitName;
    }
    
    public String getMojangName() {
        return (this.mojangName == null || this.mojangName.isEmpty()) ? this.getCMIType().getMaterial().name() : this.mojangName;
    }
    
    public void setMojangName(final String mojangName) {
        if (mojangName != null) {
            this.mojangName = mojangName.replace("minecraft:", "");
        }
    }
    
    public Material getType() {
        if (this.material == null && this.cmiMaterial != null) {
            return this.cmiMaterial.getMaterial();
        }
        return this.material;
    }
    
    public CMIMaterial getCMIType() {
        return (this.cmiMaterial == null) ? CMIMaterial.get(this.material) : this.cmiMaterial;
    }
    
    @Deprecated
    public Material getMaterial() {
        return this.getType();
    }
    
    public void setMaterial(final Material material) {
        this.cmiMaterial = CMIMaterial.get(material);
        this.material = material;
    }
    
    public void setCMIMaterial(final CMIMaterial material) {
        this.cmiMaterial = material;
        this.material = ((material == null) ? null : material.getMaterial());
    }
    
    private void setEnt() {
        if (this.cmiMaterial.isMonsterEgg()) {
            if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                (this.item = ((this.item == null) ? new ItemStack(this.getType()) : this.item)).setAmount(this.getAmount());
            }
            else {
                this.item = ((this.item == null) ? new ItemStack(this.getType(), (this.amount == 0) ? 1 : this.amount, (short)((this.data == 0) ? 90 : this.data)) : this.item);
            }
            if (this.getEntityType() != null) {
                this.item = CMILib.getInstance().getReflectionManager().setEggType(this.item, this.getEntityType());
            }
            else {
                final CMIEntityType type = CMIEntityType.getById(this.data);
                if (type != null && !Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                    this.item = CMILib.getInstance().getReflectionManager().setEggType(this.item, type.getType());
                }
            }
        }
        else if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            (this.item = ((this.item == null) ? new ItemStack(this.getType()) : this.item)).setAmount(this.getAmount());
            if (this.getType().equals((Object)CMIMaterial.SPAWNER.getMaterial())) {
                if (this.getEntityType() != null) {
                    this.item = CMIEntity.setEntityType(this.item, this.getEntityType());
                }
                else if (Version.isCurrentEqualOrLower(Version.v1_19_R2)) {
                    this.item = CMIEntity.setEntityType(this.item, CMIEntityType.getById((this.data == 0) ? 90 : this.data).getType());
                }
            }
        }
        else {
            this.item = new ItemStack(this.getType(), (this.amount == 0) ? 1 : this.amount, this.data);
        }
    }
    
    public ItemStack getItemStack() {
        if (this.item == null) {
            try {
                if (!this.getType().isItem()) {
                    return null;
                }
            }
            catch (final Throwable t) {}
            this.setEnt();
            if (this.item == null) {
                return null;
            }
            if (this.getCMIType().isPotion() || this.item.getType().name().contains("SPLASH_POTION") || this.item.getType().name().contains("TIPPED_ARROW")) {
                PotionMeta potion = (PotionMeta)this.item.getItemMeta();
                final PotionEffectType effect = PotionEffectType.getById((int)this.data);
                if (effect != null) {
                    potion.addCustomEffect(new PotionEffect(effect, 60, 0), true);
                }
                this.item.setItemMeta((ItemMeta)potion);
                this.item.setDurability((short)0);
                potion = (PotionMeta)this.item.getItemMeta();
                potion.setDisplayName(this.getRealName());
                this.item.setItemMeta((ItemMeta)potion);
            }
            this.applyEntityType();
            if (this.durability > 0) {
                if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
                    final Damageable damage = (Damageable)this.item.getItemMeta();
                    damage.setDamage(this.item.getType().getMaxDurability() - this.durability);
                }
                else {
                    this.item.setDurability(this.durability);
                }
            }
        }
        return this.item;
    }
    
    private void applyEntityType() {
        if (!CMIMaterial.SPAWNER.equals(this.getCMIType())) {
            return;
        }
        if (this.data == 0) {
            this.data = 90;
        }
        CMIEntityType type = this.entityType;
        if (type == null && Version.isCurrentEqualOrLower(Version.v1_19_R2)) {
            type = CMIEntityType.getById(this.data);
        }
        if (type != null) {
            this.item = CMIEntity.setEntityType(this.getItemStack(), type.getType());
        }
    }
    
    public CMIItemStack setItemStack(final ItemStack item) {
        this.item = item;
        if (item != null) {
            this.amount = item.getAmount();
            this.material = item.getType();
            this.cmiMaterial = CMIMaterial.get(item);
            if (Version.isCurrentEqualOrLower(Version.v1_13_R2)) {
                this.id = item.getType().getId();
                if (this.getType().isBlock() || this.getType().isSolid()) {
                    this.data = item.getData().getData();
                }
                if (item.getType().getMaxDurability() - item.getDurability() < 0) {
                    this.data = item.getData().getData();
                }
            }
            else if (this.cmiMaterial != null) {
                this.id = this.cmiMaterial.getId();
            }
            if (item.getType().getMaxDurability() > 15) {
                this.data = 0;
            }
            if (CMIMaterial.isMonsterEgg(item.getType())) {
                this.entityType = CMIEntityType.getByType(CMILib.getInstance().getReflectionManager().getEggType(item));
            }
            if (item.getType() == Material.POTION || item.getType().name().contains("SPLASH_POTION") || item.getType().name().contains("TIPPED_ARROW")) {
                final PotionMeta potion = (PotionMeta)item.getItemMeta();
                try {
                    if (potion != null && potion.getBasePotionData() != null && potion.getBasePotionData().getType() != null && potion.getBasePotionData().getType().getEffectType() != null) {
                        this.data = (short)potion.getBasePotionData().getType().getEffectType().getId();
                    }
                }
                catch (final NoSuchMethodError noSuchMethodError) {}
            }
        }
        return this;
    }
    
    public int getAmount() {
        return (this.amount <= 0) ? 1 : this.amount;
    }
    
    public void setAmount(final int amount) {
        this.amount = amount;
        if (this.item != null) {
            this.item.setAmount((this.amount == 0) ? this.item.getAmount() : this.amount);
        }
    }
    
    public boolean isSimilar(final ItemStack item) {
        return this.isSimilar(CMILib.getInstance().getItemManager().getItem(item));
    }
    
    public boolean isSimilar(final CMIItemStack item) {
        if (item == null) {
            return false;
        }
        try {
            if ((item.getCMIType().isPotion() || item.getCMIType().equals(CMIMaterial.TIPPED_ARROW)) && (this.getCMIType().isPotion() || this.getCMIType().equals(CMIMaterial.TIPPED_ARROW)) && this.getType().equals((Object)item.getType())) {
                final PotionMeta potion = (PotionMeta)item.getItemStack().getItemMeta();
                final PotionMeta potion2 = (PotionMeta)this.getItemStack().getItemMeta();
                try {
                    if (potion != null && potion.getBasePotionData() != null) {
                        final PotionData base1 = potion.getBasePotionData();
                        if (base1.getType() != null && potion2 != null && potion2.getBasePotionData() != null) {
                            final PotionData base2 = potion2.getBasePotionData();
                            if (base2.getType() != null && base1.getType().equals((Object)base2.getType()) && base1.isExtended() == base2.isExtended() && base1.isUpgraded() == base2.isUpgraded()) {
                                return true;
                            }
                        }
                    }
                    return false;
                }
                catch (final NoSuchMethodError noSuchMethodError) {}
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        try {
            if (this.getItemStack().getItemMeta() instanceof EnchantmentStorageMeta && item.getItemStack().getItemMeta() instanceof EnchantmentStorageMeta) {
                final EnchantmentStorageMeta meta1 = (EnchantmentStorageMeta)this.getItemStack().getItemMeta();
                final EnchantmentStorageMeta meta2 = (EnchantmentStorageMeta)item.getItemStack().getItemMeta();
                for (final Map.Entry<Enchantment, Integer> one : meta1.getEnchants().entrySet()) {
                    if (!meta2.getEnchants().containsKey(one.getKey()) || meta2.getEnchants().get(one.getKey()) != one.getValue()) {
                        return false;
                    }
                }
                for (final Map.Entry<Enchantment, Integer> one : meta1.getStoredEnchants().entrySet()) {
                    if (!meta2.getStoredEnchants().containsKey(one.getKey()) || meta2.getStoredEnchants().get(one.getKey()) != one.getValue()) {
                        return false;
                    }
                }
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        if ((item.getCMIType() == CMIMaterial.SPAWNER || item.getCMIType().isMonsterEgg()) && (this.getCMIType() == CMIMaterial.SPAWNER || this.getCMIType().isMonsterEgg())) {
            return this.cmiMaterial == item.cmiMaterial && this.getEntityType() == item.getEntityType();
        }
        if (item.getCMIType() == CMIMaterial.PLAYER_HEAD && this.getCMIType() == CMIMaterial.PLAYER_HEAD) {
            try {
                String base3 = null;
                try {
                    final CMINBT nbt = new CMINBT(this.getItemStack());
                    final List<String> ls = nbt.getList("SkullOwner.Properties.textures");
                    if (ls != null) {
                        base3 = ls.get(0);
                    }
                }
                catch (final Throwable t) {}
                String base4 = null;
                try {
                    final CMINBT nbt2 = new CMINBT(item.getItemStack());
                    final List<String> ls2 = nbt2.getList("SkullOwner.Properties.textures");
                    if (ls2 != null) {
                        base4 = ls2.get(0);
                    }
                }
                catch (final Throwable t2) {}
                if ((base3 != null && base4 == null) || (base3 == null && base4 != null) || (base3 != null && base4 != null && !base3.equals(base4))) {
                    final SkullMeta skullMeta = (SkullMeta)item.getItemStack().getItemMeta();
                    final SkullMeta skullMeta2 = (SkullMeta)this.getItemStack().getItemMeta();
                    return (skullMeta.getOwner() == null || skullMeta2.getOwner() != null) && (skullMeta.getOwner() != null || skullMeta2.getOwner() == null) && (skullMeta.getOwner() != null && skullMeta2.getOwner() != null && !skullMeta.getOwner().equals(skullMeta2.getOwner())) && false;
                }
            }
            catch (final Throwable e2) {
                e2.printStackTrace();
            }
        }
        if (Version.isCurrentEqualOrHigher(Version.v1_13_R1)) {
            return this.cmiMaterial == item.cmiMaterial;
        }
        return this.cmiMaterial == item.cmiMaterial && this.getData() == item.getData();
    }
    
    public EntityType getEntityType() {
        if (this.getItemStack() == null) {
            return null;
        }
        if (this.entityType != null) {
            return this.entityType.getType();
        }
        final ItemStack is = this.getItemStack().clone();
        if (Version.isCurrentEqualOrHigher(Version.v1_8_R1) && is.getItemMeta() instanceof BlockStateMeta) {
            if (Version.isCurrentEqualOrHigher(Version.v1_19_R3)) {
                final CMINBT nbt = new CMINBT(is);
                if (!nbt.hasNBT("BlockEntityTag")) {
                    return null;
                }
            }
            final BlockStateMeta bsm = (BlockStateMeta)is.getItemMeta();
            if (bsm.getBlockState() instanceof CreatureSpawner) {
                final CreatureSpawner bs = (CreatureSpawner)bsm.getBlockState();
                try {
                    return bs.getSpawnedType();
                }
                catch (final Throwable e) {
                    e.printStackTrace();
                }
            }
        }
        if (CMIMaterial.isMonsterEgg(is.getType())) {
            return CMILib.getInstance().getReflectionManager().getEggType(is);
        }
        if (CMIMaterial.get(is) != null && CMIMaterial.get(is).isMonsterEgg()) {
            return CMILib.getInstance().getReflectionManager().getEggType(is);
        }
        if (Version.isCurrentEqualOrLower(Version.v1_12_R1)) {
            return EntityType.fromId((int)is.getData().getData());
        }
        return null;
    }
    
    public boolean hasNbtTag() {
        return new CMINBT(this.getItemStack()).hasNBT();
    }
    
    public CMIItemStack setNbt(final String path, final String value) {
        ItemStack it = this.getItemStack();
        it = (ItemStack)new CMINBT(it).setString(path, value);
        this.item = it;
        return this;
    }
    
    public CMIItemStack setNbt(final String path, final int value) {
        ItemStack it = this.getItemStack();
        it = (ItemStack)new CMINBT(it).setInt(path, value);
        this.item = it;
        return this;
    }
    
    public CMIItemStack setNbt(final String path, final boolean value) {
        ItemStack it = this.getItemStack();
        it = (ItemStack)new CMINBT(it).setBoolean(path, value);
        final ItemMeta meta = it.getItemMeta();
        if (meta != null) {
            this.getItemStack().setItemMeta(meta);
        }
        return this;
    }
    
    public String getNbtString(final String path) {
        return new CMINBT(this.getItemStack()).getString(path);
    }
    
    public Integer getNbtInt(final String path) {
        return new CMINBT(this.getItemStack()).getInt(path);
    }
    
    public Boolean getNbtBoolean(final String path) {
        return new CMINBT(this.getItemStack()).getBoolean(path);
    }
    
    public List<Recipe> getRecipesFor() {
        if (this.getItemStack() == null) {
            return new ArrayList<Recipe>();
        }
        final ItemStack i = this.getItemStack().clone();
        if (Version.isCurrentLower(Version.v1_13_R1)) {
            i.getData().setData((byte)this.data);
        }
        if (i.getType().getMaxDurability() > 15) {
            i.setDurability((short)0);
        }
        List<Recipe> recipes = new ArrayList<Recipe>();
        try {
            recipes = Bukkit.getRecipesFor(i);
        }
        catch (final Throwable t) {}
        if (this.getCMIType().isShulkerBox()) {
            final CMIMaterial colorMat = CMIColors.getColorMaterial(this.getCMIType());
            if (colorMat != null) {
                final HashMap<Integer, CMIRecipeIngredient> Recipe = new HashMap<Integer, CMIRecipeIngredient>();
                Recipe.put(1, new CMIRecipeIngredient(CMIMaterial.SHULKER_BOX.newItemStack()));
                Recipe.put(2, new CMIRecipeIngredient(colorMat.newItemStack()));
                Recipe rec = CMIRecipe.makeShaplessRecipe(this.getItemStack(), Recipe);
                if (rec != null) {
                    recipes.add(rec);
                }
                for (final CMIMaterial one : CMIMaterial.values()) {
                    if (one.isShulkerBox()) {
                        final CMIMaterial c = CMIColors.getColorMaterial(one);
                        if (c != null) {
                            if (!c.equals(colorMat)) {
                                Recipe.put(1, new CMIRecipeIngredient(one.newItemStack()));
                                Recipe.put(2, new CMIRecipeIngredient(colorMat.newItemStack()));
                                rec = CMIRecipe.makeShaplessRecipe(this.getItemStack(), Recipe);
                                if (rec != null) {
                                    recipes.add(rec);
                                }
                            }
                        }
                    }
                }
            }
        }
        if (this.getCMIType().equals(CMIMaterial.FIREWORK_ROCKET)) {
            final HashMap<Integer, CMIRecipeIngredient> Recipe2 = new HashMap<Integer, CMIRecipeIngredient>();
            Recipe2.put(1, new CMIRecipeIngredient(CMIMaterial.PAPER.newItemStack()));
            Recipe2.put(2, new CMIRecipeIngredient(CMIMaterial.GUNPOWDER.newItemStack()));
            Recipe rec2 = CMIRecipe.makeShaplessRecipe(this.getItemStack(), Recipe2);
            if (rec2 != null) {
                recipes.add(rec2);
            }
            Recipe2.put(3, new CMIRecipeIngredient(CMIMaterial.GUNPOWDER.newItemStack()));
            rec2 = CMIRecipe.makeShaplessRecipe(this.getItemStack(), Recipe2);
            if (rec2 != null) {
                recipes.add(rec2);
            }
            Recipe2.put(4, new CMIRecipeIngredient(CMIMaterial.GUNPOWDER.newItemStack()));
            rec2 = CMIRecipe.makeShaplessRecipe(this.getItemStack(), Recipe2);
            if (rec2 != null) {
                recipes.add(rec2);
            }
            Recipe2.put(5, new CMIRecipeIngredient(CMIMaterial.FIREWORK_STAR.newItemStack()));
            rec2 = CMIRecipe.makeShaplessRecipe(this.getItemStack(), Recipe2);
            if (rec2 != null) {
                recipes.add(rec2);
            }
        }
        return recipes;
    }
    
    public List<Recipe> getRecipesFrom() {
        final List<Recipe> recipes = new ArrayList<Recipe>();
        ItemStack i = this.getItemStack();
        if (i == null) {
            return recipes;
        }
        i = i.clone();
        if (Version.isCurrentLower(Version.v1_13_R1)) {
            i.getData().setData((byte)this.data);
        }
        if (i.getType().getMaxDurability() > 15) {
            i.setDurability((short)0);
        }
        final Iterator<Recipe> it = Bukkit.recipeIterator();
        while (it.hasNext()) {
            final Recipe rec = it.next();
            if (rec == null) {
                continue;
            }
            for (final ItemStack one : CMIRecipe.getIngredientsList(rec)) {
                if (one.getType() != i.getType()) {
                    continue;
                }
                if (one.getDurability() == -1 || one.getDurability() == 32767 || one.getDurability() == i.getDurability()) {
                    recipes.add(rec);
                    break;
                }
            }
            if (rec instanceof ShapelessRecipe) {
                final ShapelessRecipe srec = (ShapelessRecipe)rec;
                for (final RecipeChoice one2 : srec.getChoiceList()) {
                    if (one2 != null && one2.test(i)) {
                        recipes.add(rec);
                        break;
                    }
                }
            }
            else {
                if (!(rec instanceof ShapedRecipe)) {
                    continue;
                }
                final ShapedRecipe srec2 = (ShapedRecipe)rec;
                for (final RecipeChoice one2 : srec2.getChoiceMap().values()) {
                    if (one2 != null && one2.test(i)) {
                        recipes.add(rec);
                        break;
                    }
                }
            }
        }
        return recipes;
    }
    
    public void setDurability(final short durability) {
        this.durability = durability;
    }
    
    public Set<Enchantment> getValidEnchants() {
        final Set<Enchantment> enchants = new HashSet<Enchantment>();
        for (final Enchantment one : CMIEnchantment.values()) {
            if (CMIEnchantment.isEnabled(one)) {
                if (one.canEnchantItem(this.getItemStack())) {
                    enchants.add(one);
                }
            }
        }
        return enchants;
    }
    
    public String toOneLiner() {
        return CMIItemSerializer.toOneLiner(this);
    }
    
    public static ItemStack getHead(String texture) {
        if (texture == null || texture.isEmpty()) {
            return null;
        }
        if (texture.length() < 120) {
            texture = "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUv" + texture;
        }
        final ItemStack cached = CMIEntityType.cache.get(texture);
        if (cached != null) {
            return cached.clone();
        }
        ItemStack item = CMIMaterial.PLAYER_HEAD.newItemStack();
        item = CMILib.getInstance().getReflectionManager().setSkullTexture(item, null, texture);
        CMIEntityType.cache.put(texture, item);
        return item.clone();
    }
    
    public void setEntityType(final CMIEntityType entityType) {
        this.entityType = entityType;
        this.applyEntityType();
    }
    
    public void setEntityType(final EntityType entityType) {
        this.setEntityType(CMIEntityType.getByType(entityType));
    }
    
    public static ItemStack getItemInMainHand(final Player player) {
        return CMILib.getInstance().getReflectionManager().getItemInMainHand(player);
    }
    
    public static ItemStack getItemInOffHand(final Player player) {
        return CMILib.getInstance().getReflectionManager().getItemInOffHand(player);
    }
    
    public static void setItemInMainHand(final Player player, final ItemStack item) {
        CMILib.getInstance().getReflectionManager().setItemInMainHand(player, item);
    }
    
    public static void setItemInOffHand(final Player player, final ItemStack item) {
        CMILib.getInstance().getReflectionManager().setItemInOffHand(player, item);
    }
    
    public static CMIItemStack deserialize(final String input) {
        return CMIItemSerializer.deserialize(null, input, null);
    }
    
    public static CMIItemStack deserialize(final String input, final CMIAsyncHead ahead) {
        return CMIItemSerializer.deserialize(null, input, ahead);
    }
    
    public static CMIItemStack deserialize(final CommandSender sender, final String input) {
        return CMIItemSerializer.deserialize(sender, input, null);
    }
    
    public static CMIItemStack deserialize(final CommandSender sender, final String input, final CMIAsyncHead ahead) {
        return CMIItemSerializer.deserialize(sender, input, ahead);
    }
    
    public static String serialize(final ItemStack item) {
        return CMIItemSerializer.serialize(item);
    }
}
