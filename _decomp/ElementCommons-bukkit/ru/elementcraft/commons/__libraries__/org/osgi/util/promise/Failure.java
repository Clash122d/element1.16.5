// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.util.promise;

import ru.elementcraft.commons.__libraries__.org.osgi.annotation.versioning.ConsumerType;

@ConsumerType
public interface Failure
{
    void fail(final Promise<?> p0) throws Exception;
}
