// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.Closure;

public final class NOPClosure<E> implements Closure<E>, Serializable
{
    private static final long serialVersionUID = 3518477308466486130L;
    public static final Closure INSTANCE;
    
    public static <E> Closure<E> nopClosure() {
        return NOPClosure.INSTANCE;
    }
    
    private NOPClosure() {
    }
    
    @Override
    public void execute(final E input) {
    }
    
    private Object readResolve() {
        return NOPClosure.INSTANCE;
    }
    
    static {
        INSTANCE = new NOPClosure();
    }
}
