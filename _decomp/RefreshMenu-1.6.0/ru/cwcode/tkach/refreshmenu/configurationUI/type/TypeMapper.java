// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.configurationUI.type;

import net.kyori.adventure.text.Component;
import java.lang.reflect.Field;

public interface TypeMapper
{
    public static final TypeMapperRegistry registry = new TypeMapperRegistry();
    
    default String getValue(final Object object, final Field field) {
        try {
            return this.getValueRaw(object, field);
        }
        catch (final Exception e) {
            return "null";
        }
    }
    
    default String getValueFancy(final Object object, final Field field) {
        try {
            return this.getValueRaw(object, field);
        }
        catch (final Exception e) {
            return "<gray>\u0417\u043d\u0430\u0447\u0435\u043d\u0438\u0435 \u043d\u0435 \u0437\u0430\u0434\u0430\u043d\u043e";
        }
    }
    
    default String getValueRaw(final Object object, final Field field) throws Exception {
        return field.get(object).toString();
    }
    
    default SetValueResult setValue(final Object object, final Field field, final String value) {
        try {
            this.setValueRaw(object, field, value);
            return SetValueResult.OK;
        }
        catch (final Exception e) {
            return new SetValueResult(e.getMessage());
        }
    }
    
    default void checkNotEmpty(final String value) throws IllegalArgumentException {
        if (value.isEmpty()) {
            throw new IllegalArgumentException("Value is empty");
        }
    }
    
    void setValueRaw(final Object p0, final Field p1, final String p2) throws Exception;
    
    public static class SetValueResult
    {
        static SetValueResult OK;
        String message;
        boolean ok;
        
        public SetValueResult() {
            this.message = null;
            this.ok = true;
        }
        
        public SetValueResult(final String message) {
            this.message = null;
            this.ok = true;
            this.message = message;
            this.ok = false;
        }
        
        public boolean hasMessage() {
            return this.message != null;
        }
        
        public Component getMessage() {
            return (Component)Component.text(this.message);
        }
        
        public boolean isOK() {
            return this.ok;
        }
        
        static {
            SetValueResult.OK = new SetValueResult();
        }
    }
}
