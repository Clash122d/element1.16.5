// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.event;

import org.bukkit.inventory.ItemStack;
import de.Keyle.MyPet.api.entity.MyPet;

public class MyPetFeedEvent extends MyPetInteractEvent
{
    private double saturation;
    private Result result;
    
    public MyPetFeedEvent(final MyPet myPet, final ItemStack item, final double saturation, final Result result) {
        super(myPet, item);
        this.saturation = saturation;
        this.result = result;
    }
    
    public void setSaturation(final double saturation) {
        this.saturation = saturation;
    }
    
    public double getSaturation() {
        return this.saturation;
    }
    
    public Result getResult() {
        return this.result;
    }
    
    public void setResult(final Result result) {
        this.result = result;
    }
    
    public enum Result
    {
        Heal, 
        Eat, 
        Self_Feed;
    }
}
