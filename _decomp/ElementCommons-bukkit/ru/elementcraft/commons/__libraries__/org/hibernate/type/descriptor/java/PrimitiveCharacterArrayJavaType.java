// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.CharacterStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.CharacterStream;
import java.io.StringReader;
import java.io.Reader;
import java.sql.Clob;
import java.sql.NClob;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.util.Arrays;
import java.util.Comparator;

public class PrimitiveCharacterArrayJavaType extends AbstractClassJavaType<char[]>
{
    public static final PrimitiveCharacterArrayJavaType INSTANCE;
    
    protected PrimitiveCharacterArrayJavaType() {
        super(char[].class, ArrayMutabilityPlan.INSTANCE, IncomparableComparator.INSTANCE);
    }
    
    @Override
    public String toString(final char[] value) {
        return new String(value);
    }
    
    @Override
    public char[] fromString(final CharSequence string) {
        return string.toString().toCharArray();
    }
    
    @Override
    public boolean areEqual(final char[] one, final char[] another) {
        return one == another || (one != null && another != null && Arrays.equals(one, another));
    }
    
    @Override
    public int extractHashCode(final char[] chars) {
        int hashCode = 1;
        for (final char aChar : chars) {
            hashCode = 31 * hashCode + aChar;
        }
        return hashCode;
    }
    
    @Override
    public <X> X unwrap(final char[] value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (char[].class.isAssignableFrom(type)) {
            return (X)(Object)value;
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)new String(value);
        }
        if (NClob.class.isAssignableFrom(type)) {
            return (X)options.getLobCreator().createNClob(new String(value));
        }
        if (Clob.class.isAssignableFrom(type)) {
            return (X)options.getLobCreator().createClob(new String(value));
        }
        if (Reader.class.isAssignableFrom(type)) {
            return (X)new StringReader(new String(value));
        }
        if (CharacterStream.class.isAssignableFrom(type)) {
            return (X)new CharacterStreamImpl(new String(value));
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> char[] wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof char[]) {
            return (char[])(Object)value;
        }
        if (value instanceof String) {
            return ((String)value).toCharArray();
        }
        if (value instanceof Clob) {
            return DataHelper.extractString((Clob)value).toCharArray();
        }
        if (value instanceof Reader) {
            return DataHelper.extractString((Reader)value).toCharArray();
        }
        if (value instanceof Character) {
            return new char[] { (char)value };
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public <X> char[] coerce(final X value, final JavaType.CoercionContext coercionContext) {
        return this.wrap(value, null);
    }
    
    static {
        INSTANCE = new PrimitiveCharacterArrayJavaType();
    }
}
