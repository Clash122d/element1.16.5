// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.util.annotation;

import ru.elementcraft.commons.__libraries__.javax.annotation.meta.TypeQualifierNickname;
import ru.elementcraft.commons.__libraries__.javax.annotation.meta.When;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nonnull;
import java.lang.annotation.Documented;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.METHOD, ElementType.PARAMETER, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Nonnull(when = When.MAYBE)
@TypeQualifierNickname
public @interface Nullable {
}
