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

public class ShortPrimitiveArrayJavaType extends AbstractArrayJavaType<short[], Short>
{
    public static final ShortPrimitiveArrayJavaType INSTANCE;
    
    private ShortPrimitiveArrayJavaType() {
        this(ShortJavaType.INSTANCE);
    }
    
    protected ShortPrimitiveArrayJavaType(final JavaType<Short> baseDescriptor) {
        super(short[].class, baseDescriptor, new ArrayMutabilityPlan());
    }
    
    public String extractLoggableRepresentation(final short[] value) {
        return (value == null) ? super.extractLoggableRepresentation(null) : Arrays.toString(value);
    }
    
    public boolean areEqual(final short[] one, final short[] another) {
        return Arrays.equals(one, another);
    }
    
    public int extractHashCode(final short[] value) {
        return Arrays.hashCode(value);
    }
    
    public String toString(final short[] value) {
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
    public short[] fromString(final CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        final List<Short> list = new ArrayList<Short>();
        final char lastChar = charSequence.charAt(charSequence.length() - 1);
        final char firstChar = charSequence.charAt(0);
        if (firstChar != '{' || lastChar != '}') {
            throw new IllegalArgumentException("Cannot parse given string into array of strings. First and last character must be { and }");
        }
        int i;
        for (int len = charSequence.length(), elementStart = i = 1; i < len; ++i) {
            final char c = charSequence.charAt(i);
            if (c == ',') {
                list.add(Short.parseShort(charSequence.subSequence(elementStart, i).toString(), 10));
                elementStart = i + 1;
            }
        }
        final short[] result = new short[list.size()];
        for (int j = 0; j < result.length; ++j) {
            result[j] = list.get(j);
        }
        return result;
    }
    
    public <X> X unwrap(final short[] value, final Class<X> type, final WrapperOptions options) {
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
                unwrapped[i] = ((AbstractArrayJavaType<T, Short>)this).getElementJavaType().unwrap(value[i], preferredJavaTypeClass, options);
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
                Array.set(unwrapped2, i, ((AbstractArrayJavaType<T, Short>)this).getElementJavaType().unwrap(value[i], preferredJavaTypeClass, options));
            }
            return (X)unwrapped2;
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> short[] wrap(X value, final WrapperOptions options) {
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
        if (value instanceof short[]) {
            return (short[])(Object)value;
        }
        if (value instanceof byte[]) {
            return (short[])SerializationHelper.deserialize((byte[])(Object)value);
        }
        if (value instanceof BinaryStream) {
            return (short[])SerializationHelper.deserialize(((BinaryStream)value).getBytes());
        }
        if (value.getClass().isArray()) {
            final short[] wrapped = new short[Array.getLength(value)];
            for (int i = 0; i < wrapped.length; ++i) {
                wrapped[i] = ((AbstractArrayJavaType<T, Short>)this).getElementJavaType().wrap(Array.get(value, i), options);
            }
            return wrapped;
        }
        if (value instanceof Short) {
            return new short[] { (short)value };
        }
        if (value instanceof Collection) {
            final Collection<?> collection = (Collection<?>)value;
            final short[] wrapped2 = new short[collection.size()];
            int j = 0;
            for (final Object e : collection) {
                wrapped2[j++] = ((AbstractArrayJavaType<T, Short>)this).getElementJavaType().wrap(e, options);
            }
            return wrapped2;
        }
        throw this.unknownWrap(value.getClass());
    }
    
    static {
        INSTANCE = new ShortPrimitiveArrayJavaType();
    }
    
    private static class ArrayMutabilityPlan implements MutabilityPlan<short[]>
    {
        @Override
        public boolean isMutable() {
            return true;
        }
        
        @Override
        public short[] deepCopy(final short[] value) {
            return (short[])((value == null) ? null : ((short[])value.clone()));
        }
        
        @Override
        public Serializable disassemble(final short[] value, final SharedSessionContract session) {
            return this.deepCopy(value);
        }
        
        @Override
        public short[] assemble(final Serializable cached, final SharedSessionContract session) {
            return this.deepCopy((short[])(Object)cached);
        }
    }
}
