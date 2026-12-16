// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.impl;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeSerializer;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonTypeInfo;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanProperty;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.TypeIdResolver;

public class AsExistingPropertyTypeSerializer extends AsPropertyTypeSerializer
{
    public AsExistingPropertyTypeSerializer(final TypeIdResolver idRes, final BeanProperty property, final String propName) {
        super(idRes, property, propName);
    }
    
    @Override
    public AsExistingPropertyTypeSerializer forProperty(final BeanProperty prop) {
        return (this._property == prop) ? this : new AsExistingPropertyTypeSerializer(this._idResolver, prop, this._typePropertyName);
    }
    
    @Override
    public JsonTypeInfo.As getTypeInclusion() {
        return JsonTypeInfo.As.EXISTING_PROPERTY;
    }
}
