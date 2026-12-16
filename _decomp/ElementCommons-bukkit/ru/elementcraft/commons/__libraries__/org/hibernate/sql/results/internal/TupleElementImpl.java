// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.TupleElement;

public class TupleElementImpl<E> implements TupleElement<E>
{
    private final Class<? extends E> javaType;
    private final String alias;
    
    public TupleElementImpl(final Class<? extends E> javaType, final String alias) {
        this.javaType = javaType;
        this.alias = alias;
    }
    
    @Override
    public Class<? extends E> getJavaType() {
        return this.javaType;
    }
    
    @Override
    public String getAlias() {
        return this.alias;
    }
}
