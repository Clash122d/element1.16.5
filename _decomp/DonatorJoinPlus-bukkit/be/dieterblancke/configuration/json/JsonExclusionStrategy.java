// 
// Decompiled by Procyon v0.6.0
// 

package be.dieterblancke.configuration.json;

import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.com.google.gson.FieldAttributes;
import ru.elementcraft.commons.__libraries__.com.google.gson.ExclusionStrategy;

public class JsonExclusionStrategy implements ExclusionStrategy
{
    public boolean shouldSkipClass(final Class<?> args) {
        return false;
    }
    
    public boolean shouldSkipField(final FieldAttributes attributes) {
        final String fieldName = attributes.getName();
        final Class<?> clazz = attributes.getDeclaringClass();
        return this.isFieldInSuperclass(clazz, fieldName);
    }
    
    private boolean isFieldInSuperclass(final Class<?> subClass, final String fieldName) {
        for (Class<?> superClass = subClass.getSuperclass(); superClass != null; superClass = superClass.getSuperclass()) {
            final Field field = this.getField(superClass, fieldName);
            if (field != null) {
                return true;
            }
        }
        return false;
    }
    
    private Field getField(final Class<?> clazz, final String field) {
        try {
            return clazz.getDeclaredField(field);
        }
        catch (final Exception e) {
            return null;
        }
    }
}
