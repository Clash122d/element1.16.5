// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.requirement;

import java.util.Iterator;
import com.extendedclip.deluxemenus.menu.MenuHolder;
import com.extendedclip.deluxemenus.action.ClickHandler;
import java.util.List;

public class RequirementList
{
    private List<Requirement> requirements;
    private ClickHandler denyHandler;
    private int minimumRequirements;
    private boolean stopAtSuccess;
    
    public RequirementList(final List<Requirement> requirements) {
        this.setRequirements(requirements);
    }
    
    public boolean evaluate(final MenuHolder holder) {
        int successful = 0;
        for (final Requirement r : this.getRequirements()) {
            if (r.evaluate(holder)) {
                ++successful;
                if (r.getSuccessHandler() != null) {
                    r.getSuccessHandler().onClick(holder);
                }
                if (this.stopAtSuccess && successful >= this.minimumRequirements) {
                    break;
                }
                continue;
            }
            else {
                if (r.getDenyHandler() != null) {
                    r.getDenyHandler().onClick(holder);
                }
                if (!r.isOptional()) {
                    return false;
                }
                continue;
            }
        }
        return successful >= this.minimumRequirements;
    }
    
    public List<Requirement> getRequirements() {
        return this.requirements;
    }
    
    public void setRequirements(final List<Requirement> requirements) {
        this.requirements = requirements;
    }
    
    public ClickHandler getDenyHandler() {
        return this.denyHandler;
    }
    
    public void setDenyHandler(final ClickHandler denyHandler) {
        this.denyHandler = denyHandler;
    }
    
    public int getMinimumRequirements() {
        return this.minimumRequirements;
    }
    
    public void setMinimumRequirements(final int minimumRequirements) {
        this.minimumRequirements = minimumRequirements;
    }
    
    public boolean stopAtSuccess() {
        return this.stopAtSuccess;
    }
    
    public void setStopAtSuccess(final boolean stop) {
        this.stopAtSuccess = stop;
    }
}
