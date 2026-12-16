// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.nashorn.internal.runtime.regexp;

import java.util.regex.MatchResult;

public interface RegExpMatcher extends MatchResult
{
    boolean search(final int start);
    
    String getInput();
}
