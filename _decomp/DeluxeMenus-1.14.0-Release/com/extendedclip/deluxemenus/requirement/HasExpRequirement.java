// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.requirement;

import com.extendedclip.deluxemenus.DeluxeMenus;
import com.extendedclip.deluxemenus.utils.ExpUtils;
import com.extendedclip.deluxemenus.menu.MenuHolder;

public class HasExpRequirement extends Requirement
{
    private final boolean invert;
    private final boolean level;
    private final String amt;
    
    public HasExpRequirement(final String amt, final boolean invert, final boolean level) {
        this.amt = amt;
        this.invert = invert;
        this.level = level;
    }
    
    @Override
    public boolean evaluate(final MenuHolder holder) {
        final int has = this.level ? holder.getViewer().getLevel() : ExpUtils.getTotalExperience(holder.getViewer());
        int amount;
        try {
            amount = Integer.parseInt(holder.setPlaceholders(this.amt));
        }
        catch (final Exception exception) {
            DeluxeMenus.printStacktrace("Invalid amount found for has exp requirement: " + holder.setPlaceholders(this.amt), (Throwable)exception);
            return false;
        }
        if (has < amount) {
            return this.invert;
        }
        return !this.invert;
    }
}
