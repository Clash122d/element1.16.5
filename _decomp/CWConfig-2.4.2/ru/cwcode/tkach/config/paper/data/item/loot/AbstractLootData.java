// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.paper.data.item.loot;

import ru.cwcode.cwutils.numbers.Rand;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.cwutils.text.nanoid.NanoID;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSubTypes;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.cwcode.tkach.config.repository.RepositoryEntry;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({ @JsonSubTypes.Type(value = MaterialLootData.class, name = "material"), @JsonSubTypes.Type(value = ItemStackLootData.class, name = "item") })
public abstract class AbstractLootData implements RepositoryEntry<String>
{
    protected String id;
    protected double chance;
    protected int min;
    protected int max;
    protected boolean randomize;
    
    public AbstractLootData(final String id) {
        this.id = NanoID.randomNanoId(5);
        this.chance = 0.0;
        this.min = 1;
        this.max = 2;
        this.randomize = true;
        this.id = id;
    }
    
    public AbstractLootData() {
        this.id = NanoID.randomNanoId(5);
        this.chance = 0.0;
        this.min = 1;
        this.max = 2;
        this.randomize = true;
    }
    
    public abstract ItemStack getItem();
    
    @Override
    public String getKey() {
        return this.id;
    }
    
    public boolean testChance() {
        return Rand.testChance(this.chance);
    }
    
    public void setKey(final String id) {
        this.id = id;
    }
    
    public double getChance() {
        return this.chance;
    }
    
    public void setChance(final double chance) {
        this.chance = chance;
    }
    
    public int getMin() {
        return this.min;
    }
    
    public void setMin(final int min) {
        this.min = min;
    }
    
    public int getMax() {
        return this.max;
    }
    
    public void setMax(final int max) {
        this.max = max;
    }
    
    public boolean isRandomize() {
        return this.randomize;
    }
    
    public void setRandomize(final boolean randomize) {
        this.randomize = randomize;
    }
}
