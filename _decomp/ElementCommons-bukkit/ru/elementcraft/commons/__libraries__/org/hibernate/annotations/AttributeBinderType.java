// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.binder.AttributeBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.ANNOTATION_TYPE })
@Retention(RetentionPolicy.RUNTIME)
@Incubating
public @interface AttributeBinderType {
    Class<? extends AttributeBinder<?>> binder();
}
