// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.resolver;

import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RId;

public class RequiredIdResolver implements RIdResolver<Object>
{
    public static final RequiredIdResolver INSTANCE;
    
    @Override
    public Object resolve(final Class<?> cls, final RId annotation, final String idFieldName, final CommandAsyncExecutor commandAsyncExecutor) {
        throw new IllegalArgumentException("id value is not defined for instance of " + cls);
    }
    
    static {
        INSTANCE = new RequiredIdResolver();
    }
}
