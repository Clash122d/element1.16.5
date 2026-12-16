// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

public final class JavaLoadingKt
{
    public static final boolean isObjectMethodInInterface(@NotNull final JavaMember $this$isObjectMethodInInterface) {
        Intrinsics.checkNotNullParameter($this$isObjectMethodInInterface, "<this>");
        return $this$isObjectMethodInInterface.getContainingClass().isInterface() && $this$isObjectMethodInInterface instanceof JavaMethod && isObjectMethod((JavaMethod)$this$isObjectMethodInInterface);
    }
    
    private static final boolean isObjectMethod(final JavaMethod method) {
        final String string = method.getName().asString();
        switch (string.hashCode()) {
            case 147696667: {
                if (!string.equals("hashCode")) {
                    return false;
                }
                break;
            }
            case -1295482945: {
                if (!string.equals("equals")) {
                    return false;
                }
                return isMethodWithOneObjectParameter(method);
            }
            case -1776922004: {
                if (string.equals("toString")) {
                    break;
                }
                return false;
            }
        }
        return method.getValueParameters().isEmpty();
        b = false;
        return b;
    }
    
    private static final boolean isMethodWithOneObjectParameter(final JavaMethod method) {
        final List parameters = method.getValueParameters();
        final JavaValueParameter javaValueParameter = CollectionsKt___CollectionsKt.singleOrNull((List<? extends JavaValueParameter>)parameters);
        final JavaType javaType = (javaValueParameter != null) ? javaValueParameter.getType() : null;
        final JavaClassifierType javaClassifierType = (javaType instanceof JavaClassifierType) ? ((JavaClassifierType)javaType) : null;
        if (javaClassifierType == null) {
            return false;
        }
        final JavaClassifierType type = javaClassifierType;
        final JavaClassifier classifier = type.getClassifier();
        if (classifier instanceof JavaClass) {
            final FqName classFqName = ((JavaClass)classifier).getFqName();
            return classFqName != null && Intrinsics.areEqual(classFqName.asString(), "java.lang.Object");
        }
        return false;
    }
}
