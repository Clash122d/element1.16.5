// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.jdbc.Expectation;
import java.lang.annotation.Repeatable;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE, ElementType.FIELD, ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(SQLInserts.class)
public @interface SQLInsert {
    String sql();
    
    boolean callable() default false;
    
    Class<? extends Expectation> verify() default Expectation.class;
    
    @Deprecated(since = "6.5")
    ResultCheckStyle check() default ResultCheckStyle.NONE;
    
    String table() default "";
}
