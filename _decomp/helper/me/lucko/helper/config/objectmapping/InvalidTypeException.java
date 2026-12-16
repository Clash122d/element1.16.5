// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping;

import com.google.common.reflect.TypeToken;

public class InvalidTypeException extends ObjectMappingException
{
    public static final long serialVersionUID = 6063916638575438044L;
    
    public InvalidTypeException(final TypeToken<?> received) {
        super("Invalid type presented to serializer: " + received);
    }
}
