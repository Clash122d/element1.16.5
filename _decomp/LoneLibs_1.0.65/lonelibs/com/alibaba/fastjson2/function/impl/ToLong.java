// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.function.impl;

import lonelibs.com.alibaba.fastjson2.JSONException;
import java.util.function.Function;

public class ToLong implements Function
{
    final Long defaultValue;
    
    public ToLong(final Long defaultValue) {
        this.defaultValue = defaultValue;
    }
    
    @Override
    public Object apply(final Object o) {
        if (o == null) {
            return this.defaultValue;
        }
        if (o instanceof Boolean) {
            return ((boolean)o) ? 1 : 0;
        }
        if (o instanceof Number) {
            return ((Number)o).longValue();
        }
        throw new JSONException("can not cast to Long " + o.getClass());
    }
}
