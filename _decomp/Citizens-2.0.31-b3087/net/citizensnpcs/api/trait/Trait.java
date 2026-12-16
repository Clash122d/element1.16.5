// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.trait;

import net.citizensnpcs.api.event.DespawnReason;
import net.citizensnpcs.api.exception.NPCLoadException;
import net.citizensnpcs.api.util.DataKey;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.event.Listener;

public abstract class Trait implements Listener, Runnable
{
    private final String name;
    protected NPC npc;
    private boolean runImplemented;
    
    protected Trait(final String name) {
        this.npc = null;
        this.runImplemented = true;
        this.name = name.toLowerCase();
    }
    
    public final String getName() {
        return this.name;
    }
    
    public final NPC getNPC() {
        return this.npc;
    }
    
    public boolean isRunImplemented() {
        this.run();
        return this.runImplemented;
    }
    
    public void linkToNPC(final NPC npc) {
        if (this.npc != null) {
            throw new IllegalArgumentException("npc may only be set once");
        }
        this.npc = npc;
        this.onAttach();
    }
    
    public void load(final DataKey key) throws NPCLoadException {
    }
    
    public void onAttach() {
    }
    
    public void onCopy() {
    }
    
    public void onDespawn() {
    }
    
    public void onDespawn(final DespawnReason reason) {
        this.onDespawn();
    }
    
    public void onPreSpawn() {
    }
    
    public void onRemove() {
    }
    
    public void onSpawn() {
    }
    
    public void run() {
        this.runImplemented = false;
    }
    
    public void save(final DataKey key) {
    }
}
