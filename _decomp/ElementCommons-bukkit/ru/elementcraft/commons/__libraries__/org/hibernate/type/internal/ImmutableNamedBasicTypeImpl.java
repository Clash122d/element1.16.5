// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ImmutableMutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.MutabilityPlan;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class ImmutableNamedBasicTypeImpl<J> extends NamedBasicTypeImpl<J>
{
    public ImmutableNamedBasicTypeImpl(final JavaType<J> jtd, final JdbcType std, final String name) {
        super(jtd, std, name);
    }
    
    @Override
    protected MutabilityPlan<J> getMutabilityPlan() {
        return (MutabilityPlan<J>)ImmutableMutabilityPlan.instance();
    }
}
