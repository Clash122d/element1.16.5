// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import java.util.Arrays;
import java.util.Objects;

public class RemoteServiceKey
{
    private final Class<?> serviceInterface;
    private final String methodName;
    private final long[] signature;
    
    public RemoteServiceKey(final Class<?> serviceInterface, final String method, final long[] signature) {
        this.serviceInterface = serviceInterface;
        this.methodName = method;
        this.signature = signature;
    }
    
    public String getMethodName() {
        return this.methodName;
    }
    
    public long[] getSignature() {
        return this.signature;
    }
    
    public Class<?> getServiceInterface() {
        return this.serviceInterface;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final RemoteServiceKey that = (RemoteServiceKey)o;
        return Objects.equals(this.serviceInterface, that.serviceInterface) && Objects.equals(this.methodName, that.methodName) && Objects.deepEquals(this.signature, that.signature);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.serviceInterface, this.methodName, Arrays.hashCode(this.signature));
    }
}
