// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class NamedBasicTypeImpl<J> extends BasicTypeImpl<J>
{
    private final String name;
    
    public NamedBasicTypeImpl(final JavaType<J> jtd, final JdbcType std, final String name) {
        super(jtd, std);
        this.name = name;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
}
