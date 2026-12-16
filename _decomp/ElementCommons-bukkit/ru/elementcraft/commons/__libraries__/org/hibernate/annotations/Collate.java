// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.internal.CollateBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
@AttributeBinderType(binder = CollateBinder.class)
@Target({ ElementType.METHOD, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface Collate {
    String value();
}
