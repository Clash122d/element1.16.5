// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.providers;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface ProviderData {
    String description();
    
    int weight() default 0;
}
