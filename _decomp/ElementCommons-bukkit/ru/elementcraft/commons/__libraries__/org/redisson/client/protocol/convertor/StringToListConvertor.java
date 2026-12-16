// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

import java.util.ArrayList;
import java.util.List;

public class StringToListConvertor implements Convertor<List<String>>
{
    @Override
    public List<String> convert(final Object obj) {
        final String value = (String)obj;
        final List<String> result = new ArrayList<String>();
        for (final String entry : value.split("\r\n|\n")) {
            result.add(entry);
        }
        return result;
    }
}
