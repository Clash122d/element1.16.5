// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Advancements;

public enum AdvancementFrameType
{
    TASK("task"), 
    GOAL("goal"), 
    CHALLENGE("challenge");
    
    private String name;
    
    private AdvancementFrameType(final String name) {
        this.name = name;
    }
    
    public static AdvancementFrameType getFromString(final String frameType) {
        try {
            for (final AdvancementFrameType one : values()) {
                if (one.name.equalsIgnoreCase(frameType)) {
                    return one;
                }
            }
        }
        catch (final EnumConstantNotPresentException ex) {}
        return AdvancementFrameType.TASK;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
}
