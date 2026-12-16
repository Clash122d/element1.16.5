// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import org.jetbrains.annotations.NotNull;

public final class JvmFlags
{
    @NotNull
    public static final JvmFlags INSTANCE;
    private static final Flags.BooleanFlagField IS_MOVED_FROM_INTERFACE_COMPANION;
    private static final Flags.BooleanFlagField IS_COMPILED_IN_JVM_DEFAULT_MODE;
    private static final Flags.BooleanFlagField IS_COMPILED_IN_COMPATIBILITY_MODE;
    
    private JvmFlags() {
    }
    
    public final Flags.BooleanFlagField getIS_MOVED_FROM_INTERFACE_COMPANION() {
        return JvmFlags.IS_MOVED_FROM_INTERFACE_COMPANION;
    }
    
    static {
        INSTANCE = new JvmFlags();
        IS_MOVED_FROM_INTERFACE_COMPANION = Flags.FlagField.booleanFirst();
        IS_COMPILED_IN_JVM_DEFAULT_MODE = Flags.FlagField.booleanFirst();
        final JvmFlags instance = JvmFlags.INSTANCE;
        IS_COMPILED_IN_COMPATIBILITY_MODE = Flags.FlagField.booleanAfter(JvmFlags.IS_COMPILED_IN_JVM_DEFAULT_MODE);
    }
}
