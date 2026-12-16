// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.CoreLogging;
import org.checkerframework.dataflow.qual.SideEffectFree;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class IdentifierValue implements UnsavedValueStrategy
{
    private static final Logger LOG;
    private final Object value;
    public static final IdentifierValue ANY;
    public static final IdentifierValue NONE;
    public static final IdentifierValue NULL;
    public static final IdentifierValue UNDEFINED;
    
    protected IdentifierValue() {
        this.value = null;
    }
    
    public IdentifierValue(final Object value) {
        this.value = value;
    }
    
    @Override
    public Boolean isUnsaved(final Object id) {
        IdentifierValue.LOG.tracev("ID unsaved-value: {0}", this.value);
        return id == null || id.equals(this.value);
    }
    
    @Override
    public Object getDefaultValue(final Object currentValue) {
        return this.value;
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return "identifier unsaved-value: " + this.value;
    }
    
    static {
        LOG = CoreLogging.logger(IdentifierValue.class);
        ANY = new IdentifierValue() {
            @Override
            public Boolean isUnsaved(final Object id) {
                IdentifierValue.LOG.trace("ID unsaved-value strategy ANY");
                return Boolean.TRUE;
            }
            
            @Override
            public Object getDefaultValue(final Object currentValue) {
                return currentValue;
            }
            
            @Override
            public String toString() {
                return "SAVE_ANY";
            }
        };
        NONE = new IdentifierValue() {
            @Override
            public Boolean isUnsaved(final Object id) {
                IdentifierValue.LOG.trace("ID unsaved-value strategy NONE");
                return Boolean.FALSE;
            }
            
            @Override
            public Object getDefaultValue(final Object currentValue) {
                return currentValue;
            }
            
            @Override
            public String toString() {
                return "SAVE_NONE";
            }
        };
        NULL = new IdentifierValue() {
            @Override
            public Boolean isUnsaved(final Object id) {
                IdentifierValue.LOG.trace("ID unsaved-value strategy NULL");
                return id == null;
            }
            
            @Override
            public Serializable getDefaultValue(final Object currentValue) {
                return null;
            }
            
            @Override
            public String toString() {
                return "SAVE_NULL";
            }
        };
        UNDEFINED = new IdentifierValue() {
            @Override
            public Boolean isUnsaved(final Object id) {
                IdentifierValue.LOG.trace("ID unsaved-value strategy UNDEFINED");
                return null;
            }
            
            @Override
            public Serializable getDefaultValue(final Object currentValue) {
                return null;
            }
            
            @Override
            public String toString() {
                return "UNDEFINED";
            }
        };
    }
}
