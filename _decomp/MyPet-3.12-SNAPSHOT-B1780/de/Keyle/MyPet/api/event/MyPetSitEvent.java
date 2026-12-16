// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.MyPet;

public class MyPetSitEvent extends MyPetInteractEvent
{
    private Action action;
    
    public MyPetSitEvent(final MyPet myPet, final Action action) {
        super(myPet, null);
        this.action = action;
    }
    
    public Action getAction() {
        return this.action;
    }
    
    public enum Action
    {
        Stay, 
        Follow;
    }
}
