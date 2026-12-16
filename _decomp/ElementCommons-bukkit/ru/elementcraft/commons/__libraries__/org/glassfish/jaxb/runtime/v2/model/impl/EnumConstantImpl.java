// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.model.impl;

import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.EnumLeafInfo;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.v2.model.core.EnumConstant;

class EnumConstantImpl<T, C, F, M> implements EnumConstant<T, C>
{
    protected final String lexical;
    protected final EnumLeafInfoImpl<T, C, F, M> owner;
    protected final String name;
    protected final EnumConstantImpl<T, C, F, M> next;
    
    public EnumConstantImpl(final EnumLeafInfoImpl<T, C, F, M> owner, final String name, final String lexical, final EnumConstantImpl<T, C, F, M> next) {
        this.lexical = lexical;
        this.owner = owner;
        this.name = name;
        this.next = next;
    }
    
    @Override
    public EnumLeafInfo<T, C> getEnclosingClass() {
        return this.owner;
    }
    
    @Override
    public final String getLexicalValue() {
        return this.lexical;
    }
    
    @Override
    public final String getName() {
        return this.name;
    }
}
