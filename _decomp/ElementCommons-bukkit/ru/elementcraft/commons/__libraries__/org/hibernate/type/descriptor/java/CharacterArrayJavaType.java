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
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AdjustableJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.util.Arrays;
import java.util.Comparator;

public class CharacterArrayJavaType extends AbstractClassJavaType<Character[]>
{
    public static final CharacterArrayJavaType INSTANCE;
    
    public CharacterArrayJavaType() {
        super(Character[].class, ArrayMutabilityPlan.INSTANCE, IncomparableComparator.INSTANCE);
    }
    
    @Override
    public String toString(final Character[] value) {
        return new String(this.unwrapChars(value));
    }
    
    @Override
    public Character[] fromString(final CharSequence string) {
        return this.wrapChars(string.toString().toCharArray());
    }
    
    @Override
    public boolean areEqual(final Character[] one, final Character[] another) {
        return one == another || (one != null && another != null && Arrays.equals(one, another));
    }
    
    @Override
    public int extractHashCode(final Character[] chars) {
        int hashCode = 1;
        for (final Character aChar : chars) {
            hashCode = 31 * hashCode + aChar;
        }
        return hashCode;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators indicators) {
        final JdbcType descriptor = indicators.getJdbcType(indicators.resolveJdbcTypeCode(12));
        return (descriptor instanceof AdjustableJdbcType) ? ((AdjustableJdbcType)descriptor).resolveIndicatedType(indicators, this) : descriptor;
    }
    
    @Override
    public <X> X unwrap(final Character[] value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Character[].class.isAssignableFrom(type)) {
            return (X)(Object)value;
        }
        if (String.class.isAssignableFrom(type)) {
            return (X)new String(this.unwrapChars(value));
        }
        if (NClob.class.isAssignableFrom(type)) {
            return (X)options.getLobCreator().createNClob(new String(this.unwrapChars(value)));
        }
        if (Clob.class.isAssignableFrom(type)) {
            return (X)options.getLobCreator().createClob(new String(this.unwrapChars(value)));
        }
        if (Reader.class.isAssignableFrom(type)) {
            return (X)new StringReader(new String(this.unwrapChars(value)));
        }
        if (CharacterStream.class.isAssignableFrom(type)) {
            return (X)new CharacterStreamImpl(new String(this.unwrapChars(value)));
        }
        throw this.unknownUnwrap(type);
    }
    
    @Override
    public <X> Character[] wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (value instanceof Character[]) {
            return (Character[])(Object)value;
        }
        if (value instanceof String) {
            return this.wrapChars(((String)value).toCharArray());
        }
        if (value instanceof Clob) {
            return this.wrapChars(DataHelper.extractString((Clob)value).toCharArray());
        }
        if (value instanceof Reader) {
            return this.wrapChars(DataHelper.extractString((Reader)value).toCharArray());
        }
        throw this.unknownWrap(value.getClass());
    }
    
    private Character[] wrapChars(final char[] chars) {
        if (chars == null) {
            return null;
        }
        final Character[] result = new Character[chars.length];
        for (int i = 0; i < chars.length; ++i) {
            result[i] = chars[i];
        }
        return result;
    }
    
    private char[] unwrapChars(final Character[] chars) {
        if (chars == null) {
            return null;
        }
        final char[] result = new char[chars.length];
        for (int i = 0; i < chars.length; ++i) {
            result[i] = chars[i];
        }
        return result;
    }
    
    static {
        INSTANCE = new CharacterArrayJavaType();
    }
}
