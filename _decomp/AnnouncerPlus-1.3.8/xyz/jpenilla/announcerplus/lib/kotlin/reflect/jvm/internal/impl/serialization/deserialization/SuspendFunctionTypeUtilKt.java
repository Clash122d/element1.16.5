// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.CallableId;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;

public final class SuspendFunctionTypeUtilKt
{
    @JvmField
    @NotNull
    public static final FqName KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME;
    @JvmField
    @NotNull
    public static final CallableId KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME_CALLABLE_ID;
    
    static {
        KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME = new FqName("xyz.jpenilla.announcerplus.lib.kotlin.suspend");
        final FqName built_INS_PACKAGE_FQ_NAME = StandardNames.BUILT_INS_PACKAGE_FQ_NAME;
        final Name identifier = Name.identifier("suspend");
        Intrinsics.checkNotNullExpressionValue(identifier, "identifier(...)");
        KOTLIN_SUSPEND_BUILT_IN_FUNCTION_FQ_NAME_CALLABLE_ID = new CallableId(built_INS_PACKAGE_FQ_NAME, identifier);
    }
}
