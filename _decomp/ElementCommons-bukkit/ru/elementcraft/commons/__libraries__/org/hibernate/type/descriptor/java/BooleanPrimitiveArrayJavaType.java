// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import java.util.Iterator;
import java.util.Collection;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.BinaryStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.BinaryStream;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.SerializationHelper;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.List;
import java.util.ArrayList;
import java.util.Arrays;

public class BooleanPrimitiveArrayJavaType extends AbstractArrayJavaType<boolean[], Boolean>
{
    public static final BooleanPrimitiveArrayJavaType INSTANCE;
    
    private BooleanPrimitiveArrayJavaType() {
        this(BooleanJavaType.INSTANCE);
    }
    
    protected BooleanPrimitiveArrayJavaType(final JavaType<Boolean> baseDescriptor) {
        super(boolean[].class, baseDescriptor, new ArrayMutabilityPlan());
    }
    
    public String extractLoggableRepresentation(final boolean[] value) {
        return (value == null) ? super.extractLoggableRepresentation(null) : Arrays.toString(value);
    }
    
    public boolean areEqual(final boolean[] one, final boolean[] another) {
        return Arrays.equals(one, another);
    }
    
    public int extractHashCode(final boolean[] value) {
        return Arrays.hashCode(value);
    }
    
    public String toString(final boolean[] value) {
        if (value == null) {
            return null;
        }
        final StringBuilder sb = new StringBuilder();
        sb.append('{');
        sb.append(value[0]);
        for (int i = 1; i < value.length; ++i) {
            sb.append(value[i]);
            sb.append(',');
        }
        sb.append('}');
        return sb.toString();
    }
    
    @Override
    public boolean[] fromString(final CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        final List<Boolean> list = new ArrayList<Boolean>();
        final char lastChar = charSequence.charAt(charSequence.length() - 1);
        final char firstChar = charSequence.charAt(0);
        if (firstChar != '{' || lastChar != '}') {
            throw new IllegalArgumentException("Cannot parse given string into array of strings. First and last character must be { and }");
        }
        int i;
        for (int len = charSequence.length(), elementStart = i = 1; i < len; ++i) {
            final char c = charSequence.charAt(i);
            if (c == ',') {
                list.add(Boolean.parseBoolean(charSequence.subSequence(elementStart, i).toString()));
                elementStart = i + 1;
            }
        }
        final boolean[] result = new boolean[list.size()];
        for (int j = 0; j < result.length; ++j) {
            result[j] = list.get(j);
        }
        return result;
    }
    
    public <X> X unwrap(final boolean[] value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (type.isInstance(value)) {
            return (X)(Object)value;
        }
        if (Object[].class.isAssignableFrom(type)) {
            final Class<?> preferredJavaTypeClass = type.getComponentType();
            final Object[] unwrapped = (Object[])Array.newInstance(preferredJavaTypeClass, value.length);
            for (int i = 0; i < value.length; ++i) {
                unwrapped[i] = ((AbstractArrayJavaType<T, Boolean>)this).getElementJavaType().unwrap(value[i], preferredJavaTypeClass, options);
            }
            return (X)unwrapped;
        }
        if (type == byte[].class) {
            return (X)(Object)SerializationHelper.serialize(value);
        }
        if (type == BinaryStream.class) {
            return (X)new BinaryStreamImpl(SerializationHelper.serialize(value));
        }
        if (type.isArray()) {
            final Class<?> preferredJavaTypeClass = type.getComponentType();
            final Object unwrapped2 = Array.newInstance(preferredJavaTypeClass, value.length);
            for (int i = 0; i < value.length; ++i) {
                Array.set(unwrapped2, i, ((AbstractArrayJavaType<T, Boolean>)this).getElementJavaType().unwrap(value[i], preferredJavaTypeClass, options));
            }
            return (X)unwrapped2;
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> boolean[] wrap(X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof java.sql.Array) {
            try {
                value = (X)((java.sql.Array)value).getArray();
            }
            catch (final SQLException ex) {
                throw new HibernateException(ex);
            }
        }
        if (value instanceof boolean[]) {
            return (boolean[])(Object)value;
        }
        if (value instanceof byte[]) {
            return (boolean[])SerializationHelper.deserialize((byte[])(Object)value);
        }
        if (value instanceof BinaryStream) {
            return (boolean[])SerializationHelper.deserialize(((BinaryStream)value).getBytes());
        }
        if (value.getClass().isArray()) {
            final boolean[] wrapped = new boolean[Array.getLength(value)];
            for (int i = 0; i < wrapped.length; ++i) {
                wrapped[i] = ((AbstractArrayJavaType<T, Boolean>)this).getElementJavaType().wrap(Array.get(value, i), options);
            }
            return wrapped;
        }
        if (value instanceof Boolean) {
            return new boolean[] { (boolean)value };
        }
        if (value instanceof Collection) {
            final Collection<?> collection = (Collection<?>)value;
            final boolean[] wrapped2 = new boolean[collection.size()];
            int j = 0;
            for (final Object e : collection) {
                wrapped2[j++] = ((AbstractArrayJavaType<T, Boolean>)this).getElementJavaType().wrap(e, options);
            }
            return wrapped2;
        }
        throw this.unknownWrap(value.getClass());
    }
    
    static {
        INSTANCE = new BooleanPrimitiveArrayJavaType();
    }
    
    private static class ArrayMutabilityPlan implements MutabilityPlan<boolean[]>
    {
        @Override
        public boolean isMutable() {
            return true;
        }
        
        @Override
        public boolean[] deepCopy(final boolean[] value) {
            return (boolean[])((value == null) ? null : ((boolean[])value.clone()));
        }
        
        @Override
        public Serializable disassemble(final boolean[] value, final SharedSessionContract session) {
            return this.deepCopy(value);
        }
        
        @Override
        public boolean[] assemble(final Serializable cached, final SharedSessionContract session) {
            return this.deepCopy((boolean[])(Object)cached);
        }
    }
}
