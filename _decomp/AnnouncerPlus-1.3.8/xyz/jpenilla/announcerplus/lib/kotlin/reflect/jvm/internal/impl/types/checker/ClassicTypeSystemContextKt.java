// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

public final class ClassicTypeSystemContextKt
{
    private static final UnwrappedType makeDefinitelyNotNullOrNotNullInternal(final UnwrappedType type) {
        return SpecialTypesKt.makeDefinitelyNotNullOrNotNull$default(type, false, 1, null);
    }
}
