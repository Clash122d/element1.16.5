// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.preconditions;

public class PreconditionRequirements
{
    public static PreconditionRequirements ONLY_CAN_PERFORM;
    public static PreconditionRequirements ONLY_CAN_SEE;
    public static PreconditionRequirements CAN_PERFORM_AND_CAN_SEE;
    private final boolean canPerform;
    private final boolean canSee;
    
    private PreconditionRequirements(final boolean canPerform, final boolean canSee) {
        this.canPerform = canPerform;
        this.canSee = canSee;
    }
    
    public boolean canPerform() {
        return this.canPerform;
    }
    
    public boolean canSee() {
        return this.canSee;
    }
    
    static {
        PreconditionRequirements.ONLY_CAN_PERFORM = new PreconditionRequirements(true, false);
        PreconditionRequirements.ONLY_CAN_SEE = new PreconditionRequirements(false, true);
        PreconditionRequirements.CAN_PERFORM_AND_CAN_SEE = new PreconditionRequirements(true, true);
    }
}
