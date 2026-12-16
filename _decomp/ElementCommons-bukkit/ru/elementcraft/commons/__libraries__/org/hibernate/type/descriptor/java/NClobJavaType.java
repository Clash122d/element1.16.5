// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import java.io.Reader;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.WrappedNClob;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.internal.CharacterStreamImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.NClobImplementer;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.CharacterStream;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.NClobProxy;
import java.sql.Clob;
import java.util.Comparator;
import java.sql.NClob;

public class NClobJavaType extends AbstractClassJavaType<NClob>
{
    public static final NClobJavaType INSTANCE;
    
    public NClobJavaType() {
        super(NClob.class, NClobMutabilityPlan.INSTANCE, IncomparableComparator.INSTANCE);
    }
    
    @Override
    public String extractLoggableRepresentation(final NClob value) {
        return (value == null) ? "null" : "{nclob}";
    }
    
    @Override
    public String toString(final NClob value) {
        return DataHelper.extractString(value);
    }
    
    @Override
    public NClob fromString(final CharSequence string) {
        return NClobProxy.generateProxy(string.toString());
    }
    
    @Override
    public int extractHashCode(final NClob value) {
        return System.identityHashCode(value);
    }
    
    @Override
    public boolean areEqual(final NClob one, final NClob another) {
        return one == another;
    }
    
    @Override
    public NClob getReplacement(final NClob original, final NClob target, final SharedSessionContractImplementor session) {
        return session.getJdbcServices().getJdbcEnvironment().getDialect().getLobMergeStrategy().mergeNClob(original, target, session);
    }
    
    @Override
    public <X> X unwrap(final NClob value, final Class<X> type, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        try {
            if (CharacterStream.class.isAssignableFrom(type)) {
                if (value instanceof NClobImplementer) {
                    return (X)((NClobImplementer)value).getUnderlyingStream();
                }
                return (X)new CharacterStreamImpl(DataHelper.extractString(value.getCharacterStream()));
            }
            else if (NClob.class.isAssignableFrom(type)) {
                return (X)this.getOrCreateNClob(value, options);
            }
        }
        catch (final SQLException e) {
            throw new HibernateException("Unable to access nclob stream", e);
        }
        throw this.unknownUnwrap(type);
    }
    
    private NClob getOrCreateNClob(NClob value, final WrapperOptions options) throws SQLException {
        if (value instanceof WrappedNClob) {
            value = ((WrappedNClob)value).getWrappedNClob();
        }
        if (!options.getDialect().useConnectionToCreateLob()) {
            return value;
        }
        if (value.length() == 0L) {
            return options.getLobCreator().createNClob("");
        }
        return options.getLobCreator().createNClob(value.getSubString(1L, (int)value.length()));
    }
    
    @Override
    public <X> NClob wrap(final X value, final WrapperOptions options) {
        if (value == null) {
            return null;
        }
        if (NClob.class.isAssignableFrom(value.getClass())) {
            return options.getLobCreator().wrap((NClob)value);
        }
        if (Reader.class.isAssignableFrom(value.getClass())) {
            final Reader reader = (Reader)value;
            return options.getLobCreator().createNClob(DataHelper.extractString(reader));
        }
        throw this.unknownWrap(value.getClass());
    }
    
    static {
        INSTANCE = new NClobJavaType();
    }
    
    public static class NClobMutabilityPlan implements MutabilityPlan<NClob>
    {
        public static final NClobMutabilityPlan INSTANCE;
        
        @Override
        public boolean isMutable() {
            return false;
        }
        
        @Override
        public NClob deepCopy(final NClob value) {
            return value;
        }
        
        @Override
        public Serializable disassemble(final NClob value, final SharedSessionContract session) {
            throw new UnsupportedOperationException("Clobs are not cacheable");
        }
        
        @Override
        public NClob assemble(final Serializable cached, final SharedSessionContract session) {
            throw new UnsupportedOperationException("Clobs are not cacheable");
        }
        
        static {
            INSTANCE = new NClobMutabilityPlan();
        }
    }
}
