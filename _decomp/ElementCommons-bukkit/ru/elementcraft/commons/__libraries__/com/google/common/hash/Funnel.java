// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.hash;

import ru.elementcraft.commons.__libraries__.com.google.common.annotations.Beta;
import ru.elementcraft.commons.__libraries__.com.google.errorprone.annotations.DoNotMock;
import java.io.Serializable;

@DoNotMock("Implement with a lambda")
@ElementTypesAreNonnullByDefault
@Beta
public interface Funnel<T> extends Serializable
{
    void funnel(@ParametricNullness final T from, final PrimitiveSink into);
}
