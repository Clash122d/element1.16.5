// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.sun.istack;

import java.util.Collection;
import java.util.ArrayList;

public final class FinalArrayList<T> extends ArrayList<T>
{
    private static final long serialVersionUID = -540534530037816397L;
    
    public FinalArrayList(final int initialCapacity) {
        super(initialCapacity);
    }
    
    public FinalArrayList() {
    }
    
    public FinalArrayList(final Collection<? extends T> ts) {
        super(ts);
    }
}
