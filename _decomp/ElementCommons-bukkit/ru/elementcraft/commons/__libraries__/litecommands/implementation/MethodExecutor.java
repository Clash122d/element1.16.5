// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.implementation;

import ru.elementcraft.commons.__libraries__.litecommands.injector.InjectCausedException;
import ru.elementcraft.commons.__libraries__.litecommands.handle.LiteException;
import ru.elementcraft.commons.__libraries__.litecommands.injector.InvokeContext;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;
import ru.elementcraft.commons.__libraries__.litecommands.injector.Injector;
import java.lang.reflect.Method;

class MethodExecutor<SENDER>
{
    private final Object instance;
    private final Method method;
    private final Injector<SENDER> injector;
    
    MethodExecutor(final Object instance, final Method method, final Injector<SENDER> injector) {
        this.instance = instance;
        this.method = method;
        this.injector = injector;
    }
    
    Object execute(final Invocation<SENDER> invocation, final List<Object> args) {
        try {
            return this.injector.invokeMethod(this.method, this.instance, new InvokeContext<SENDER>(invocation, args));
        }
        catch (final LiteException liteException) {
            return liteException.getResult();
        }
        catch (final InjectCausedException exception) {
            return exception.getCause();
        }
        catch (final Throwable throwable) {
            return throwable;
        }
    }
}
