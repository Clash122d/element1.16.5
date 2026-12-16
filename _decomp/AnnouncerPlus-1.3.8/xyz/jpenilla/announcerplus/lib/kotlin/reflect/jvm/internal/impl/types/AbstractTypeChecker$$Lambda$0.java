// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;

class AbstractTypeChecker$$Lambda$0 implements Function1
{
    private final Collection arg$0;
    private final TypeCheckerState arg$1;
    private final TypeSystemContext arg$2;
    private final SimpleTypeMarker arg$3;
    
    public AbstractTypeChecker$$Lambda$0(final Collection arg$0, final TypeCheckerState arg$2, final TypeSystemContext arg$3, final SimpleTypeMarker arg$4) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
        this.arg$2 = arg$3;
        this.arg$3 = arg$4;
    }
    
    @Override
    public Object invoke(final Object o) {
        return isSubtypeOfForSingleClassifierType$lambda$21$lambda$20(this.arg$0, this.arg$1, this.arg$2, this.arg$3, (TypeCheckerState.ForkPointContext)o);
    }
}
