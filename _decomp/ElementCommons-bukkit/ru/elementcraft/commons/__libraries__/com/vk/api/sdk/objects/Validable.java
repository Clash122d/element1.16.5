// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects;

import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.exceptions.RequiredFieldException;
import ru.elementcraft.commons.__libraries__.com.vk.api.sdk.objects.annotations.Required;

public interface Validable
{
    default boolean validateRequired() throws RequiredFieldException, ClassNotFoundException, NoSuchFieldException, IllegalAccessException {
        final Field[] declaredFields2;
        final Field[] declaredFields = declaredFields2 = this.getClass().getDeclaredFields();
        for (final Field field : declaredFields2) {
            final Annotation annotation = field.getAnnotation(Required.class);
            if (annotation != null) {
                final Required required = (Required)annotation;
                if (required.value()) {
                    field.setAccessible(true);
                    if (field.get(this) == null) {
                        throw new RequiredFieldException(this.getClass().getName() + "." + field.getName());
                    }
                }
            }
        }
        return true;
    }
}
