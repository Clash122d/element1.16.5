// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;

public class BasicArrayType<T, E> extends AbstractSingleColumnStandardBasicType<T> implements AdjustableBasicType<T>, BasicPluralType<T, E>
{
    private final BasicType<E> baseDescriptor;
    private final String name;
    
    public BasicArrayType(final BasicType<E> baseDescriptor, final JdbcType arrayJdbcType, final JavaType<T> arrayTypeDescriptor) {
        super(arrayJdbcType, arrayTypeDescriptor);
        this.baseDescriptor = baseDescriptor;
        this.name = baseDescriptor.getName() + "[]";
    }
    
    @Override
    public BasicType<E> getElementType() {
        return this.baseDescriptor;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    protected boolean registerUnderJavaType() {
        return true;
    }
    
    @Override
    public <X> BasicType<X> resolveIndicatedType(final JdbcTypeIndicators indicators, final JavaType<X> domainJtd) {
        return (BasicType<X>)this;
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o.getClass() == BasicArrayType.class && Objects.equals(this.baseDescriptor, ((BasicArrayType)o).baseDescriptor));
    }
    
    @Override
    public int hashCode() {
        return this.baseDescriptor.hashCode();
    }
}
