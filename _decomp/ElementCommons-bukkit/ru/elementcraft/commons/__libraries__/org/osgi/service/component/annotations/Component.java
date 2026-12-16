// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.service.component.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.CLASS)
@Target({ ElementType.TYPE })
@RequireServiceComponentRuntime
public @interface Component {
    public static final String NAME = "$";
    
    String name() default "";
    
    Class<?>[] service() default {};
    
    String factory() default "";
    
    @Deprecated
    boolean servicefactory() default false;
    
    boolean enabled() default true;
    
    boolean immediate() default false;
    
    String[] property() default {};
    
    String[] properties() default {};
    
    String xmlns() default "";
    
    ConfigurationPolicy configurationPolicy() default ConfigurationPolicy.OPTIONAL;
    
    String[] configurationPid() default { "$" };
    
    ServiceScope scope() default ServiceScope.DEFAULT;
    
    Reference[] reference() default {};
    
    String[] factoryProperty() default {};
    
    String[] factoryProperties() default {};
}
