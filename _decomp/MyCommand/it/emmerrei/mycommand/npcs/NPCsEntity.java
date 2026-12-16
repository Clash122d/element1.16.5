// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.npcs;

import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Entity;

public class NPCsEntity
{
    private Entity entity;
    private int ID;
    private List<String> Commands;
    private String CustomName;
    private NPCsSpawn.NPCExecutionMode ExecutionMode;
    
    public NPCsEntity(final Entity entity, final int ID, final List<String> Commands, final String CustomName, final NPCsSpawn.NPCExecutionMode ExecutionMode) {
        this.Commands = new ArrayList<String>();
        this.CustomName = "MyCommandNPC";
        this.ExecutionMode = NPCsSpawn.NPCExecutionMode.PLAYER;
        this.entity = entity;
        this.ID = ID;
        this.Commands = Commands;
        this.CustomName = CustomName;
        this.ExecutionMode = ExecutionMode;
    }
    
    public Entity getEntity() {
        return this.entity;
    }
    
    public void replaceEntity(final Entity e) {
        this.entity = e;
    }
    
    public Integer getID() {
        return this.ID;
    }
    
    public String getCustomName() {
        return this.CustomName;
    }
    
    public void setCustomName(final String newName) {
        this.CustomName = newName;
    }
    
    public List<String> getCommands() {
        return this.Commands;
    }
    
    public NPCsSpawn.NPCExecutionMode getExecutionMode() {
        return this.ExecutionMode;
    }
    
    public void setExecutionMode(final NPCsSpawn.NPCExecutionMode NewExecutionMode) {
        this.ExecutionMode = NewExecutionMode;
    }
}
