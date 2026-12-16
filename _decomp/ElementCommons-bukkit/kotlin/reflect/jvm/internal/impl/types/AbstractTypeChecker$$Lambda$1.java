// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeSystemContext;
import kotlin.jvm.functions.Function0;

class AbstractTypeChecker$$Lambda$1 implements Function0
{
    private final TypeCheckerState arg$0;
    private final TypeSystemContext arg$1;
    private final RigidTypeMarker arg$2;
    private final RigidTypeMarker arg$3;
    
    public AbstractTypeChecker$$Lambda$1(final TypeCheckerState arg$0, final TypeSystemContext arg$2, final RigidTypeMarker arg$3, final RigidTypeMarker arg$4) {
        this.arg$0 = arg$0;
        this.arg$1 = arg$2;
        this.arg$2 = arg$3;
        this.arg$3 = arg$4;
    }
    
    @Override
    public Object invoke() {
        return isSubtypeOfForSingleClassifierType$lambda$21$lambda$20$lambda$19(this.arg$0, this.arg$1, this.arg$2, this.arg$3);
    }
}
