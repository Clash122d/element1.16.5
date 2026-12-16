// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.client;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class Utils
{
    public static ParameterizedType buildParametrizedType(final Type raw, final Type... typeArguments) {
        return new ParameterizedType() {
            @Override
            public Type[] getActualTypeArguments() {
                return typeArguments;
            }
            
            @Override
            public Type getRawType() {
                return raw;
            }
            
            @Override
            public Type getOwnerType() {
                return null;
            }
        };
    }
    
    public static String coverAccessToken(final String token) {
        return String.format("%s...%s", token.substring(0, 3), token.substring(token.length() - 3));
    }
}
