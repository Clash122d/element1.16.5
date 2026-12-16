// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.filter;

import lonelibs.com.alibaba.fastjson2.JSONWriter;

public interface PropertyPreFilter extends Filter
{
    boolean process(final JSONWriter p0, final Object p1, final String p2);
}
