// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.redisson.api.JsonType;

public class JsonTypeConvertor implements Convertor<JsonType>
{
    @Override
    public JsonType convert(final Object obj) {
        if (obj == null) {
            return null;
        }
        return JsonType.valueOf(obj.toString().toUpperCase(Locale.ENGLISH));
    }
}
