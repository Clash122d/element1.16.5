// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.IdentifierGeneratorHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class VersionValue implements UnsavedValueStrategy
{
    private static final Logger LOG;
    private final Object value;
    public static final VersionValue NULL;
    public static final VersionValue UNDEFINED;
    public static final VersionValue NEGATIVE;
    
    protected VersionValue() {
        this.value = null;
    }
    
    public VersionValue(final Object value) {
        this.value = value;
    }
    
    @Override
    public Boolean isUnsaved(final Object version) throws MappingException {
        VersionValue.LOG.tracev("Version unsaved-value: {0}", this.value);
        return version == null || version.equals(this.value);
    }
    
    @Override
    public Object getDefaultValue(final Object currentValue) {
        return this.value;
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return "version unsaved-value: " + this.value;
    }
    
    static {
        LOG = CoreLogging.logger(VersionValue.class);
        NULL = new VersionValue() {
            @Override
            public Boolean isUnsaved(final Object version) {
                VersionValue.LOG.trace("Version unsaved-value strategy NULL");
                return version == null;
            }
            
            @Override
            public Object getDefaultValue(final Object currentValue) {
                return null;
            }
            
            @Override
            public String toString() {
                return "VERSION_SAVE_NULL";
            }
        };
        UNDEFINED = new VersionValue() {
            @Override
            public Boolean isUnsaved(final Object version) {
                VersionValue.LOG.trace("Version unsaved-value strategy UNDEFINED");
                return (version == null) ? Boolean.TRUE : null;
            }
            
            @Override
            public Object getDefaultValue(final Object currentValue) {
                return currentValue;
            }
            
            @Override
            public String toString() {
                return "VERSION_UNDEFINED";
            }
        };
        NEGATIVE = new VersionValue() {
            @Override
            public Boolean isUnsaved(final Object version) throws MappingException {
                VersionValue.LOG.trace("Version unsaved-value strategy NEGATIVE");
                if (version == null) {
                    return Boolean.TRUE;
                }
                if (version instanceof Number) {
                    return ((Number)version).longValue() < 0L;
                }
                throw new MappingException("unsaved-value NEGATIVE may only be used with short, int and long types");
            }
            
            @Override
            public Object getDefaultValue(final Object currentValue) {
                return IdentifierGeneratorHelper.getIntegralDataTypeHolder(currentValue.getClass()).initialize(-1L).makeValue();
            }
            
            @Override
            public String toString() {
                return "VERSION_NEGATIVE";
            }
        };
    }
}
