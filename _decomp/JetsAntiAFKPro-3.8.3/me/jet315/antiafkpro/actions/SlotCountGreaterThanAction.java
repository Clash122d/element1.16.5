// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.actions;

import me.jet315.antiafkpro.manager.AFKPlayer;
import java.util.logging.Level;
import org.bukkit.Bukkit;

public class SlotCountGreaterThanAction extends Action
{
    private int slots;
    
    public SlotCountGreaterThanAction(final ActionType actionType, final String s) {
        super(actionType, s);
        try {
            this.slots = Integer.valueOf(s);
        }
        catch (final NumberFormatException ex) {
            this.slots = 100;
            for (int i = 0; i < 4; ++i) {
                Bukkit.getLogger().log(Level.INFO, "AntiAfkPro >> Error >> Unable to pass action SLOTCOUNTERGREAT as the value " + s + " is unknown.");
            }
        }
    }
    
    @Override
    public boolean execute(final AFKPlayer afkPlayer) {
        return this.slots < Bukkit.getOnlinePlayers().size();
    }
}
