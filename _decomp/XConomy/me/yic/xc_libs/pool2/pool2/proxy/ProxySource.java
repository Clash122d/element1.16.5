// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.pool2.pool2.proxy;

import me.yic.xc_libs.pool2.pool2.UsageTracking;

interface ProxySource<T>
{
    T createProxy(final T p0, final UsageTracking<T> p1);
    
    T resolveProxy(final T p0);
}
