// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.SqlResultSetMapping;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE, ElementType.FIELD, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
public @interface SQLSelect {
    String sql();
    
    SqlResultSetMapping resultSetMapping() default @SqlResultSetMapping(name = "");
    
    String[] querySpaces() default {};
}
