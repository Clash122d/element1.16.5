// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmOverloads;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin._Assertions;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nClassId.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassId.kt\norg/jetbrains/kotlin/name/ClassId\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 addToStdlib.kt\norg/jetbrains/kotlin/utils/addToStdlib/AddToStdlibKt\n*L\n1#1,141:1\n1#2:142\n226#3:143\n226#3:144\n*S KotlinDebug\n*F\n+ 1 ClassId.kt\norg/jetbrains/kotlin/name/ClassId\n*L\n37#1:143\n47#1:144\n*E\n" })
public final class ClassId
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final FqName packageFqName;
    @NotNull
    private final FqName relativeClassName;
    private final boolean isLocal;
    
    public ClassId(@NotNull final FqName packageFqName, @NotNull final FqName relativeClassName, final boolean isLocal) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(relativeClassName, "relativeClassName");
        this.packageFqName = packageFqName;
        this.relativeClassName = relativeClassName;
        this.isLocal = isLocal;
        final boolean b = !this.relativeClassName.isRoot();
        if (_Assertions.ENABLED && !b) {
            final int n = 0;
            throw new AssertionError((Object)("Class name must not be root: " + this.packageFqName + (this.isLocal ? " (local)" : "")));
        }
    }
    
    @NotNull
    public final FqName getPackageFqName() {
        return this.packageFqName;
    }
    
    @NotNull
    public final FqName getRelativeClassName() {
        return this.relativeClassName;
    }
    
    public final boolean isLocal() {
        return this.isLocal;
    }
    
    public ClassId(@NotNull final FqName packageFqName, @NotNull final Name topLevelName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        Intrinsics.checkNotNullParameter(topLevelName, "topLevelName");
        final FqName topLevel = FqName.topLevel(topLevelName);
        Intrinsics.checkNotNullExpressionValue(topLevel, "topLevel(...)");
        this(packageFqName, topLevel, false);
    }
    
    @NotNull
    public final Name getShortClassName() {
        final Name shortName = this.relativeClassName.shortName();
        Intrinsics.checkNotNullExpressionValue(shortName, "shortName(...)");
        return shortName;
    }
    
    @Nullable
    public final ClassId getOuterClassId() {
        final FqName parent2 = this.relativeClassName.parent();
        Intrinsics.checkNotNullExpressionValue(parent2, "parent(...)");
        final FqName parent = parent2;
        final boolean condition$iv = !parent.isRoot();
        final int $i$f$runIf = 0;
        ClassId classId;
        if (condition$iv) {
            final int n = 0;
            classId = new ClassId(this.packageFqName, parent, this.isLocal);
        }
        else {
            classId = null;
        }
        return classId;
    }
    
    public final boolean isNestedClass() {
        return !this.relativeClassName.parent().isRoot();
    }
    
    @NotNull
    public final ClassId createNestedClassId(@NotNull final Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        final FqName packageFqName = this.packageFqName;
        final FqName child = this.relativeClassName.child(name);
        Intrinsics.checkNotNullExpressionValue(child, "child(...)");
        return new ClassId(packageFqName, child, this.isLocal);
    }
    
    @NotNull
    public final FqName asSingleFqName() {
        return this.packageFqName.isRoot() ? this.relativeClassName : new FqName(this.packageFqName.asString() + '.' + this.relativeClassName.asString());
    }
    
    @NotNull
    public final String asString() {
        String s;
        if (this.packageFqName.isRoot()) {
            s = asString$escapeSlashes(this.relativeClassName);
        }
        else {
            final StringBuilder $this$asString_u24lambda_u243;
            final StringBuilder sb = $this$asString_u24lambda_u243 = new StringBuilder();
            final int n = 0;
            final StringBuilder sb2 = $this$asString_u24lambda_u243;
            final String string = this.packageFqName.asString();
            Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
            sb2.append(StringsKt__StringsJVMKt.replace$default(string, '.', '/', false, 4, null));
            $this$asString_u24lambda_u243.append("/");
            $this$asString_u24lambda_u243.append(asString$escapeSlashes(this.relativeClassName));
            Intrinsics.checkNotNullExpressionValue(s = sb.toString(), "toString(...)");
        }
        return s;
    }
    
    @NotNull
    @Override
    public String toString() {
        return this.packageFqName.isRoot() ? ('/' + this.asString()) : this.asString();
    }
    
    @Override
    public int hashCode() {
        int result = this.packageFqName.hashCode();
        result = result * 31 + this.relativeClassName.hashCode();
        result = result * 31 + Boolean.hashCode(this.isLocal);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClassId)) {
            return false;
        }
        final ClassId classId = (ClassId)other;
        return Intrinsics.areEqual(this.packageFqName, classId.packageFqName) && Intrinsics.areEqual(this.relativeClassName, classId.relativeClassName) && this.isLocal == classId.isLocal;
    }
    
    private static final String asString$escapeSlashes(final FqName $this$asString_u24escapeSlashes) {
        final String string = $this$asString_u24escapeSlashes.asString();
        Intrinsics.checkNotNullExpressionValue(string, "asString(...)");
        final String res = string;
        if (StringsKt__StringsKt.contains$default(res, '/', false, 2, null)) {
            return '`' + res + '`';
        }
        return res;
    }
    
    @JvmStatic
    @NotNull
    public static final ClassId topLevel(@NotNull final FqName topLevelFqName) {
        return ClassId.Companion.topLevel(topLevelFqName);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final ClassId topLevel(@NotNull final FqName topLevelFqName) {
            Intrinsics.checkNotNullParameter(topLevelFqName, "topLevelFqName");
            final FqName parent = topLevelFqName.parent();
            Intrinsics.checkNotNullExpressionValue(parent, "parent(...)");
            final Name shortName = topLevelFqName.shortName();
            Intrinsics.checkNotNullExpressionValue(shortName, "shortName(...)");
            return new ClassId(parent, shortName);
        }
        
        @JvmStatic
        @JvmOverloads
        @NotNull
        public final ClassId fromString(@NotNull final String string, final boolean isLocal) {
            Intrinsics.checkNotNullParameter(string, "string");
            final int tickIndex = StringsKt__StringsKt.indexOf$default(string, '`', 0, false, 6, null);
            final int lastSlashIndex = StringsKt__StringsKt.lastIndexOf$default(string, "/", (tickIndex == -1) ? string.length() : tickIndex, false, 4, null);
            String packageName = null;
            String className = null;
            if (lastSlashIndex == -1) {
                packageName = "";
                className = StringsKt__StringsJVMKt.replace$default(string, "`", "", false, 4, null);
            }
            else {
                final String substring = string.substring(0, lastSlashIndex);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                packageName = StringsKt__StringsJVMKt.replace$default(substring, '/', '.', false, 4, null);
                final String substring2 = string.substring(lastSlashIndex + 1);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                className = StringsKt__StringsJVMKt.replace$default(substring2, "`", "", false, 4, null);
            }
            return new ClassId(new FqName(packageName), new FqName(className), isLocal);
        }
    }
}
