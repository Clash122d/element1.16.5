// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.WrappedClob;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.CharacterStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.ClobImplementer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.CharacterStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.ClobProxy;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import java.util.Comparator;
import java.sql.Clob;

public class ClobJavaType extends AbstractClassJavaType<Clob>
{
    public static final ClobJavaType INSTANCE;
    
    public ClobJavaType() {
        super(Clob.class, ClobMutabilityPlan.INSTANCE, IncomparableComparator.INSTANCE);
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators indicators) {
        return indicators.isNationalized() ? indicators.getJdbcType(2011) : super.getRecommendedJdbcType(indicators);
    }
    
    @Override
    public String extractLoggableRepresentation(final Clob value) {
        return (value == null) ? "null" : "{clob}";
    }
    
    @Override
    public String toString(final Clob value) {
        return DataHelper.extractString(value);
    }
    
    @Override
    public Clob fromString(final CharSequence string) {
        return ClobProxy.generateProxy(string.toString());
    }
    
    @Override
    public int extractHashCode(final Clob value) {
        return System.identityHashCode(value);
    }
    
    @Override
    public boolean areEqual(final Clob one, final Clob another) {
        return one == another;
    }
    
    @Override
    public Clob getReplacement(final Clob original, final Clob target, final SharedSessionContractImplementor session) {
        return session.getJdbcServices().getJdbcEnvironment().getDialect().getLobMergeStrategy().mergeClob(original, target, session);
    }
    
    @Override
    public <X> X unwrap(final Clob value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        try {
            if (CharacterStream.class.isAssignableFrom(type)) {
                if (value instanceof ClobImplementer) {
                    return (X)((ClobImplementer)value).getUnderlyingStream();
                }
                return (X)new CharacterStreamImpl(DataHelper.extractString(value.getCharacterStream()));
            }
            else if (String.class.isAssignableFrom(type)) {
                if (value instanceof ClobImplementer) {
                    return (X)((ClobImplementer)value).getUnderlyingStream().asString();
                }
                return (X)LobStreamDataHelper.extractString(value.getCharacterStream());
            }
            else {
                if (Clob.class.isAssignableFrom(type)) {
                    return (X)this.getOrCreateClob(value, options);
                }
                if (String.class.isAssignableFrom(type)) {
                    if (value instanceof ClobImplementer) {
                        return (X)((ClobImplementer)value).getUnderlyingStream().asString();
                    }
                    return (X)DataHelper.extractString(value.getCharacterStream());
                }
            }
        }
        catch (final SQLException e) {
            throw new HibernateException("Unable to access clob stream", e);
        }
        throw this.unknownUnwrap(type);
    }
    
    private Clob getOrCreateClob(Clob value, final WrapperOptions options) throws SQLException {
        if (value instanceof WrappedClob) {
            value = ((WrappedClob)value).getWrappedClob();
        }
        if (!options.getDialect().useConnectionToCreateLob()) {
            return value;
        }
        if (value.length() == 0L) {
            return options.getLobCreator().createClob("");
        }
        return options.getLobCreator().createClob(value.getSubString(1L, (int)value.length()));
    }
    
    @Override
    public <X> Clob wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (Clob.class.isAssignableFrom(value.getClass())) {
            return options.getLobCreator().wrap((Clob)value);
        }
        if (String.class.isAssignableFrom(value.getClass())) {
            return options.getLobCreator().createClob((String)value);
        }
        if (Reader.class.isAssignableFrom(value.getClass())) {
            final Reader reader = (Reader)value;
            return options.getLobCreator().createClob(DataHelper.extractString(reader));
        }
        if (String.class.isAssignableFrom(value.getClass())) {
            return options.getLobCreator().createClob((String)value);
        }
        throw this.unknownWrap(value.getClass());
    }
    
    @Override
    public long getDefaultSqlLength(final Dialect dialect, final JdbcType jdbcType) {
        return dialect.getDefaultLobLength();
    }
    
    static {
        INSTANCE = new ClobJavaType();
    }
    
    public static class ClobMutabilityPlan implements MutabilityPlan<Clob>
    {
        public static final ClobMutabilityPlan INSTANCE;
        
        @Override
        public boolean isMutable() {
            return false;
        }
        
        @Override
        public Clob deepCopy(final Clob value) {
            return value;
        }
        
        @Override
        public Serializable disassemble(final Clob value, final SharedSessionContract session) {
            throw new UnsupportedOperationException("Clobs are not cacheable");
        }
        
        @Override
        public Clob assemble(final Serializable cached, final SharedSessionContract session) {
            throw new UnsupportedOperationException("Clobs are not cacheable");
        }
        
        static {
            INSTANCE = new ClobMutabilityPlan();
        }
    }
}
