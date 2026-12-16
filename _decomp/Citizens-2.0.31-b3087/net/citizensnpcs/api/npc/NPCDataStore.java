// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.npc;

public interface NPCDataStore
{
    void clearData(final NPC p0);
    
    int createUniqueNPCId(final NPCRegistry p0);
    
    void loadInto(final NPCRegistry p0);
    
    void saveToDisk();
    
    void saveToDiskImmediate();
    
    void store(final NPC p0);
    
    void storeAll(final NPCRegistry p0);
    
    void reloadFromSource();
}
