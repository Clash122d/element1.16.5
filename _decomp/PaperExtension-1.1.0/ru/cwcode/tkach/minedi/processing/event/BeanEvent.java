// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.processing.event;

import ru.cwcode.tkach.minedi.utils.Utils;

public abstract class BeanEvent implements Event
{
    private final Object bean;
    
    public BeanEvent(final Object bean) {
        this.bean = bean;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "{bean=" + Utils.getClassNameWithHash(this.bean);
    }
    
    public Object getBean() {
        return this.bean;
    }
}
