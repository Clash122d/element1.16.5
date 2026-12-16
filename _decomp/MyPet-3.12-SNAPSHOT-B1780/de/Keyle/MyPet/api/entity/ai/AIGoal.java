// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.entity.ai;

public interface AIGoal
{
    boolean shouldStart();
    
    default boolean shouldFinish() {
        return !this.shouldStart();
    }
    
    default void start() {
    }
    
    default void finish() {
    }
    
    default void tick() {
    }
}
