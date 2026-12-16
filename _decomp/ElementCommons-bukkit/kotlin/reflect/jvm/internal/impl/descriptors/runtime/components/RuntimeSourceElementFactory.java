// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaElement;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElementFactory;

public final class RuntimeSourceElementFactory implements JavaSourceElementFactory
{
    @NotNull
    public static final RuntimeSourceElementFactory INSTANCE;
    
    private RuntimeSourceElementFactory() {
    }
    
    @NotNull
    @Override
    public JavaSourceElement source(@NotNull final JavaElement javaElement) {
        Intrinsics.checkNotNullParameter(javaElement, "javaElement");
        return new RuntimeSourceElement((ReflectJavaElement)javaElement);
    }
    
    static {
        INSTANCE = new RuntimeSourceElementFactory();
    }
    
    public static final class RuntimeSourceElement implements JavaSourceElement
    {
        @NotNull
        private final ReflectJavaElement javaElement;
        
        public RuntimeSourceElement(@NotNull final ReflectJavaElement javaElement) {
            Intrinsics.checkNotNullParameter(javaElement, "javaElement");
            this.javaElement = javaElement;
        }
        
        @NotNull
        @Override
        public ReflectJavaElement getJavaElement() {
            return this.javaElement;
        }
        
        @NotNull
        @Override
        public String toString() {
            return this.getClass().getName() + ": " + this.getJavaElement();
        }
        
        @NotNull
        @Override
        public SourceFile getContainingFile() {
            final SourceFile no_SOURCE_FILE = SourceFile.NO_SOURCE_FILE;
            Intrinsics.checkNotNullExpressionValue(no_SOURCE_FILE, "NO_SOURCE_FILE");
            return no_SOURCE_FILE;
        }
    }
}
