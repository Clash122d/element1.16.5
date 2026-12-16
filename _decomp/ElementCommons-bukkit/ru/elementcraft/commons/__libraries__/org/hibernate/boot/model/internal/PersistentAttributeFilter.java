// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.Filter;

public class PersistentAttributeFilter implements Filter
{
    public static final PersistentAttributeFilter INSTANCE;
    
    @Override
    public boolean returnStatic() {
        return false;
    }
    
    @Override
    public boolean returnTransient() {
        return false;
    }
    
    static {
        INSTANCE = new PersistentAttributeFilter();
    }
}
