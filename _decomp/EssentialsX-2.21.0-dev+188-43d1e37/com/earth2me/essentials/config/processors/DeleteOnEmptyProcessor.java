// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.config.processors;

import com.earth2me.essentials.libs.configurate.serialize.SerializationException;
import java.util.Collection;
import java.util.Map;
import com.earth2me.essentials.libs.configurate.ConfigurationNode;
import com.earth2me.essentials.libs.configurate.objectmapping.meta.Processor;

public class DeleteOnEmptyProcessor implements Processor<Object>
{
    @Override
    public void process(final Object value, final ConfigurationNode destination) {
        if (value == null) {
            return;
        }
        try {
            if (value instanceof Map && ((Map)value).isEmpty()) {
                destination.set(null);
            }
            else if (value instanceof Collection && ((Collection)value).isEmpty()) {
                destination.set(null);
            }
            else if (value instanceof CharSequence && ((CharSequence)value).length() == 0) {
                destination.set(null);
            }
        }
        catch (final SerializationException e) {
            e.printStackTrace();
        }
    }
}
