// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.cooldown.data;

import lombok.Generated;
import org.jetbrains.annotations.Nullable;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.cwutils.text.nanoid.NanoID;
import java.util.Set;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSubTypes;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.cwcode.tkach.config.repository.RepositoryEntry;

@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "type")
@JsonSubTypes({ @JsonSubTypes.Type(value = MaterialCooldown.class, name = "material"), @JsonSubTypes.Type(value = ItemStackCooldown.class, name = "item"), @JsonSubTypes.Type(value = PdcCooldown.class, name = "pdc"), @JsonSubTypes.Type(value = TagCooldown.class, name = "tag") })
public abstract class Cooldown implements RepositoryEntry<String>
{
    String key;
    long cooldown;
    Set<Action> restrictedActions;
    
    public Cooldown() {
        this.key = NanoID.randomNanoId(5);
        this.cooldown = 1000L;
        this.restrictedActions = Set.of(Action.values());
    }
    
    public abstract boolean isSimilar(final ItemStack item);
    
    public abstract boolean isAddingCooldownToMaterial();
    
    @Nullable
    public Material getMaterial() {
        return null;
    }
    
    @Generated
    public String getKey() {
        return this.key;
    }
    
    @Generated
    public long getCooldown() {
        return this.cooldown;
    }
    
    @Generated
    public Set<Action> getRestrictedActions() {
        return this.restrictedActions;
    }
    
    public enum Action
    {
        INTERACT_LEFT, 
        INTERACT_RIGHT, 
        CONSUME, 
        USE;
    }
}
