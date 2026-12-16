// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import ru.elementcraft.commons.__libraries__.javax.annotation.meta.TypeQualifierNickname;
import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;
import ru.elementcraft.commons.__libraries__.javax.annotation.meta.When;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nonnull;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER })
@Nonnull(when = When.UNKNOWN)
@GwtCompatible
@TypeQualifierNickname
@interface ParametricNullness {
}
