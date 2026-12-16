// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import java.util.Collection;

public final class Preconditions
{
    public static void notNull(final Object object) {
        if (object == null) {
            throw new NullPointerException();
        }
    }
    
    public static void notNull(final Object object, final String objectName) {
        if (object == null) {
            throw new NullPointerException(objectName + " cannot be null");
        }
    }
    
    public static void notEmpty(final String string, final String objectName) {
        notNull(string, objectName);
        if (string.isEmpty()) {
            throw new IllegalArgumentException(objectName + " cannot be empty");
        }
    }
    
    public static void notEmpty(final Collection<?> collection, final String objectName) {
        notNull(collection, objectName);
        if (collection.isEmpty()) {
            throw new IllegalArgumentException(objectName + " cannot be empty");
        }
    }
    
    public static void notEmpty(final Object[] array, final String objectName) {
        notNull(array, objectName);
        if (array.length == 0) {
            throw new IllegalArgumentException(objectName + " cannot be empty");
        }
    }
    
    public static void checkArgument(final boolean expression) {
        if (!expression) {
            throw new IllegalArgumentException();
        }
    }
    
    public static void checkArgument(final boolean expression, final String errorMessage) {
        if (!expression) {
            throw new IllegalArgumentException(errorMessage);
        }
    }
    
    public static void checkState(final boolean expression) {
        if (!expression) {
            throw new IllegalStateException();
        }
    }
    
    public static void checkState(final boolean expression, final String errorMessage) {
        if (!expression) {
            throw new IllegalStateException(errorMessage);
        }
    }
    
    public static void checkIndex(final int index, final int size, final String objectName) {
        checkArgument(size >= 0, "size cannot be negative");
        if (index < 0) {
            throw new IndexOutOfBoundsException(objectName + " (" + index + ") cannot be negative");
        }
        if (index >= size) {
            throw new IndexOutOfBoundsException(objectName + " (" + index + ") must be less than size (" + size + ")");
        }
    }
    
    public static void checkArgumentNotAir(final Material material, final String objectName) {
        notNull(material, objectName);
        if (MaterialsHelper.isAir(material)) {
            throw new IllegalArgumentException(objectName + " cannot be " + material);
        }
    }
    
    public static void checkMainThread(final String errorMessage) {
        checkState(Bukkit.isPrimaryThread(), errorMessage);
    }
}
