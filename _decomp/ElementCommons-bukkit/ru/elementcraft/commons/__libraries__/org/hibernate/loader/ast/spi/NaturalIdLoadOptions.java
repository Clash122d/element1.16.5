// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.LockOptions;

public interface NaturalIdLoadOptions
{
    public static final NaturalIdLoadOptions NONE = new NaturalIdLoadOptions() {
        @Override
        public LockOptions getLockOptions() {
            return null;
        }
        
        @Override
        public boolean isSynchronizationEnabled() {
            return false;
        }
    };
    
    LockOptions getLockOptions();
    
    boolean isSynchronizationEnabled();
}
