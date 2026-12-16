// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat.placeholder.auto.annotations;

import org.jetbrains.annotations.NotNull;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface PlaceholderName {
    @NotNull
    String name();
}
