// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.service.component.annotations;

import ru.elementcraft.commons.__libraries__.org.osgi.annotation.bundle.Requirement;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.CLASS)
@Target({ ElementType.TYPE, ElementType.PACKAGE })
@Requirement(namespace = "osgi.extender", name = "osgi.component", version = "1.5")
public @interface RequireServiceComponentRuntime {
}
