// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.injector.bind;

import java.lang.reflect.Parameter;

public interface TypeBind<T>
{
    T extract(final Parameter p0);
}
