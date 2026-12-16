// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.function.impl;

import java.util.function.Function;

public class ToString implements Function
{
    @Override
    public Object apply(final Object o) {
        if (o == null) {
            return null;
        }
        return o.toString();
    }
}
