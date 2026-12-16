// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.injector;

import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.command.Invocation;

public class InvokeContext<CONTEXT>
{
    private final Invocation<CONTEXT> invocation;
    private final List<Object> injectable;
    
    public InvokeContext(final Invocation<CONTEXT> invocation, final List<Object> injectable) {
        this.injectable = new ArrayList<Object>();
        this.invocation = invocation;
        this.injectable.addAll(injectable);
    }
    
    public Invocation<CONTEXT> getInvocation() {
        return this.invocation;
    }
    
    public List<Object> getInjectable() {
        return Collections.unmodifiableList((List<?>)this.injectable);
    }
}
