// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public class BeanInjection
{
    private final BeanInjector beanInjector;
    private final DomainResultAssembler valueAssembler;
    
    public BeanInjection(final BeanInjector beanInjector, final DomainResultAssembler valueAssembler) {
        this.beanInjector = beanInjector;
        this.valueAssembler = valueAssembler;
    }
    
    public BeanInjector getBeanInjector() {
        return this.beanInjector;
    }
    
    public DomainResultAssembler getValueAssembler() {
        return this.valueAssembler;
    }
}
