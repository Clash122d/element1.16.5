// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.regexp.joni;

import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.regexp.joni.ast.ConsAltNode;
import com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.regexp.joni.ast.CClassNode;

public final class ApplyCaseFoldArg
{
    final ScanEnvironment env;
    final CClassNode cc;
    ConsAltNode altRoot;
    ConsAltNode tail;
    
    public ApplyCaseFoldArg(final ScanEnvironment env, final CClassNode cc) {
        this.env = env;
        this.cc = cc;
    }
}
