// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.preconditions;

import org.jetbrains.annotations.Nullable;

public class PreconditionResult
{
    private boolean canPerform;
    private boolean canSee;
    @Nullable
    private String cannotPerformMessage;
    
    PreconditionResult() {
        this.canPerform = true;
        this.canSee = true;
        this.cannotPerformMessage = null;
    }
    
    public PreconditionResult(final boolean canPerform, final boolean canSee, @Nullable final String cannotPerformMessage) {
        this.canPerform = true;
        this.canSee = true;
        this.cannotPerformMessage = null;
        this.canPerform = canPerform;
        this.canSee = canSee;
        this.cannotPerformMessage = cannotPerformMessage;
    }
    
    public boolean canPerform() {
        return this.canPerform;
    }
    
    public boolean canSee() {
        return this.canSee;
    }
    
    @Nullable
    public String getCannotPerformMessage() {
        return this.cannotPerformMessage;
    }
    
    void setCanPerform(final boolean canPerform) {
        this.canPerform = canPerform;
    }
    
    void setCanSee(final boolean canSee) {
        this.canSee = canSee;
    }
    
    void setCannotPerformMessage(@Nullable final String cannotPerformMessage) {
        this.cannotPerformMessage = cannotPerformMessage;
    }
    
    public boolean isSatisfy(final PreconditionRequirements requirements) {
        return (this.canPerform || !requirements.canPerform()) && (this.canSee || !requirements.canSee());
    }
}
