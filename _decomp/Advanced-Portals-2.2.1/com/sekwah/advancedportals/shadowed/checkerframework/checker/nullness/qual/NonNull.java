// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.checkerframework.checker.nullness.qual;

import com.sekwah.advancedportals.shadowed.checkerframework.framework.qual.TypeKind;
import com.sekwah.advancedportals.shadowed.checkerframework.framework.qual.UpperBoundFor;
import com.sekwah.advancedportals.shadowed.checkerframework.framework.qual.TypeUseLocation;
import com.sekwah.advancedportals.shadowed.checkerframework.framework.qual.DefaultFor;
import com.sekwah.advancedportals.shadowed.checkerframework.framework.qual.LiteralKind;
import com.sekwah.advancedportals.shadowed.checkerframework.framework.qual.QualifierForLiterals;
import com.sekwah.advancedportals.shadowed.checkerframework.framework.qual.DefaultQualifierInHierarchy;
import com.sekwah.advancedportals.shadowed.checkerframework.framework.qual.SubtypeOf;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE_USE, ElementType.TYPE_PARAMETER })
@SubtypeOf({ MonotonicNonNull.class })
@DefaultQualifierInHierarchy
@QualifierForLiterals({ LiteralKind.STRING })
@DefaultFor({ TypeUseLocation.EXCEPTION_PARAMETER })
@UpperBoundFor(typeKinds = { TypeKind.PACKAGE, TypeKind.INT, TypeKind.BOOLEAN, TypeKind.CHAR, TypeKind.DOUBLE, TypeKind.FLOAT, TypeKind.LONG, TypeKind.SHORT, TypeKind.BYTE })
public @interface NonNull {
}
