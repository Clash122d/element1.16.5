// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.ClassId;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nClassLiteralValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClassLiteralValue.kt\norg/jetbrains/kotlin/resolve/constants/ClassLiteralValue\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,17:1\n1#2:18\n*E\n" })
public final class ClassLiteralValue
{
    @NotNull
    private final ClassId classId;
    private final int arrayNestedness;
    
    public ClassLiteralValue(@NotNull final ClassId classId, final int arrayNestedness) {
        Intrinsics.checkNotNullParameter(classId, "classId");
        this.classId = classId;
        this.arrayNestedness = arrayNestedness;
    }
    
    @NotNull
    public final ClassId getClassId() {
        return this.classId;
    }
    
    public final int getArrayNestedness() {
        return this.arrayNestedness;
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder $this$toString_u24lambda_u242;
        final StringBuilder sb = $this$toString_u24lambda_u242 = new StringBuilder();
        final int n = 0;
        for (int arrayNestedness = this.arrayNestedness, i = 0; i < arrayNestedness; ++i) {
            final int it = i;
            final int n2 = 0;
            $this$toString_u24lambda_u242.append("xyz/jpenilla/announcerplus/lib/kotlin/Array<");
        }
        $this$toString_u24lambda_u242.append(this.classId);
        for (int arrayNestedness2 = this.arrayNestedness, j = 0; j < arrayNestedness2; ++j) {
            final int it = j;
            final int n3 = 0;
            $this$toString_u24lambda_u242.append(">");
        }
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    @NotNull
    public final ClassId component1() {
        return this.classId;
    }
    
    public final int component2() {
        return this.arrayNestedness;
    }
    
    @Override
    public int hashCode() {
        int result = this.classId.hashCode();
        result = result * 31 + Integer.hashCode(this.arrayNestedness);
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClassLiteralValue)) {
            return false;
        }
        final ClassLiteralValue classLiteralValue = (ClassLiteralValue)other;
        return Intrinsics.areEqual(this.classId, classLiteralValue.classId) && this.arrayNestedness == classLiteralValue.arrayNestedness;
    }
}
