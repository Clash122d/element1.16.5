// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import org.jetbrains.annotations.NotNull;

public interface NewKotlinTypeChecker extends KotlinTypeChecker
{
    @NotNull
    public static final Companion Companion = NewKotlinTypeChecker.Companion.$$INSTANCE;
    
    @NotNull
    KotlinTypeRefiner getKotlinTypeRefiner();
    
    @NotNull
    OverridingUtil getOverridingUtil();
    
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        private static final NewKotlinTypeCheckerImpl Default;
        
        private Companion() {
        }
        
        @NotNull
        public final NewKotlinTypeCheckerImpl getDefault() {
            return Companion.Default;
        }
        
        static {
            $$INSTANCE = new Companion();
            Default = new NewKotlinTypeCheckerImpl(KotlinTypeRefiner.Default.INSTANCE, null, 2, null);
        }
    }
}
