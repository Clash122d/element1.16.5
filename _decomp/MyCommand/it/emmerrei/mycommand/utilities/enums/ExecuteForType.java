// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities.enums;

public enum ExecuteForType
{
    SENDER("SENDER", 0, "SENDER"), 
    ONLINE_PLAYERS("ONLINE_PLAYERS", 1, "ONLINE_PLAYERS"), 
    WORLD_PLAYERS("WORLD_PLAYERS", 2, "WORLD_PLAYERS");
    
    private String Name_ID;
    
    private ExecuteForType(final String name, final int ordinal, final String Name_ID) {
        this.Name_ID = Name_ID;
    }
    
    public String getName() {
        return this.Name_ID;
    }
}
