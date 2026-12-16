// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.constructor;

import java.util.Iterator;
import ru.cwcode.tkach.minedi.data.BeanData;
import java.util.LinkedList;
import java.util.Deque;
import ru.cwcode.tkach.minedi.DiApplication;

public class BeanConstructors
{
    private final DiApplication application;
    private final Deque<BeanConstructor> constructors;
    
    public BeanConstructors(final DiApplication application) {
        this.constructors = new LinkedList<BeanConstructor>();
        this.application = application;
    }
    
    public <T> T construct(final Class<T> clazz, final BeanData data) {
        for (final BeanConstructor constructor : this.constructors) {
            final T constructed = constructor.construct(clazz, data, this.application);
            if (constructed != null) {
                return constructed;
            }
        }
        return null;
    }
    
    public DiApplication getApplication() {
        return this.application;
    }
    
    public Deque<BeanConstructor> getConstructors() {
        return this.constructors;
    }
}
