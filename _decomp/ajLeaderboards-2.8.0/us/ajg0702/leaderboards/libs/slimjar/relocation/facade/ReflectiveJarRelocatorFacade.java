// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.relocation.facade;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class ReflectiveJarRelocatorFacade implements JarRelocatorFacade
{
    private final Object relocator;
    private final Method relocatorRunMethod;
    
    ReflectiveJarRelocatorFacade(final Object relocator, final Method relocatorRunMethod) {
        this.relocator = relocator;
        this.relocatorRunMethod = relocatorRunMethod;
    }
    
    @Override
    public void run() throws InvocationTargetException, IllegalAccessException {
        this.relocatorRunMethod.invoke(this.relocator, new Object[0]);
    }
}
