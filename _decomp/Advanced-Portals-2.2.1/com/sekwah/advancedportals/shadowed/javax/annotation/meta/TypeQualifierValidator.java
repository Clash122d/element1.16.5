// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.javax.annotation.meta;

import com.sekwah.advancedportals.shadowed.javax.annotation.Nonnull;
import java.lang.annotation.Annotation;

public interface TypeQualifierValidator<A extends Annotation>
{
    @Nonnull
    When forConstantValue(@Nonnull final A p0, final Object p1);
}
