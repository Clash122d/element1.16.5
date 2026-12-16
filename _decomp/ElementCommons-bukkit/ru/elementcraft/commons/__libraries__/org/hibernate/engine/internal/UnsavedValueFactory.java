// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.SessionFactory;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.spi.JdbcServices;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionDelegatorBaseImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.VersionValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.VersionJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.PrimitiveJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.IdentifierValue;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.KeyValue;

public class UnsavedValueFactory
{
    public static IdentifierValue getUnsavedIdentifierValue(final KeyValue bootIdMapping, final JavaType<?> idJtd, final Getter getter, final Supplier<?> templateInstanceAccess) {
        final String unsavedValue = bootIdMapping.getNullValue();
        if (unsavedValue == null) {
            if (getter != null && templateInstanceAccess != null) {
                final Object templateInstance = templateInstanceAccess.get();
                final Object defaultValue = getter.get(templateInstance);
                return new IdentifierValue(defaultValue);
            }
            if (idJtd instanceof PrimitiveJavaType) {
                return new IdentifierValue(idJtd.getDefaultValue());
            }
            return IdentifierValue.NULL;
        }
        else {
            if ("null".equals(unsavedValue)) {
                return IdentifierValue.NULL;
            }
            if ("undefined".equals(unsavedValue)) {
                return IdentifierValue.UNDEFINED;
            }
            if ("none".equals(unsavedValue)) {
                return IdentifierValue.NONE;
            }
            if ("any".equals(unsavedValue)) {
                return IdentifierValue.ANY;
            }
            return new IdentifierValue(idJtd.fromString(unsavedValue));
        }
    }
    
    public static <T> VersionValue getUnsavedVersionValue(final KeyValue bootVersionMapping, final VersionJavaType<T> jtd, final Getter getter, final Supplier<?> templateInstanceAccess) {
        final String unsavedValue = bootVersionMapping.getNullValue();
        if (unsavedValue == null) {
            if (getter != null && templateInstanceAccess != null) {
                final Object templateInstance = templateInstanceAccess.get();
                final T defaultValue = (T)getter.get(templateInstance);
                return Versioning.isNullInitialVersion(defaultValue) ? new VersionValue(defaultValue) : VersionValue.UNDEFINED;
            }
            return VersionValue.UNDEFINED;
        }
        else {
            final String s = unsavedValue;
            switch (s) {
                case "undefined": {
                    return VersionValue.UNDEFINED;
                }
                case "null": {
                    return VersionValue.NULL;
                }
                case "negative": {
                    return VersionValue.NEGATIVE;
                }
                default: {
                    throw new MappingException("Could not parse version unsaved-value: " + unsavedValue);
                }
            }
        }
    }
    
    private static SharedSessionDelegatorBaseImpl mockSession(final SessionFactoryImplementor sessionFactory) {
        return new SharedSessionDelegatorBaseImpl(null) {
            @Override
            protected SharedSessionContract delegate() {
                throw new UnsupportedOperationException("Operation not supported");
            }
            
            @Override
            public SessionFactoryImplementor getFactory() {
                return sessionFactory;
            }
            
            @Override
            public SessionFactoryImplementor getSessionFactory() {
                return sessionFactory;
            }
            
            @Override
            public JdbcServices getJdbcServices() {
                return sessionFactory.getJdbcServices();
            }
        };
    }
    
    private UnsavedValueFactory() {
    }
}
