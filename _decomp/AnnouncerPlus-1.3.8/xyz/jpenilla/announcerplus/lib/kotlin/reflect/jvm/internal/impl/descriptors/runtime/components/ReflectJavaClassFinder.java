// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaPackage;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;

public final class ReflectJavaClassFinder implements JavaClassFinder
{
    @NotNull
    private final ClassLoader classLoader;
    
    public ReflectJavaClassFinder(@NotNull final ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.classLoader = classLoader;
    }
    
    @Nullable
    @Override
    public JavaClass findClass(@NotNull final Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        final ClassId classId = request.getClassId();
        final FqName packageFqName = classId.getPackageFqName();
        final String string = classId.getRelativeClassName().asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        final String relativeClassName = StringsKt__StringsJVMKt.replace$default(string, '.', '$', false, 4, null);
        final String name = packageFqName.isRoot() ? relativeClassName : (packageFqName.asString() + '.' + relativeClassName);
        final Class klass = ReflectJavaClassFinderKt.tryLoadClass(this.classLoader, name);
        return (klass != null) ? ((JavaClass)new ReflectJavaClass(klass)) : null;
    }
    
    @Nullable
    @Override
    public JavaPackage findPackage(@NotNull final FqName fqName, final boolean mayHaveAnnotations) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return new ReflectJavaPackage(fqName);
    }
    
    @Nullable
    @Override
    public Set<String> knownClassNamesInPackage(@NotNull final FqName packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        return null;
    }
}
