// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.jvm;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;

final class FallbackBuiltIns extends KotlinBuiltIns
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static final KotlinBuiltIns Instance;
    
    private FallbackBuiltIns() {
        super(new LockBasedStorageManager("FallbackBuiltIns"));
        this.createBuiltInsModule(true);
    }
    
    @NotNull
    @Override
    protected PlatformDependentDeclarationFilter.All getPlatformDependentDeclarationFilter() {
        return PlatformDependentDeclarationFilter.All.INSTANCE;
    }
    
    public static final /* synthetic */ KotlinBuiltIns access$getInstance$cp() {
        return FallbackBuiltIns.Instance;
    }
    
    static {
        Companion = new Companion(null);
        Instance = new FallbackBuiltIns();
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final KotlinBuiltIns getInstance() {
            return FallbackBuiltIns.access$getInstance$cp();
        }
    }
}
