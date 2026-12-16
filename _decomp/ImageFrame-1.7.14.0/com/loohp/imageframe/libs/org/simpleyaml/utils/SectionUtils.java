// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.libs.org.simpleyaml.utils;

import java.util.Iterator;
import com.loohp.imageframe.libs.org.simpleyaml.configuration.ConfigurationSection;
import java.util.Map;

public final class SectionUtils
{
    public static void convertMapsToSections(final Map<?, ?> values, final ConfigurationSection section) {
        if (values == null) {
            return;
        }
        for (final Map.Entry<?, ?> entry : values.entrySet()) {
            final Object keyObject = entry.getKey();
            String key;
            if (keyObject == null) {
                key = "";
            }
            else {
                key = keyObject.toString();
            }
            final Object value = entry.getValue();
            if (value instanceof Map) {
                convertMapsToSections((Map<?, ?>)value, section.createSection(key));
            }
            else {
                section.set(key, value);
            }
        }
    }
}
