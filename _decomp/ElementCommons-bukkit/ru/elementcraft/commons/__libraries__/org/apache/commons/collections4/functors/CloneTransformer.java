// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors;

import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.Transformer;

public class CloneTransformer<T> implements Transformer<T, T>
{
    public static final Transformer INSTANCE;
    
    public static <T> Transformer<T, T> cloneTransformer() {
        return CloneTransformer.INSTANCE;
    }
    
    private CloneTransformer() {
    }
    
    @Override
    public T transform(final T input) {
        if (input == null) {
            return null;
        }
        return PrototypeFactory.prototypeFactory(input).create();
    }
    
    static {
        INSTANCE = new CloneTransformer();
    }
}
