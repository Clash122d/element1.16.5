// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import org.jetbrains.annotations.Nullable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.KotlinMetadataFinder;

public interface KotlinClassFinder extends KotlinMetadataFinder
{
    @Nullable
    Result findKotlinClassOrContent(@NotNull final ClassId p0, @NotNull final JvmMetadataVersion p1);
    
    @Nullable
    Result findKotlinClassOrContent(@NotNull final JavaClass p0, @NotNull final JvmMetadataVersion p1);
    
    public abstract static class Result
    {
        private Result() {
        }
        
        @Nullable
        public final KotlinJvmBinaryClass toKotlinJvmBinaryClass() {
            final KotlinClass kotlinClass = (this instanceof KotlinClass) ? ((KotlinClass)this) : null;
            return (kotlinClass != null) ? kotlinClass.getKotlinJvmBinaryClass() : null;
        }
        
        public static final class KotlinClass extends Result
        {
            @NotNull
            private final KotlinJvmBinaryClass kotlinJvmBinaryClass;
            @Nullable
            private final byte[] byteContent;
            
            public KotlinClass(@NotNull final KotlinJvmBinaryClass kotlinJvmBinaryClass, @Nullable final byte[] byteContent) {
                Intrinsics.checkNotNullParameter(kotlinJvmBinaryClass, "kotlinJvmBinaryClass");
                super(null);
                this.kotlinJvmBinaryClass = kotlinJvmBinaryClass;
                this.byteContent = byteContent;
            }
            
            @NotNull
            public final KotlinJvmBinaryClass getKotlinJvmBinaryClass() {
                return this.kotlinJvmBinaryClass;
            }
        }
        
        public static final class ClassFileContent extends Result
        {
            @NotNull
            private final byte[] content;
            
            @NotNull
            public final byte[] getContent() {
                return this.content;
            }
        }
    }
}
