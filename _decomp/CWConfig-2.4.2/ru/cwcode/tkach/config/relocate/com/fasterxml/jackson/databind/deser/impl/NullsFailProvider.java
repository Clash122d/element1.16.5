// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.impl;

import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JsonMappingException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.exc.InvalidNullException;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.DeserializationContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.util.AccessPattern;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.BeanProperty;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.JavaType;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.PropertyName;
import java.io.Serializable;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.deser.NullValueProvider;

public class NullsFailProvider implements NullValueProvider, Serializable
{
    private static final long serialVersionUID = 1L;
    protected final PropertyName _name;
    protected final JavaType _type;
    
    protected NullsFailProvider(final PropertyName name, final JavaType type) {
        this._name = name;
        this._type = type;
    }
    
    public static NullsFailProvider constructForProperty(final BeanProperty prop) {
        return constructForProperty(prop, prop.getType());
    }
    
    public static NullsFailProvider constructForProperty(final BeanProperty prop, final JavaType type) {
        return new NullsFailProvider(prop.getFullName(), type);
    }
    
    public static NullsFailProvider constructForRootValue(final JavaType t) {
        return new NullsFailProvider(null, t);
    }
    
    @Override
    public AccessPattern getNullAccessPattern() {
        return AccessPattern.DYNAMIC;
    }
    
    @Override
    public Object getNullValue(final DeserializationContext ctxt) throws JsonMappingException {
        throw InvalidNullException.from(ctxt, this._name, this._type);
    }
}
