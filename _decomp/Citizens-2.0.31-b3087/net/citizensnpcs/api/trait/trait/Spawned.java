// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.trait.trait;

import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.api.util.DataKey;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("spawned")
public class Spawned extends Trait
{
    private boolean shouldSpawn;
    
    public Spawned() {
        super("spawned");
        this.shouldSpawn = true;
    }
    
    @Override
    public void load(final DataKey key) throws NPCLoadException {
        this.shouldSpawn = key.getBoolean("");
    }
    
    @Override
    public void save(final DataKey key) {
        key.setBoolean("", this.shouldSpawn);
    }
    
    public void setSpawned(final boolean shouldSpawn) {
        this.shouldSpawn = shouldSpawn;
    }
    
    public boolean shouldSpawn() {
        return this.shouldSpawn;
    }
    
    @Override
    public String toString() {
        return "Spawned{" + this.shouldSpawn + "}";
    }
}
