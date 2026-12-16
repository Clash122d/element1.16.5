// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.processing.event;

import ru.cwcode.tkach.minedi.utils.Utils;

public class BeanCreatedEvent extends BeanEvent
{
    Object replacement;
    
    public BeanCreatedEvent(final Object bean) {
        super(bean);
        this.replacement = null;
    }
    
    @Override
    public Object getBean() {
        return (this.replacement == null) ? super.getBean() : this.replacement;
    }
    
    @Override
    public String toString() {
        return "BeanCreatedEvent{replacement=" + Utils.getClassNameWithHash(this.replacement) + ",bean=" + Utils.getClassNameWithHash(this.getBean());
    }
    
    public Object getReplacement() {
        return this.replacement;
    }
    
    public void setReplacement(final Object replacement) {
        this.replacement = replacement;
    }
}
