// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.beanvalidation;

import ru.elementcraft.commons.__libraries__.org.hibernate.event.service.spi.DuplicationStrategy;

public class DuplicationStrategyImpl implements DuplicationStrategy
{
    public static final DuplicationStrategyImpl INSTANCE;
    
    @Override
    public boolean areMatch(final Object listener, final Object original) {
        return listener.getClass().equals(original.getClass()) && BeanValidationEventListener.class.equals(listener.getClass());
    }
    
    @Override
    public Action getAction() {
        return Action.KEEP_ORIGINAL;
    }
    
    static {
        INSTANCE = new DuplicationStrategyImpl();
    }
}
