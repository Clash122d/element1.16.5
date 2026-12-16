// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.util.promise;

import ru.elementcraft.commons.__libraries__.org.osgi.annotation.versioning.ConsumerType;

@ConsumerType
public interface Success<T, R>
{
    Promise<R> call(final Promise<T> p0) throws Exception;
}
