// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype;

import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import java.io.Serializable;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;

public abstract class BaseUserTypeSupport<T> implements UserType<T>
{
    private BasicJavaType<T> javaType;
    private JdbcType jdbcType;
    private boolean resolved;
    private ValueExtractor<T> jdbcValueExtractor;
    private ValueBinder<T> jdbcValueBinder;
    
    protected abstract void resolve(final BiConsumer<BasicJavaType<T>, JdbcType> p0);
    
    private void ensureResolved() {
        if (this.resolved) {
            return;
        }
        this.resolve((javaType, jdbcType) -> {
            this.javaType = javaType;
            this.jdbcType = jdbcType;
            this.jdbcValueExtractor = jdbcType.getExtractor((JavaType<T>)javaType);
            this.jdbcValueBinder = jdbcType.getBinder((JavaType<T>)javaType);
            this.resolved = true;
        });
    }
    
    protected JdbcType jdbcType() {
        this.ensureResolved();
        return this.jdbcType;
    }
    
    protected BasicJavaType<T> javaType() {
        this.ensureResolved();
        return this.javaType;
    }
    
    @Override
    public int getSqlType() {
        this.ensureResolved();
        return this.jdbcType.getDdlTypeCode();
    }
    
    @Override
    public Class<T> returnedClass() {
        return this.javaType().getJavaTypeClass();
    }
    
    @Override
    public boolean equals(final T x, final T y) throws HibernateException {
        return this.javaType().areEqual(x, y);
    }
    
    @Override
    public int hashCode(final T x) throws HibernateException {
        return this.javaType().extractHashCode(x);
    }
    
    @Override
    public T nullSafeGet(final ResultSet rs, final int position, final SharedSessionContractImplementor session, final Object owner) throws SQLException {
        this.ensureResolved();
        return this.jdbcValueExtractor.extract(rs, position, session);
    }
    
    @Override
    public void nullSafeSet(final PreparedStatement st, final T value, final int index, final SharedSessionContractImplementor session) throws SQLException {
        this.ensureResolved();
        this.jdbcValueBinder.bind(st, value, index, session);
    }
    
    @Override
    public T deepCopy(final T value) throws HibernateException {
        return this.javaType().getMutabilityPlan().deepCopy(value);
    }
    
    @Override
    public boolean isMutable() {
        return this.javaType().getMutabilityPlan().isMutable();
    }
    
    @Override
    public Serializable disassemble(final T value) throws HibernateException {
        return this.javaType().getMutabilityPlan().disassemble(value, null);
    }
    
    @Override
    public T assemble(final Serializable cached, final Object owner) throws HibernateException {
        return this.javaType().getMutabilityPlan().assemble(cached, null);
    }
}
