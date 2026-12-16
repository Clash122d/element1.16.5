// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3;

public class ClassPathUtils
{
    public static String toFullyQualifiedName(final Class<?> clazz, final String s) {
        Validate.notNull(clazz, "context", new Object[0]);
        Validate.notNull(s, "resourceName", new Object[0]);
        return toFullyQualifiedName(clazz.getPackage(), s);
    }
    
    public static String toFullyQualifiedName(final Package package1, final String str) {
        Validate.notNull(package1, "context", new Object[0]);
        Validate.notNull(str, "resourceName", new Object[0]);
        return package1.getName() + "." + str;
    }
    
    public static String toFullyQualifiedPath(final Class<?> clazz, final String s) {
        Validate.notNull(clazz, "context", new Object[0]);
        Validate.notNull(s, "resourceName", new Object[0]);
        return toFullyQualifiedPath(clazz.getPackage(), s);
    }
    
    public static String toFullyQualifiedPath(final Package package1, final String str) {
        Validate.notNull(package1, "context", new Object[0]);
        Validate.notNull(str, "resourceName", new Object[0]);
        return package1.getName().replace('.', '/') + "/" + str;
    }
}
