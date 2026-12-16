// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;

class TypeIntersector$$Lambda$0 implements Function0
{
    private final Set arg$0;
    
    public TypeIntersector$$Lambda$0(final Set arg$0) {
        this.arg$0 = arg$0;
    }
    
    @Override
    public Object invoke() {
        return intersectTypesWithoutIntersectionType$lambda$6(this.arg$0);
    }
}
