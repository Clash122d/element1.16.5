// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.reflectionremapper;

final class NoopReflectionRemapper implements ReflectionRemapper
{
    static NoopReflectionRemapper INSTANCE;
    
    private NoopReflectionRemapper() {
    }
    
    @Override
    public String remapClassName(final String className) {
        return className;
    }
    
    @Override
    public String remapFieldName(final Class<?> holdingClass, final String fieldName) {
        return fieldName;
    }
    
    @Override
    public String remapMethodName(final Class<?> holdingClass, final String methodName, final Class<?>... paramTypes) {
        return methodName;
    }
    
    @Override
    public String remapClassOrArrayName(final String name) {
        return name;
    }
    
    static {
        NoopReflectionRemapper.INSTANCE = new NoopReflectionRemapper();
    }
}
