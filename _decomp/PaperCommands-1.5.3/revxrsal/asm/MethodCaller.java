// 
// Decompiled by Procyon v0.6.0
// 

package revxrsal.asm;

import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface MethodCaller
{
    Object call(@Nullable final Object p0, final Object... p1);
    
    @NotNull
    default BoundMethodCaller bindTo(@Nullable final Object instance) {
        return arguments -> this.call(instance, arguments);
    }
    
    default MethodCaller wrap(@NotNull final Method method) {
        return MethodCallerFactory.createFor(method);
    }
    
    default MethodCaller wrap(@NotNull final Method method, @NotNull final ClassLoader loader) {
        return MethodCallerFactory.createFor(method, loader);
    }
}
