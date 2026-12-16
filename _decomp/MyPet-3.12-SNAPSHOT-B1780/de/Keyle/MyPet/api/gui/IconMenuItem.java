// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.gui;

import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.util.nbt.TagBase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import de.Keyle.MyPet.util.nbt.TagCompound;
import de.Keyle.MyPet.api.util.inventory.meta.IconMeta;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.List;
import org.bukkit.Material;

public class IconMenuItem implements Cloneable
{
    protected Material material;
    protected int data;
    protected int amount;
    protected String title;
    protected List<String> lore;
    protected boolean glowing;
    protected ItemMeta bukkitMeta;
    protected IconMeta meta;
    protected TagCompound tag;
    protected boolean hasChanged;
    
    public IconMenuItem() {
        this.material = Material.NAME_TAG;
        this.data = 0;
        this.amount = 1;
        this.title = "";
        this.lore = new ArrayList<String>();
        this.glowing = false;
        this.meta = null;
        this.hasChanged = true;
    }
    
    public IconMenuItem setMaterial(final Material material) {
        if (material != null && this.material != material) {
            this.material = material;
            this.hasChanged = true;
        }
        return this;
    }
    
    public IconMenuItem setData(final int data) {
        if (this.data != data) {
            this.data = data;
            this.hasChanged = true;
        }
        return this;
    }
    
    public IconMenuItem setAmount(int amount) {
        amount = Math.max(1, amount);
        if (this.amount != amount) {
            this.amount = amount;
            this.hasChanged = true;
        }
        return this;
    }
    
    public IconMenuItem setMeta(final ItemMeta meta, final boolean useTitle, final boolean useLore) {
        this.meta = null;
        if (useTitle && meta.hasDisplayName()) {
            this.title = meta.getDisplayName();
            this.hasChanged = true;
        }
        if (useLore && meta.hasLore()) {
            this.lore.clear();
            this.lore.addAll(meta.getLore());
            this.hasChanged = true;
        }
        if (this.bukkitMeta != meta) {
            this.bukkitMeta = meta;
            this.hasChanged = true;
        }
        return this;
    }
    
    public IconMenuItem setMeta(final IconMeta meta) {
        this.meta = meta;
        this.bukkitMeta = null;
        return this;
    }
    
    public IconMenuItem setTitle(final String title) {
        if (title != null && !this.title.equals(title)) {
            this.title = title;
            this.hasChanged = true;
        }
        return this;
    }
    
    public IconMenuItem setLore(final String... lore) {
        if (lore != null) {
            this.lore.clear();
            Collections.addAll(this.lore, lore);
            this.hasChanged = true;
        }
        return this;
    }
    
    public IconMenuItem addLoreLine(final String line) {
        if (line != null) {
            if (line.contains("\n")) {
                Collections.addAll(this.lore, line.split("\n"));
            }
            else {
                this.lore.add(line);
            }
            this.hasChanged = true;
        }
        return this;
    }
    
    public IconMenuItem addLoreLine(final String line, final int position) {
        if (line != null && position >= 0) {
            if (line.contains("\n")) {
                final List<String> lore = new LinkedList<String>();
                Collections.addAll(lore, line.split("\n"));
                Collections.reverse(lore);
                for (final String l : lore) {
                    this.lore.add(position, l);
                }
            }
            else {
                this.lore.add(position, line);
            }
            this.hasChanged = true;
        }
        return this;
    }
    
    public IconMenuItem setGlowing(final boolean glowing) {
        if (this.glowing != glowing) {
            this.glowing = glowing;
            this.hasChanged = true;
        }
        return this;
    }
    
    public IconMenuItem addLore(final List<String> lore) {
        if (lore != null && lore.size() > 0) {
            this.lore.addAll(lore);
            this.hasChanged = true;
        }
        return this;
    }
    
    public Material getMaterial() {
        return this.material;
    }
    
    public int getData() {
        return this.data;
    }
    
    public IconMeta getMeta() {
        return this.meta;
    }
    
    public boolean hasMeta() {
        return this.meta != null;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public String getTitle() {
        return this.title;
    }
    
    public List<String> getLore() {
        return Collections.unmodifiableList((List<? extends String>)this.lore);
    }
    
    public boolean isGlowing() {
        return this.glowing;
    }
    
    public ItemMeta getBukkitMeta() {
        return this.bukkitMeta;
    }
    
    public IconMenuItem addTag(final String key, final TagBase tag) {
        if (this.tag == null) {
            this.tag = new TagCompound();
        }
        this.tag.put(key, tag);
        return this;
    }
    
    public TagCompound getTags() {
        return this.tag;
    }
    
    public static IconMenuItem fromItemStack(final ItemStack itemStack) {
        final IconMenuItem icon = new IconMenuItem();
        icon.setMaterial(itemStack.getType());
        icon.setAmount(itemStack.getAmount());
        if (itemStack.hasItemMeta()) {
            icon.setMeta(itemStack.getItemMeta(), true, true);
        }
        return icon;
    }
    
    public IconMenuItem clone() {
        final IconMenuItem newItem = new IconMenuItem();
        newItem.material = this.material;
        newItem.data = this.data;
        newItem.amount = this.amount;
        newItem.title = this.title;
        newItem.lore.addAll(this.lore);
        newItem.glowing = this.glowing;
        if (this.bukkitMeta != null) {
            newItem.bukkitMeta = this.bukkitMeta.clone();
        }
        if (this.meta != null) {
            newItem.meta = this.meta.clone();
        }
        if (this.tag != null) {
            newItem.tag = this.tag.clone();
        }
        newItem.hasChanged = true;
        return newItem;
    }
}
