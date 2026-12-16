// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston.part;

public interface CommandFlag extends CommandPart
{
    char getName();
    
    default boolean isRequired() {
        return false;
    }
}
