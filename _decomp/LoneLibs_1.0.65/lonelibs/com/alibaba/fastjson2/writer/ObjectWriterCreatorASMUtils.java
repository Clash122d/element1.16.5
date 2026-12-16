// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.alibaba.fastjson2.writer;

import lonelibs.com.alibaba.fastjson2.internal.asm.ASMUtils;
import lonelibs.com.alibaba.fastjson2.util.JDKUtils;

final class ObjectWriterCreatorASMUtils
{
    static final String TYPE_UNSAFE_UTILS;
    
    static {
        TYPE_UNSAFE_UTILS = ASMUtils.type(JDKUtils.class);
    }
}
