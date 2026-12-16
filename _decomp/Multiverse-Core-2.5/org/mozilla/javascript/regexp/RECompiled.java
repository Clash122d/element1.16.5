// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.regexp;

import java.io.Serializable;

class RECompiled implements Serializable
{
    static final long serialVersionUID = -6144956577595844213L;
    final char[] source;
    int parenCount;
    int flags;
    byte[] program;
    int classCount;
    RECharSet[] classList;
    int anchorCh;
    
    RECompiled(final String str) {
        this.anchorCh = -1;
        this.source = str.toCharArray();
    }
}
