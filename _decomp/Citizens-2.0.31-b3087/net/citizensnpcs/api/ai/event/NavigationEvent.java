// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.event;

import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.ai.Navigator;
import org.bukkit.event.Event;

public abstract class NavigationEvent extends Event
{
    private final Navigator navigator;
    
    protected NavigationEvent(final Navigator navigator) {
        this.navigator = navigator;
    }
    
    public Navigator getNavigator() {
        return this.navigator;
    }
    
    public NPC getNPC() {
        return this.navigator.getNPC();
    }
}
