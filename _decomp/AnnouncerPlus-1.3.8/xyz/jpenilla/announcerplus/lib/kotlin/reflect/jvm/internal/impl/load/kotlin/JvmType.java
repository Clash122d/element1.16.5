// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

public abstract class JvmType
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static final Primitive BOOLEAN;
    @NotNull
    private static final Primitive CHAR;
    @NotNull
    private static final Primitive BYTE;
    @NotNull
    private static final Primitive SHORT;
    @NotNull
    private static final Primitive INT;
    @NotNull
    private static final Primitive FLOAT;
    @NotNull
    private static final Primitive LONG;
    @NotNull
    private static final Primitive DOUBLE;
    
    private JvmType() {
    }
    
    @NotNull
    @Override
    public String toString() {
        return JvmTypeFactoryImpl.INSTANCE.toString(this);
    }
    
    public static final /* synthetic */ Primitive access$getBOOLEAN$cp() {
        return JvmType.BOOLEAN;
    }
    
    public static final /* synthetic */ Primitive access$getCHAR$cp() {
        return JvmType.CHAR;
    }
    
    public static final /* synthetic */ Primitive access$getBYTE$cp() {
        return JvmType.BYTE;
    }
    
    public static final /* synthetic */ Primitive access$getSHORT$cp() {
        return JvmType.SHORT;
    }
    
    public static final /* synthetic */ Primitive access$getINT$cp() {
        return JvmType.INT;
    }
    
    public static final /* synthetic */ Primitive access$getFLOAT$cp() {
        return JvmType.FLOAT;
    }
    
    public static final /* synthetic */ Primitive access$getLONG$cp() {
        return JvmType.LONG;
    }
    
    public static final /* synthetic */ Primitive access$getDOUBLE$cp() {
        return JvmType.DOUBLE;
    }
    
    static {
        Companion = new Companion(null);
        BOOLEAN = new Primitive(JvmPrimitiveType.BOOLEAN);
        CHAR = new Primitive(JvmPrimitiveType.CHAR);
        BYTE = new Primitive(JvmPrimitiveType.BYTE);
        SHORT = new Primitive(JvmPrimitiveType.SHORT);
        INT = new Primitive(JvmPrimitiveType.INT);
        FLOAT = new Primitive(JvmPrimitiveType.FLOAT);
        LONG = new Primitive(JvmPrimitiveType.LONG);
        DOUBLE = new Primitive(JvmPrimitiveType.DOUBLE);
    }
    
    public static final class Primitive extends JvmType
    {
        @Nullable
        private final JvmPrimitiveType jvmPrimitiveType;
        
        public Primitive(@Nullable final JvmPrimitiveType jvmPrimitiveType) {
            super(null);
            this.jvmPrimitiveType = jvmPrimitiveType;
        }
        
        @Nullable
        public final JvmPrimitiveType getJvmPrimitiveType() {
            return this.jvmPrimitiveType;
        }
    }
    
    public static final class Object extends JvmType
    {
        @NotNull
        private final String internalName;
        
        public Object(@NotNull final String internalName) {
            Intrinsics.checkNotNullParameter(internalName, "internalName");
            super(null);
            this.internalName = internalName;
        }
        
        @NotNull
        public final String getInternalName() {
            return this.internalName;
        }
    }
    
    public static final class Array extends JvmType
    {
        @NotNull
        private final JvmType elementType;
        
        public Array(@NotNull final JvmType elementType) {
            Intrinsics.checkNotNullParameter(elementType, "elementType");
            super(null);
            this.elementType = elementType;
        }
        
        @NotNull
        public final JvmType getElementType() {
            return this.elementType;
        }
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Primitive getBOOLEAN$descriptors_jvm() {
            return JvmType.access$getBOOLEAN$cp();
        }
        
        @NotNull
        public final Primitive getCHAR$descriptors_jvm() {
            return JvmType.access$getCHAR$cp();
        }
        
        @NotNull
        public final Primitive getBYTE$descriptors_jvm() {
            return JvmType.access$getBYTE$cp();
        }
        
        @NotNull
        public final Primitive getSHORT$descriptors_jvm() {
            return JvmType.access$getSHORT$cp();
        }
        
        @NotNull
        public final Primitive getINT$descriptors_jvm() {
            return JvmType.access$getINT$cp();
        }
        
        @NotNull
        public final Primitive getFLOAT$descriptors_jvm() {
            return JvmType.access$getFLOAT$cp();
        }
        
        @NotNull
        public final Primitive getLONG$descriptors_jvm() {
            return JvmType.access$getLONG$cp();
        }
        
        @NotNull
        public final Primitive getDOUBLE$descriptors_jvm() {
            return JvmType.access$getDOUBLE$cp();
        }
    }
}
