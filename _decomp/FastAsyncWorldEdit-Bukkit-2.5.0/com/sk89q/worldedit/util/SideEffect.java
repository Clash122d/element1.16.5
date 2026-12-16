// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util;

import java.util.Locale;

public enum SideEffect
{
    LIGHTING(State.ON, true), 
    NEIGHBORS(State.ON, true), 
    UPDATE(State.ON, true), 
    VALIDATION(State.OFF, true), 
    ENTITY_AI(State.OFF, true), 
    EVENTS(State.OFF, true), 
    POI_UPDATE(State.ON, false), 
    NETWORK(State.ON, false);
    
    private final String displayName;
    private final String description;
    private final State defaultValue;
    private final boolean exposed;
    
    private SideEffect(final State defaultValue, final boolean exposed) {
        this.displayName = "worldedit.sideeffect." + this.name().toLowerCase(Locale.US);
        this.description = "worldedit.sideeffect." + this.name().toLowerCase(Locale.US) + ".description";
        this.defaultValue = defaultValue;
        this.exposed = exposed;
    }
    
    public String getDisplayName() {
        return this.displayName;
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public State getDefaultValue() {
        return this.defaultValue;
    }
    
    public boolean isExposed() {
        return this.exposed;
    }
    
    public enum State
    {
        OFF, 
        ON, 
        DELAYED;
        
        private final String displayName;
        
        private State() {
            this.displayName = "worldedit.sideeffect.state." + this.name().toLowerCase(Locale.US);
        }
        
        public String getDisplayName() {
            return this.displayName;
        }
    }
}
