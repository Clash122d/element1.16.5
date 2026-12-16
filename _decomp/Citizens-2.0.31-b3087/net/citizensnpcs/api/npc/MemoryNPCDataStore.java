// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.npc;

public class MemoryNPCDataStore implements NPCDataStore
{
    private int lastID;
    
    @Override
    public void clearData(final NPC npc) {
    }
    
    @Override
    public int createUniqueNPCId(final NPCRegistry registry) {
        return this.lastID++;
    }
    
    @Override
    public void loadInto(final NPCRegistry registry) {
    }
    
    @Override
    public void saveToDisk() {
    }
    
    @Override
    public void saveToDiskImmediate() {
    }
    
    @Override
    public void store(final NPC npc) {
    }
    
    @Override
    public void storeAll(final NPCRegistry registry) {
    }
    
    @Override
    public void reloadFromSource() {
    }
}
