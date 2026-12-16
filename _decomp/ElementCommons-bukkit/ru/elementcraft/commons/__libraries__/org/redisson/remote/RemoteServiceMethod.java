// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.remote;

import java.lang.reflect.Method;

public class RemoteServiceMethod
{
    private final Object bean;
    private final Method method;
    
    public RemoteServiceMethod(final Method method, final Object bean) {
        this.method = method;
        this.bean = bean;
    }
    
    public Object getBean() {
        return this.bean;
    }
    
    public Method getMethod() {
        return this.method;
    }
    
    @Override
    public String toString() {
        return "RemoteServiceMethod{bean=" + this.bean + ", method=" + this.method + '}';
    }
}
