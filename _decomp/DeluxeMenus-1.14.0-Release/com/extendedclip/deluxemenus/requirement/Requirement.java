// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.requirement;

import com.extendedclip.deluxemenus.DeluxeMenus;
import com.extendedclip.deluxemenus.menu.MenuHolder;
import com.extendedclip.deluxemenus.action.ClickHandler;

public abstract class Requirement
{
    private ClickHandler successHandler;
    private ClickHandler denyHandler;
    private boolean optional;
    
    public Requirement() {
        this.setOptional(false);
    }
    
    public Requirement(final boolean optional) {
        this.setOptional(optional);
    }
    
    public abstract boolean evaluate(final MenuHolder p0);
    
    public ClickHandler getDenyHandler() {
        return this.denyHandler;
    }
    
    public void setDenyHandler(final ClickHandler denyHandler) {
        this.denyHandler = denyHandler;
    }
    
    public boolean hasDenyHandler() {
        return this.denyHandler != null;
    }
    
    public boolean isOptional() {
        return this.optional;
    }
    
    public void setOptional(final boolean optional) {
        this.optional = optional;
    }
    
    public DeluxeMenus getInstance() {
        return DeluxeMenus.getInstance();
    }
    
    public ClickHandler getSuccessHandler() {
        return this.successHandler;
    }
    
    public void setSuccessHandler(final ClickHandler successHandler) {
        this.successHandler = successHandler;
    }
}
