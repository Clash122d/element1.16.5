// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping;

import com.google.common.reflect.TypeToken;

public interface ObjectMapperFactory
{
     <T> ObjectMapper<T> getMapper(final Class<T> type) throws ObjectMappingException;
    
    default <T> ObjectMapper<T> getMapper(final TypeToken<T> type) throws ObjectMappingException {
        return this.getMapper((Class<T>)type.getRawType());
    }
}
