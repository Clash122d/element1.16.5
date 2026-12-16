// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4;

import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.InstantiateFactory;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.PrototypeFactory;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.ConstantFactory;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors.ExceptionFactory;

public class FactoryUtils
{
    private FactoryUtils() {
    }
    
    public static <T> Factory<T> exceptionFactory() {
        return ExceptionFactory.exceptionFactory();
    }
    
    public static <T> Factory<T> nullFactory() {
        return ConstantFactory.constantFactory((T)null);
    }
    
    public static <T> Factory<T> constantFactory(final T constantToReturn) {
        return ConstantFactory.constantFactory(constantToReturn);
    }
    
    public static <T> Factory<T> prototypeFactory(final T prototype) {
        return PrototypeFactory.prototypeFactory(prototype);
    }
    
    public static <T> Factory<T> instantiateFactory(final Class<T> classToInstantiate) {
        return InstantiateFactory.instantiateFactory(classToInstantiate, null, null);
    }
    
    public static <T> Factory<T> instantiateFactory(final Class<T> classToInstantiate, final Class<?>[] paramTypes, final Object[] args) {
        return InstantiateFactory.instantiateFactory(classToInstantiate, paramTypes, args);
    }
}
