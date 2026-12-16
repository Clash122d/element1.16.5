// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

public final class JvmAbi
{
    @NotNull
    public static final JvmAbi INSTANCE;
    @JvmField
    @NotNull
    public static final FqName JVM_FIELD_ANNOTATION_FQ_NAME;
    @JvmField
    @NotNull
    public static final ClassId JVM_FIELD_ANNOTATION_CLASS_ID;
    @NotNull
    private static final ClassId REFLECTION_FACTORY_IMPL;
    @NotNull
    private static final ClassId REPEATABLE_ANNOTATION_CONTAINER_META_ANNOTATION;
    
    private JvmAbi() {
    }
    
    @NotNull
    public final ClassId getREPEATABLE_ANNOTATION_CONTAINER_META_ANNOTATION() {
        return JvmAbi.REPEATABLE_ANNOTATION_CONTAINER_META_ANNOTATION;
    }
    
    @JvmStatic
    public static final boolean isGetterName(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt__StringsJVMKt.startsWith$default(name, "get", false, 2, null) || StringsKt__StringsJVMKt.startsWith$default(name, "is", false, 2, null);
    }
    
    @JvmStatic
    public static final boolean isSetterName(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return StringsKt__StringsJVMKt.startsWith$default(name, "set", false, 2, null);
    }
    
    @JvmStatic
    @NotNull
    public static final String getterName(@NotNull final String propertyName) {
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        final JvmAbi instance = JvmAbi.INSTANCE;
        return startsWithIsPrefix(propertyName) ? propertyName : ("get" + CapitalizeDecapitalizeKt.capitalizeAsciiOnly(propertyName));
    }
    
    @JvmStatic
    @NotNull
    public static final String setterName(@NotNull final String propertyName) {
        Intrinsics.checkNotNullParameter(propertyName, "propertyName");
        final StringBuilder append = new StringBuilder().append("set");
        final JvmAbi instance = JvmAbi.INSTANCE;
        String str;
        if (startsWithIsPrefix(propertyName)) {
            Intrinsics.checkNotNullExpressionValue(str = propertyName.substring(2), "substring(...)");
        }
        else {
            str = CapitalizeDecapitalizeKt.capitalizeAsciiOnly(propertyName);
        }
        return append.append(str).toString();
    }
    
    @JvmStatic
    public static final boolean startsWithIsPrefix(@NotNull final String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (!StringsKt__StringsJVMKt.startsWith$default(name, "is", false, 2, null)) {
            return false;
        }
        if (name.length() == 2) {
            return false;
        }
        final char c = name.charAt(2);
        return Intrinsics.compare(97, c) > 0 || Intrinsics.compare(c, 122) > 0;
    }
    
    static {
        INSTANCE = new JvmAbi();
        JVM_FIELD_ANNOTATION_FQ_NAME = new FqName("xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField");
        JVM_FIELD_ANNOTATION_CLASS_ID = ClassId.Companion.topLevel(JvmAbi.JVM_FIELD_ANNOTATION_FQ_NAME);
        REFLECTION_FACTORY_IMPL = ClassId.Companion.topLevel(new FqName("xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
        REPEATABLE_ANNOTATION_CONTAINER_META_ANNOTATION = ClassId.Companion.fromString$default(ClassId.Companion, "xyz/jpenilla/announcerplus/lib/kotlin/jvm/internal/RepeatableContainer", false, 2, null);
    }
}
