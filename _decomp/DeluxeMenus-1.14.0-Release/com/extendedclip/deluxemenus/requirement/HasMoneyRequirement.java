// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.requirement;

import com.extendedclip.deluxemenus.DeluxeMenus;
import com.extendedclip.deluxemenus.menu.MenuHolder;

public class HasMoneyRequirement extends Requirement
{
    private final boolean invert;
    private final String placeholder;
    private double amount;
    
    public HasMoneyRequirement(final double amount, final boolean invert, final String placeholder) {
        this.amount = amount;
        this.invert = invert;
        this.placeholder = placeholder;
    }
    
    @Override
    public boolean evaluate(final MenuHolder holder) {
        if (this.getInstance().getVault() == null) {
            return false;
        }
        if (this.placeholder != null) {
            try {
                final String expected = holder.setPlaceholders(this.placeholder);
                this.amount = Double.parseDouble(expected);
            }
            catch (final NumberFormatException exception) {
                DeluxeMenus.printStacktrace("Invalid amount found for has money requirement: " + holder.setPlaceholders(this.placeholder), (Throwable)exception);
            }
        }
        if (this.invert) {
            return !this.getInstance().getVault().hasEnough(holder.getViewer(), this.amount);
        }
        return this.getInstance().getVault().hasEnough(holder.getViewer(), this.amount);
    }
}
