// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.util;

import lonelibs.com.alibaba.fastjson2.JSON;
import java.lang.reflect.Type;

public class MultiType implements Type
{
    private final Type[] types;
    
    public MultiType(final Type... types) {
        this.types = types;
    }
    
    public int size() {
        return this.types.length;
    }
    
    public Type getType(final int index) {
        return this.types[index];
    }
    
    @Override
    public String toString() {
        return JSON.toJSONString(this.types);
    }
}
