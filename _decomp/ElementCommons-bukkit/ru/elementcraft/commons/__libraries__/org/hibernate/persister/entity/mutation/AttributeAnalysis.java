// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.mutation;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface AttributeAnalysis
{
    AttributeMapping getAttribute();
    
    boolean includeInSet();
    
    boolean includeInLocking();
    
    DirtynessStatus getDirtynessStatus();
    
    default boolean isSkipped() {
        return !this.includeInSet() && !this.includeInLocking();
    }
    
    public enum DirtynessStatus
    {
        DIRTY, 
        NOT_DIRTY {
            @Override
            boolean isDirty() {
                return false;
            }
        }, 
        CONSIDER_LIKE_DIRTY;
        
        boolean isDirty() {
            return true;
        }
    }
}
