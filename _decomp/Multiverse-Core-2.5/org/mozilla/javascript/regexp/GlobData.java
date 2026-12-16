// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.regexp;

import org.mozilla.javascript.Function;
import org.mozilla.javascript.Scriptable;

final class GlobData
{
    int mode;
    boolean global;
    String str;
    Scriptable arrayobj;
    Function lambda;
    String repstr;
    int dollar;
    StringBuilder charBuf;
    int leftIndex;
    
    GlobData() {
        this.dollar = -1;
    }
}
