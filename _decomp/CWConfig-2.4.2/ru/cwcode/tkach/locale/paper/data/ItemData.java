// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.paper.data;

import ru.cwcode.tkach.locale.Placeholders;
import net.kyori.adventure.text.Component;
import ru.cwcode.cwutils.items.ItemBuilder;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import java.io.Serializable;

public class ItemData implements Serializable
{
    private static final long serialVersionUID = 1L;
    protected Material material;
    protected Message name;
    protected MessageArr description;
    protected int customModelData;
    
    public ItemData() {
        this.customModelData = 0;
    }
    
    public ItemData(final Material material, final Message name, final MessageArr description, final int customModelData) {
        this(material, name, customModelData);
        this.description = description;
    }
    
    public ItemData(final Material material, final Message name, final int customModelData) {
        this(material, name);
        this.customModelData = customModelData;
    }
    
    public ItemData(final Material material, final Message name) {
        this.customModelData = 0;
        this.material = material;
        this.name = name;
    }
    
    public ItemData(final Material material, final String name, final String description, final int customModelData) {
        this(material, name, customModelData);
        this.description = new MessageArr(description.split("\\n"));
    }
    
    public ItemData(final Material material, final String name, final int customModelData) {
        this(material, new Message(name), customModelData);
    }
    
    public ItemData(final Material material, final Message name, final MessageArr description) {
        this(material, name);
        this.description = description;
    }
    
    public ItemData(final Material material, final String name, final String description) {
        this(material, name);
        this.description = new MessageArr(description.split("\\n"));
    }
    
    public ItemData(final Material material, final String name) {
        this(material, new Message(name));
    }
    
    public int getCustomModelData() {
        return this.customModelData;
    }
    
    public void setCustomModelData(final int customModelData) {
        this.customModelData = customModelData;
    }
    
    public Material getMaterial() {
        return this.material;
    }
    
    public void setMaterial(final Material material) {
        this.material = material;
    }
    
    public Message getName() {
        return this.name;
    }
    
    public void setName(final Message name) {
        this.name = name;
    }
    
    public MessageArr getDescription() {
        return this.description;
    }
    
    public void setDescription(final MessageArr description) {
        this.description = description;
    }
    
    public ItemBuilder getItemBuilder() {
        final ItemBuilder builder = ItemBuilder.of(this.material);
        if (this.name != null) {
            builder.name(this.name.get());
        }
        if (this.customModelData != 0) {
            builder.customModelData(this.customModelData);
        }
        if (this.description != null) {
            builder.description((Component[])this.description.get().toArray(new Component[0]));
        }
        return builder;
    }
    
    public ItemBuilder getItemBuilder(final Placeholders placeholders) {
        final ItemBuilder builder = ItemBuilder.of(this.material);
        if (this.name != null) {
            builder.name(this.name.get(placeholders));
        }
        if (this.customModelData != 0) {
            builder.customModelData(this.customModelData);
        }
        if (this.description != null) {
            builder.description((Component[])this.description.get(placeholders).toArray(new Component[0]));
        }
        return builder;
    }
}
