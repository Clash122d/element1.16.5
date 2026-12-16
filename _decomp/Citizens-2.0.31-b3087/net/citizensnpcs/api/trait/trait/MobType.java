// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.trait.trait;

import net.citizensnpcs.api.util.DataKey;
import org.bukkit.entity.EntityType;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("type")
public class MobType extends Trait
{
    private EntityType type;
    
    public MobType() {
        super("type");
        this.type = EntityType.PLAYER;
    }
    
    public EntityType getType() {
        return this.type;
    }
    
    @Override
    public void load(final DataKey key) {
        try {
            if (key.getString("").equals("PIG_ZOMBIE")) {
                this.type = EntityType.ZOMBIFIED_PIGLIN;
            }
            else {
                this.type = EntityType.valueOf(key.getString(""));
            }
        }
        catch (final IllegalArgumentException ex) {
            this.type = EntityType.fromName(key.getString(""));
        }
        if (this.type == null) {
            this.type = EntityType.PLAYER;
        }
    }
    
    @Override
    public void onSpawn() {
        this.type = this.npc.getEntity().getType();
    }
    
    @Override
    public void save(final DataKey key) {
        key.setString("", this.type.name());
    }
    
    public void setType(final EntityType type) {
        this.type = type;
    }
    
    @Override
    public String toString() {
        return "MobType{" + this.type + "}";
    }
}
