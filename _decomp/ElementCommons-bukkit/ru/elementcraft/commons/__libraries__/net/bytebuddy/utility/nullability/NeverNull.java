// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.utility.nullability;

import ru.elementcraft.commons.__libraries__.javax.annotation.meta.TypeQualifierDefault;
import ru.elementcraft.commons.__libraries__.javax.annotation.meta.TypeQualifierNickname;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nonnull;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;

@Documented
@Target({ ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
@Nonnull
@TypeQualifierNickname
public @interface NeverNull {
    @Documented
    @Target({ ElementType.PACKAGE })
    @Retention(RetentionPolicy.RUNTIME)
    @Nonnull
    @TypeQualifierDefault({ ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER })
    public @interface ByDefault {
    }
}
