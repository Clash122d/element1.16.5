// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

public interface SupertypeLoopChecker
{
    @NotNull
    Collection<KotlinType> findLoopsInSupertypesAndDisconnect(@NotNull final TypeConstructor p0, @NotNull final Collection<? extends KotlinType> p1, @NotNull final Function1<? super TypeConstructor, ? extends Iterable<? extends KotlinType>> p2, @NotNull final Function1<? super KotlinType, Unit> p3);
    
    public static final class EMPTY implements SupertypeLoopChecker
    {
        @NotNull
        public static final EMPTY INSTANCE;
        
        private EMPTY() {
        }
        
        @NotNull
        @Override
        public Collection<KotlinType> findLoopsInSupertypesAndDisconnect(@NotNull final TypeConstructor currentTypeConstructor, @NotNull final Collection<? extends KotlinType> superTypes, @NotNull final Function1<? super TypeConstructor, ? extends Iterable<? extends KotlinType>> neighbors, @NotNull final Function1<? super KotlinType, Unit> reportLoop) {
            Intrinsics.checkNotNullParameter(currentTypeConstructor, "currentTypeConstructor");
            Intrinsics.checkNotNullParameter(superTypes, "superTypes");
            Intrinsics.checkNotNullParameter(neighbors, "neighbors");
            Intrinsics.checkNotNullParameter(reportLoop, "reportLoop");
            return (Collection<KotlinType>)superTypes;
        }
        
        static {
            INSTANCE = new EMPTY();
        }
    }
}
