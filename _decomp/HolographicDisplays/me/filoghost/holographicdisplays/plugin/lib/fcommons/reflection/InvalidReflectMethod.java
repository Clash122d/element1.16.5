// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.fcommons.reflection;

public class InvalidReflectMethod<T> implements ReflectMethod<T>
{
    private final Class<?> declaringClass;
    private final String methodName;
    private final ReflectiveOperationException error;
    
    protected InvalidReflectMethod(final Class<?> declaringClass, final String methodName, final Throwable error) {
        this.declaringClass = declaringClass;
        this.methodName = methodName;
        if (error instanceof ReflectiveOperationException) {
            this.error = (ReflectiveOperationException)error;
        }
        else {
            this.error = new ReflectiveOperationException(error);
        }
    }
    
    @Override
    public T invoke(final Object instance, final Object... args) throws ReflectiveOperationException {
        throw this.error;
    }
    
    @Override
    public T invokeStatic(final Object... args) throws ReflectiveOperationException {
        throw this.error;
    }
    
    @Override
    public boolean isValid() {
        return false;
    }
    
    @Override
    public String getName() {
        return this.methodName;
    }
    
    @Override
    public Class<?> getDeclaringClass() {
        return this.declaringClass;
    }
}
