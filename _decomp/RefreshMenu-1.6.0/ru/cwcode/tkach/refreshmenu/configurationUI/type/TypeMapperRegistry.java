// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.configurationUI.type;

import java.util.HashMap;

public class TypeMapperRegistry
{
    HashMap<Class<?>, TypeMapper> mappers;
    EnumTypeMapper enumTypeMapper;
    
    public TypeMapperRegistry() {
        this.mappers = new HashMap<Class<?>, TypeMapper>();
        this.enumTypeMapper = new EnumTypeMapper();
        this.register(String.class, new StringTypeMapper());
        this.register(Boolean.TYPE, new BooleanTypeMapper());
        this.register(Integer.TYPE, new IntegerTypeMapper());
        this.register(Double.TYPE, new DoubleTypeMapper());
    }
    
    public void register(final Class<?> type, final TypeMapper mapper) {
        this.mappers.put(type, mapper);
    }
    
    public boolean hasMapper(final Class<?> type) {
        return this.getMapper(type) != null;
    }
    
    public TypeMapper getMapper(final Class<?> type) {
        final TypeMapper fromMap = this.mappers.get(type);
        if (fromMap != null) {
            return fromMap;
        }
        if (type.isEnum()) {
            return this.enumTypeMapper;
        }
        return null;
    }
}
