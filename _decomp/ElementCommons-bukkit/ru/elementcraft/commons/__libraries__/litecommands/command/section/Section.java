// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.command.section;

import ru.elementcraft.commons.__libraries__.litecommands.factory.FactoryAnnotationResolver;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Deprecated
public @interface Section {
    public static final FactoryAnnotationResolver<Section> RESOLVER = new SectionAnnotationResolver();
    
    String route();
    
    String[] aliases() default {};
}
