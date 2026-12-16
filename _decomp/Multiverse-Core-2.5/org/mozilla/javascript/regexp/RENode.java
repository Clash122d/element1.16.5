// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.regexp;

class RENode
{
    byte op;
    RENode next;
    RENode kid;
    RENode kid2;
    int parenIndex;
    int min;
    int max;
    int parenCount;
    boolean greedy;
    int startIndex;
    int kidlen;
    int bmsize;
    int index;
    boolean sense;
    char chr;
    int length;
    int flatIndex;
    
    RENode(final byte op) {
        this.op = op;
    }
}
