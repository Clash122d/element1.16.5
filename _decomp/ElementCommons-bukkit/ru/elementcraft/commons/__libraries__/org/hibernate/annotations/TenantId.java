// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import ru.elementcraft.commons.__libraries__.org.hibernate.binder.internal.TenantIdBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.generator.internal.TenantIdGeneration;

@ValueGenerationType(generatedBy = TenantIdGeneration.class)
@AttributeBinderType(binder = TenantIdBinder.class)
@Target({ ElementType.METHOD, ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface TenantId {
}
