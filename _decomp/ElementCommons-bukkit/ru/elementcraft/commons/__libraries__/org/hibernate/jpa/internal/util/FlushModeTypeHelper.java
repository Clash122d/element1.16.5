// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.jpa.internal.util;

import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.FlushModeType;
import ru.elementcraft.commons.__libraries__.org.hibernate.FlushMode;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class FlushModeTypeHelper
{
    private static final Logger log;
    
    private FlushModeTypeHelper() {
    }
    
    public static FlushModeType getFlushModeType(final FlushMode flushMode) {
        if (flushMode == FlushMode.ALWAYS) {
            FlushModeTypeHelper.log.debug("Interpreting Hibernate FlushMode#ALWAYS to JPA FlushModeType#AUTO; may cause problems if relying on FlushMode#ALWAYS-specific behavior");
            return FlushModeType.AUTO;
        }
        if (flushMode == FlushMode.MANUAL) {
            FlushModeTypeHelper.log.debug("Interpreting Hibernate FlushMode#MANUAL to JPA FlushModeType#COMMIT; may cause problems if relying on FlushMode#MANUAL-specific behavior");
            return FlushModeType.COMMIT;
        }
        if (flushMode == FlushMode.COMMIT) {
            return FlushModeType.COMMIT;
        }
        if (flushMode == FlushMode.AUTO) {
            return FlushModeType.AUTO;
        }
        throw new AssertionFailure("unhandled FlushMode " + flushMode);
    }
    
    public static FlushMode getFlushMode(final FlushModeType flushModeType) {
        if (flushModeType == FlushModeType.AUTO) {
            return FlushMode.AUTO;
        }
        if (flushModeType == FlushModeType.COMMIT) {
            return FlushMode.COMMIT;
        }
        throw new AssertionFailure("unhandled FlushModeType " + flushModeType);
    }
    
    public static FlushMode interpretFlushMode(final Object value) {
        if (value == null) {
            return FlushMode.AUTO;
        }
        if (value instanceof FlushMode) {
            return (FlushMode)value;
        }
        if (value instanceof FlushModeType) {
            return getFlushMode((FlushModeType)value);
        }
        if (value instanceof String) {
            return interpretExternalSetting((String)value);
        }
        throw new IllegalArgumentException("Unknown FlushMode source : " + value);
    }
    
    public static FlushMode interpretExternalSetting(final String externalName) {
        if (externalName == null) {
            return null;
        }
        try {
            FlushModeTypeHelper.log.debugf("Attempting to interpret external setting [%s] as FlushMode name", externalName);
            return FlushMode.valueOf(externalName.toUpperCase(Locale.ROOT));
        }
        catch (final IllegalArgumentException e) {
            FlushModeTypeHelper.log.debugf("Attempting to interpret external setting [%s] as FlushModeType name", externalName);
            try {
                return getFlushMode(FlushModeType.valueOf(externalName.toLowerCase(Locale.ROOT)));
            }
            catch (final IllegalArgumentException ex) {
                throw new MappingException("unknown FlushMode : " + externalName);
            }
        }
    }
    
    static {
        log = Logger.getLogger(FlushModeTypeHelper.class);
    }
}
