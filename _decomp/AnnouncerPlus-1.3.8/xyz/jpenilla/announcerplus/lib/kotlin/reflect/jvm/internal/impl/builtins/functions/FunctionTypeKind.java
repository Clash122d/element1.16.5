// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.functions;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;

public abstract class FunctionTypeKind
{
    @NotNull
    private final FqName packageFqName;
    @NotNull
    private final String classNamePrefix;
    private final boolean isReflectType;
    @Nullable
    private final ClassId annotationOnInvokeClassId;
    
    public FunctionTypeKind(@NotNull final FqName packageFqName, @NotNull final String classNamePrefix, final boolean isReflectType, @Nullable final ClassId annotationOnInvokeClassId) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(classNamePrefix, "classNamePrefix");
        this.packageFqName = packageFqName;
        this.classNamePrefix = classNamePrefix;
        this.isReflectType = isReflectType;
        this.annotationOnInvokeClassId = annotationOnInvokeClassId;
    }
    
    @NotNull
    public final FqName getPackageFqName() {
        return this.packageFqName;
    }
    
    @NotNull
    public final String getClassNamePrefix() {
        return this.classNamePrefix;
    }
    
    @NotNull
    public final Name numberedClassName(final int arity) {
        final Name identifier = Name.identifier(this.classNamePrefix + arity);
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        return identifier;
    }
    
    @NotNull
    @Override
    public String toString() {
        return new StringBuilder().append(this.packageFqName).append('.').append(this.classNamePrefix).append('N').toString();
    }
    
    public static final class Function extends FunctionTypeKind
    {
        @NotNull
        public static final Function INSTANCE;
        
        private Function() {
            super(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, "Function", false, null);
        }
        
        static {
            INSTANCE = new Function();
        }
    }
    
    public static final class SuspendFunction extends FunctionTypeKind
    {
        @NotNull
        public static final SuspendFunction INSTANCE;
        
        private SuspendFunction() {
            super(StandardNames.COROUTINES_PACKAGE_FQ_NAME, "SuspendFunction", false, null);
        }
        
        static {
            INSTANCE = new SuspendFunction();
        }
    }
    
    public static final class KFunction extends FunctionTypeKind
    {
        @NotNull
        public static final KFunction INSTANCE;
        
        private KFunction() {
            super(StandardNames.KOTLIN_REFLECT_FQ_NAME, "KFunction", true, null);
        }
        
        static {
            INSTANCE = new KFunction();
        }
    }
    
    public static final class KSuspendFunction extends FunctionTypeKind
    {
        @NotNull
        public static final KSuspendFunction INSTANCE;
        
        private KSuspendFunction() {
            super(StandardNames.KOTLIN_REFLECT_FQ_NAME, "KSuspendFunction", true, null);
        }
        
        static {
            INSTANCE = new KSuspendFunction();
        }
    }
}
