// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;

public final class BasicTypeReference<T> implements BindableType<T>, Serializable
{
    private final String name;
    private final Class<T> javaType;
    private final int sqlTypeCode;
    private final BasicValueConverter<T, ?> converter;
    private final boolean forceImmutable;
    
    public BasicTypeReference(final String name, final Class<? extends T> javaType, final int sqlTypeCode) {
        this(name, javaType, sqlTypeCode, null);
    }
    
    public BasicTypeReference(final String name, final Class<? extends T> javaType, final int sqlTypeCode, final BasicValueConverter<T, ?> converter) {
        this(name, javaType, sqlTypeCode, converter, false);
    }
    
    private BasicTypeReference(final String name, final Class<? extends T> javaType, final int sqlTypeCode, final BasicValueConverter<T, ?> converter, final boolean forceImmutable) {
        this.name = name;
        this.javaType = (Class<T>)javaType;
        this.sqlTypeCode = sqlTypeCode;
        this.converter = converter;
        this.forceImmutable = forceImmutable;
    }
    
    public String getName() {
        return this.name;
    }
    
    @Override
    public Class<T> getBindableJavaType() {
        return this.javaType;
    }
    
    public int getSqlTypeCode() {
        return this.sqlTypeCode;
    }
    
    public BasicValueConverter<T, ?> getConverter() {
        return this.converter;
    }
    
    public boolean isForceImmutable() {
        return this.forceImmutable;
    }
    
    public BasicTypeReference<T> asImmutable() {
        return this.forceImmutable ? this : new BasicTypeReference<T>("imm_" + this.name, (Class<? extends T>)this.javaType, this.sqlTypeCode, this.converter, true);
    }
    
    @Override
    public SqmExpressible<T> resolveExpressible(final SessionFactoryImplementor sessionFactory) {
        return (SqmExpressible<T>)sessionFactory.getTypeConfiguration().getBasicTypeRegistry().resolve((BasicTypeReference<Object>)this);
    }
}
