// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public final class Visibilities
{
    @NotNull
    public static final Visibilities INSTANCE;
    @NotNull
    private static final Map<Visibility, Integer> ORDERED_VISIBILITIES;
    @NotNull
    private static final Public DEFAULT_VISIBILITY;
    
    private Visibilities() {
    }
    
    @Nullable
    public final Integer compareLocal$compiler_common(@NotNull final Visibility first, @NotNull final Visibility second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (first == second) {
            return 0;
        }
        final Integer firstIndex = Visibilities.ORDERED_VISIBILITIES.get(first);
        final Integer secondIndex = Visibilities.ORDERED_VISIBILITIES.get(second);
        return (firstIndex == null || secondIndex == null || Intrinsics.areEqual(firstIndex, secondIndex)) ? null : Integer.valueOf(firstIndex - secondIndex);
    }
    
    public final boolean isPrivate(@NotNull final Visibility visibility) {
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        return visibility == Private.INSTANCE || visibility == PrivateToThis.INSTANCE;
    }
    
    static {
        INSTANCE = new Visibilities();
        final Map $this$ORDERED_VISIBILITIES_u24lambda_u240;
        final Map<Object, Object> builder = $this$ORDERED_VISIBILITIES_u24lambda_u240 = MapsKt__MapsJVMKt.createMapBuilder();
        final int n = 0;
        $this$ORDERED_VISIBILITIES_u24lambda_u240.put(PrivateToThis.INSTANCE, 0);
        $this$ORDERED_VISIBILITIES_u24lambda_u240.put(Private.INSTANCE, 0);
        $this$ORDERED_VISIBILITIES_u24lambda_u240.put(Internal.INSTANCE, 1);
        $this$ORDERED_VISIBILITIES_u24lambda_u240.put(Protected.INSTANCE, 1);
        $this$ORDERED_VISIBILITIES_u24lambda_u240.put(Public.INSTANCE, 2);
        ORDERED_VISIBILITIES = MapsKt__MapsJVMKt.build((Map<Visibility, Integer>)builder);
        DEFAULT_VISIBILITY = Public.INSTANCE;
    }
    
    public static final class Private extends Visibility
    {
        @NotNull
        public static final Private INSTANCE;
        
        private Private() {
            super("private", false);
        }
        
        static {
            INSTANCE = new Private();
        }
    }
    
    public static final class PrivateToThis extends Visibility
    {
        @NotNull
        public static final PrivateToThis INSTANCE;
        
        private PrivateToThis() {
            super("private_to_this", false);
        }
        
        @NotNull
        @Override
        public String getInternalDisplayName() {
            return "private/*private to this*/";
        }
        
        static {
            INSTANCE = new PrivateToThis();
        }
    }
    
    public static final class Protected extends Visibility
    {
        @NotNull
        public static final Protected INSTANCE;
        
        private Protected() {
            super("protected", true);
        }
        
        static {
            INSTANCE = new Protected();
        }
    }
    
    public static final class Internal extends Visibility
    {
        @NotNull
        public static final Internal INSTANCE;
        
        private Internal() {
            super("internal", false);
        }
        
        static {
            INSTANCE = new Internal();
        }
    }
    
    public static final class Public extends Visibility
    {
        @NotNull
        public static final Public INSTANCE;
        
        private Public() {
            super("public", true);
        }
        
        static {
            INSTANCE = new Public();
        }
    }
    
    public static final class Local extends Visibility
    {
        @NotNull
        public static final Local INSTANCE;
        
        private Local() {
            super("local", false);
        }
        
        static {
            INSTANCE = new Local();
        }
    }
    
    public static final class Inherited extends Visibility
    {
        @NotNull
        public static final Inherited INSTANCE;
        
        private Inherited() {
            super("inherited", false);
        }
        
        static {
            INSTANCE = new Inherited();
        }
    }
    
    public static final class InvisibleFake extends Visibility
    {
        @NotNull
        public static final InvisibleFake INSTANCE;
        
        private InvisibleFake() {
            super("invisible_fake", false);
        }
        
        static {
            INSTANCE = new InvisibleFake();
        }
    }
    
    public static final class Unknown extends Visibility
    {
        @NotNull
        public static final Unknown INSTANCE;
        
        private Unknown() {
            super("unknown", false);
        }
        
        static {
            INSTANCE = new Unknown();
        }
    }
}
