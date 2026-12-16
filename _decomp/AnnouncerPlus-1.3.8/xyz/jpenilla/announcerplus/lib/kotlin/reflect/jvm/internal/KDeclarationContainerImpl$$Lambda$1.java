// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function2;
import java.util.Comparator;

class KDeclarationContainerImpl$$Lambda$1 implements Comparator
{
    private final Function2 arg$0;
    
    public KDeclarationContainerImpl$$Lambda$1(final Function2 arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public int compare(final Object o, final Object o2) {
        return findPropertyDescriptor$lambda$4(this.arg$0, o, o2);
    }
}
