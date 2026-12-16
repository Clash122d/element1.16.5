// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\npropertiesConventionUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 propertiesConventionUtil.kt\norg/jetbrains/kotlin/load/java/PropertiesConventionUtilKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n774#2:103\n865#2,2:104\n*S KotlinDebug\n*F\n+ 1 propertiesConventionUtil.kt\norg/jetbrains/kotlin/load/java/PropertiesConventionUtilKt\n*L\n90#1:103\n90#1:104,2\n*E\n" })
public final class PropertiesConventionUtilKt
{
    @Nullable
    public static final Name propertyNameByGetMethodName(@NotNull final Name methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Name name;
        if ((name = propertyNameFromAccessorMethodName$default(methodName, "get", false, null, 12, null)) == null) {
            name = propertyNameFromAccessorMethodName$default(methodName, "is", false, null, 8, null);
        }
        return name;
    }
    
    @Nullable
    public static final Name propertyNameBySetMethodName(@NotNull final Name methodName, final boolean withIsPrefix) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return propertyNameFromAccessorMethodName$default(methodName, "set", false, withIsPrefix ? "is" : null, 4, null);
    }
    
    @NotNull
    public static final List<Name> propertyNamesBySetMethodName(@NotNull final Name methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return CollectionsKt__CollectionsKt.listOfNotNull(new Name[] { propertyNameBySetMethodName(methodName, false), propertyNameBySetMethodName(methodName, true) });
    }
    
    private static final Name propertyNameFromAccessorMethodName(final Name methodName, final String prefix, final boolean removePrefix, final String addPrefix) {
        if (methodName.isSpecial()) {
            return null;
        }
        final String identifier2 = methodName.getIdentifier();
        Intrinsics.checkNotNullExpressionValue(identifier2, "getIdentifier(...)");
        final String identifier = identifier2;
        if (!StringsKt__StringsJVMKt.startsWith$default(identifier, prefix, false, 2, null)) {
            return null;
        }
        if (identifier.length() == prefix.length()) {
            return null;
        }
        final char char1 = identifier.charAt(prefix.length());
        if ('a' <= char1 && char1 < '{') {
            return null;
        }
        if (addPrefix != null) {
            if (_Assertions.ENABLED && !removePrefix) {
                throw new AssertionError((Object)"Assertion failed");
            }
            return Name.identifier(addPrefix + StringsKt__StringsKt.removePrefix(identifier, prefix));
        }
        else {
            if (!removePrefix) {
                return methodName;
            }
            final String name = CapitalizeDecapitalizeKt.decapitalizeSmartForCompiler(StringsKt__StringsKt.removePrefix(identifier, prefix), true);
            if (!Name.isValidIdentifier(name)) {
                return null;
            }
            return Name.identifier(name);
        }
    }
    
    static /* synthetic */ Name propertyNameFromAccessorMethodName$default(final Name methodName, final String prefix, boolean removePrefix, String addPrefix, final int n, final Object o) {
        if ((n & 0x4) != 0x0) {
            removePrefix = true;
        }
        if ((n & 0x8) != 0x0) {
            addPrefix = null;
        }
        return propertyNameFromAccessorMethodName(methodName, prefix, removePrefix, addPrefix);
    }
    
    @NotNull
    public static final List<Name> getPropertyNamesCandidatesByAccessorName(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final String string = name.asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        final String nameAsString = string;
        if (JvmAbi.isGetterName(nameAsString)) {
            return CollectionsKt__CollectionsKt.listOfNotNull(propertyNameByGetMethodName(name));
        }
        if (JvmAbi.isSetterName(nameAsString)) {
            return propertyNamesBySetMethodName(name);
        }
        return BuiltinSpecialProperties.INSTANCE.getPropertyNameCandidatesBySpecialGetterName(name);
    }
}
