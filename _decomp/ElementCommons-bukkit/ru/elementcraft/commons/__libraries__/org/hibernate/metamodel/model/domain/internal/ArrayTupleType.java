// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.ObjectArrayJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.TupleType;

public class ArrayTupleType implements TupleType<Object[]>, ReturnableType<Object[]>, MappingModelExpressible<Object[]>
{
    private final ObjectArrayJavaType javaType;
    private final SqmExpressible<?>[] components;
    
    public ArrayTupleType(final SqmExpressible<?>[] components) {
        this.components = components;
        this.javaType = new ObjectArrayJavaType(getTypeDescriptors(components));
    }
    
    private static JavaType<?>[] getTypeDescriptors(final SqmExpressible<?>[] components) {
        final JavaType<?>[] typeDescriptors = new JavaType[components.length];
        for (int i = 0; i < components.length; ++i) {
            typeDescriptors[i] = components[i].getExpressibleJavaType();
        }
        return typeDescriptors;
    }
    
    @Override
    public int componentCount() {
        return this.components.length;
    }
    
    @Override
    public String getComponentName(final int index) {
        throw new UnsupportedMappingException("Array tuple has no component names");
    }
    
    @Override
    public List<String> getComponentNames() {
        throw new UnsupportedMappingException("Array tuple has no component names");
    }
    
    @Override
    public SqmExpressible<?> get(final int index) {
        return this.components[index];
    }
    
    @Override
    public SqmExpressible<?> get(final String componentName) {
        throw new UnsupportedMappingException("Array tuple has no component names");
    }
    
    @Override
    public JavaType<Object[]> getExpressibleJavaType() {
        return this.javaType;
    }
    
    @Override
    public Type.PersistenceType getPersistenceType() {
        return Type.PersistenceType.EMBEDDABLE;
    }
    
    @Override
    public Class<Object[]> getJavaType() {
        return this.getExpressibleJavaType().getJavaTypeClass();
    }
    
    @Override
    public String toString() {
        return "ArrayTupleType" + Arrays.toString(this.components);
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        throw new UnsupportedOperationException();
    }
}
