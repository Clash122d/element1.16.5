// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library.annotations;

import net.skinsrestorer.shared.subjects.permissions.PermissionRegistry;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD, ElementType.TYPE, ElementType.PARAMETER, ElementType.ANNOTATION_TYPE })
public @interface CommandPermission {
    PermissionRegistry value();
}
