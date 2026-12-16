// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.functors;

import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.Factory;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.collections4.Transformer;

public class FactoryTransformer<I, O> implements Transformer<I, O>, Serializable
{
    private static final long serialVersionUID = -6817674502475353160L;
    private final Factory<? extends O> iFactory;
    
    public static <I, O> Transformer<I, O> factoryTransformer(final Factory<? extends O> factory) {
        if (factory == null) {
            throw new NullPointerException("Factory must not be null");
        }
        return new FactoryTransformer<I, O>(factory);
    }
    
    public FactoryTransformer(final Factory<? extends O> factory) {
        this.iFactory = factory;
    }
    
    @Override
    public O transform(final I input) {
        return (O)this.iFactory.create();
    }
    
    public Factory<? extends O> getFactory() {
        return this.iFactory;
    }
}
