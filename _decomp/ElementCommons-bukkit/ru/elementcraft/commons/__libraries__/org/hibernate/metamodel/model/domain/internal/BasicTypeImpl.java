// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.CallableStatement;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BasicDomainType;

public class BasicTypeImpl<J> implements BasicDomainType<J>, JdbcMapping, Serializable
{
    private final JavaType<J> javaType;
    private final JdbcType jdbcType;
    
    public BasicTypeImpl(final JavaType<J> javaType, final JdbcType jdbcType) {
        this.javaType = javaType;
        this.jdbcType = jdbcType;
    }
    
    @Override
    public Type.PersistenceType getPersistenceType() {
        return Type.PersistenceType.BASIC;
    }
    
    @Override
    public JavaType<J> getExpressibleJavaType() {
        return this.javaType;
    }
    
    @Override
    public Class<J> getJavaType() {
        return this.getExpressibleJavaType().getJavaTypeClass();
    }
    
    @Override
    public boolean canDoExtraction() {
        return true;
    }
    
    @Override
    public JdbcType getJdbcType() {
        return this.jdbcType;
    }
    
    @Override
    public J extract(final CallableStatement statement, final int paramIndex, final SharedSessionContractImplementor session) throws SQLException {
        return this.jdbcType.getExtractor(this.javaType).extract(statement, paramIndex, session);
    }
    
    @Override
    public J extract(final CallableStatement statement, final String paramName, final SharedSessionContractImplementor session) throws SQLException {
        return this.jdbcType.getExtractor(this.javaType).extract(statement, paramName, session);
    }
    
    @Override
    public JavaType getJavaTypeDescriptor() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public ValueExtractor<?> getJdbcValueExtractor() {
        return this.jdbcType.getExtractor((JavaType<?>)this.javaType);
    }
    
    @Override
    public ValueBinder getJdbcValueBinder() {
        return this.jdbcType.getBinder(this.javaType);
    }
}
