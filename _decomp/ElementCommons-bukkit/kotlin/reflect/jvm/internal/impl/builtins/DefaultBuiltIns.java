// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.Lazy;
import org.jetbrains.annotations.NotNull;

public final class DefaultBuiltIns extends KotlinBuiltIns
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static final Lazy<DefaultBuiltIns> Instance$delegate;
    
    public DefaultBuiltIns(final boolean loadBuiltInsFromCurrentClassLoader) {
        super(new LockBasedStorageManager("DefaultBuiltIns"));
        if (loadBuiltInsFromCurrentClassLoader) {
            this.createBuiltInsModule(false);
        }
    }
    
    private static final DefaultBuiltIns Instance_delegate$lambda$0() {
        return new DefaultBuiltIns(false, 1, null);
    }
    
    public DefaultBuiltIns() {
        this(false, 1, null);
    }
    
    public static final /* synthetic */ Lazy access$getInstance$delegate$cp() {
        return DefaultBuiltIns.Instance$delegate;
    }
    
    static {
        Companion = new Companion(null);
        Instance$delegate = LazyKt__LazyJVMKt.lazy((Function0<? extends DefaultBuiltIns>)DefaultBuiltIns$$Lambda$0.INSTANCE);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final DefaultBuiltIns getInstance() {
            return DefaultBuiltIns.access$getInstance$delegate$cp().getValue();
        }
    }
}
