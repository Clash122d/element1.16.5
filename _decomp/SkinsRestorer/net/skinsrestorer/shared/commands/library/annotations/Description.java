// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library.annotations;

import net.skinsrestorer.shared.subjects.messages.Message;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD, ElementType.PARAMETER, ElementType.TYPE, ElementType.ANNOTATION_TYPE })
public @interface Description {
    Message value();
}
