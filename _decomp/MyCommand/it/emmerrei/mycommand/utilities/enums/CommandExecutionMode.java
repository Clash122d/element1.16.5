// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.utilities.enums;

public enum CommandExecutionMode
{
    NORMAL("NORMAL", 0, "NORMAL"), 
    BLOCK_ONLY("BLOCK_ONLY", 1, "BLOCK_ONLY"), 
    ITEMFRAME_ONLY("ITEMFRAME_ONLY", 2, "ITEMFRAME_ONLY"), 
    NPC_ONLY("NPC_ONLY", 3, "NPC_ONLY"), 
    EVENT_ONLY("EVENT_ONLY", 4, "EVENT_ONLY"), 
    FROM_ANOTHER_COMMAND("FROM_ANOTHER_COMMAND", 5, "FROM_ANOTHER_COMMAND"), 
    CONSOLE_ONLY("CONSOLE_ONLY", 6, "CONSOLE_ONLY"), 
    HOLOGRAMS_ONLY("HOLOGRAMS_ONLY", 7, "HOLOGRAMS_ONLY");
    
    private String Name_ID;
    
    private CommandExecutionMode(final String name, final int ordinal, final String Name_ID) {
        this.Name_ID = Name_ID;
    }
    
    public String getName() {
        return this.Name_ID;
    }
}
