// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.javax.annotation;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import ru.elementcraft.commons.__libraries__.javax.annotation.meta.TypeQualifierDefault;
import java.lang.annotation.Documented;

@Documented
@Nullable
@TypeQualifierDefault({ ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface ParametersAreNullableByDefault {
}
