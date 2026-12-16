// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Arrays;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import org.jetbrains.annotations.NotNull;

public interface JavaClassFinder
{
    @Nullable
    JavaClass findClass(@NotNull final Request p0);
    
    @Nullable
    JavaPackage findPackage(@NotNull final FqName p0, final boolean p1);
    
    @Nullable
    Set<String> knownClassNamesInPackage(@NotNull final FqName p0);
    
    public static final class Request
    {
        @NotNull
        private final ClassId classId;
        @Nullable
        private final byte[] previouslyFoundClassFileContent;
        @Nullable
        private final JavaClass outerClass;
        
        public Request(@NotNull final ClassId classId, @Nullable final byte[] previouslyFoundClassFileContent, @Nullable final JavaClass outerClass) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            this.classId = classId;
            this.previouslyFoundClassFileContent = previouslyFoundClassFileContent;
            this.outerClass = outerClass;
        }
        
        @NotNull
        public final ClassId getClassId() {
            return this.classId;
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Request(classId=" + this.classId + ", previouslyFoundClassFileContent=" + Arrays.toString(this.previouslyFoundClassFileContent) + ", outerClass=" + this.outerClass + ')';
        }
        
        @Override
        public int hashCode() {
            int result = this.classId.hashCode();
            result = result * 31 + ((this.previouslyFoundClassFileContent == null) ? 0 : Arrays.hashCode(this.previouslyFoundClassFileContent));
            result = result * 31 + ((this.outerClass == null) ? 0 : this.outerClass.hashCode());
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Request)) {
                return false;
            }
            final Request request = (Request)other;
            return Intrinsics.areEqual(this.classId, request.classId) && Intrinsics.areEqual(this.previouslyFoundClassFileContent, request.previouslyFoundClassFileContent) && Intrinsics.areEqual(this.outerClass, request.outerClass);
        }
    }
}
