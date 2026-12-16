// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations;

import ru.elementcraft.commons.__libraries__.org.hibernate.Remove;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheRetrieveMode;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.CacheStoreMode;
import java.lang.annotation.Repeatable;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE, ElementType.PACKAGE })
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(NamedNativeQueries.class)
public @interface NamedNativeQuery {
    String name();
    
    String query();
    
    Class<?> resultClass() default void.class;
    
    String resultSetMapping() default "";
    
    FlushModeType flushMode() default FlushModeType.PERSISTENCE_CONTEXT;
    
    boolean cacheable() default false;
    
    String cacheRegion() default "";
    
    int fetchSize() default -1;
    
    int timeout() default -1;
    
    String comment() default "";
    
    CacheStoreMode cacheStoreMode() default CacheStoreMode.USE;
    
    CacheRetrieveMode cacheRetrieveMode() default CacheRetrieveMode.USE;
    
    @Deprecated(since = "6.2")
    @Remove
    CacheModeType cacheMode() default CacheModeType.NORMAL;
    
    boolean readOnly() default false;
    
    String[] querySpaces() default {};
    
    @Deprecated(since = "6.0")
    boolean callable() default false;
}
