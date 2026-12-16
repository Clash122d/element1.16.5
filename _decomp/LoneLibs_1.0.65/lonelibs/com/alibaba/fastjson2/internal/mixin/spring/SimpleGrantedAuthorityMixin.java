// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.internal.mixin.spring;

import lonelibs.com.alibaba.fastjson2.annotation.JSONCreator;
import lonelibs.com.alibaba.fastjson2.annotation.JSONField;

public class SimpleGrantedAuthorityMixin
{
    @JSONCreator
    public SimpleGrantedAuthorityMixin(@JSONField(name = "authority") final String role) {
    }
}
