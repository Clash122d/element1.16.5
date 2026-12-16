// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.report;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import com.google.common.base.Preconditions;
import org.apache.logging.log4j.Logger;

public class ShallowObjectReport extends DataReport
{
    private static final Logger LOGGER;
    
    public ShallowObjectReport(final String title, final Object object) {
        super(title);
        Preconditions.checkNotNull(object, (Object)"object");
        this.scanClass(object, object.getClass());
    }
    
    void scanClass(final Object object, final Class<?> type) {
        final Field[] declaredFields = type.getDeclaredFields();
        for (int length = declaredFields.length, i = 0; i < length; ++i) {
            final Field field = declaredFields[i];
            if (!Modifier.isStatic(field.getModifiers())) {
                if (field.getAnnotation(Unreported.class) == null) {
                    field.setAccessible(true);
                    try {
                        final Object value = field.get(object);
                        this.append(field.getName(), String.valueOf(value));
                    }
                    catch (final IllegalAccessException e) {
                        ShallowObjectReport.LOGGER.warn("Failed to get value of '" + field.getName() + "' on " + type);
                    }
                }
            }
        }
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
