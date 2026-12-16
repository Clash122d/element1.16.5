// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.processing.event;

import ru.cwcode.tkach.minedi.utils.Utils;

public class BeanDestroyEvent extends BeanEvent implements ApplicationEvent
{
    public BeanDestroyEvent(final Object bean) {
        super(bean);
    }
    
    @Override
    public String toString() {
        return "BeanDestroyEvent{bean=" + Utils.getClassNameWithHash(this.getBean());
    }
}
