// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.javax.annotation;

import com.sekwah.advancedportals.shadowed.javax.annotation.meta.TypeQualifierNickname;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import com.sekwah.advancedportals.shadowed.javax.annotation.meta.When;
import java.lang.annotation.Documented;

@Documented
@Nonnull(when = When.MAYBE)
@Retention(RetentionPolicy.RUNTIME)
@TypeQualifierNickname
public @interface CheckForNull {
}
