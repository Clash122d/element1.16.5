// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

public final class ApiStatus
{
    private ApiStatus() {
        throw new AssertionError((Object)"ApiStatus should not be instantiated");
    }
    
    @Documented
    @Retention(RetentionPolicy.CLASS)
    @Target({ ElementType.TYPE, ElementType.METHOD })
    public @interface OverrideOnly {
    }
    
    @Documented
    @Retention(RetentionPolicy.CLASS)
    @Target({ ElementType.TYPE, ElementType.METHOD })
    public @interface NonExtendable {
    }
    
    @Documented
    @Retention(RetentionPolicy.CLASS)
    @Target({ ElementType.TYPE, ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE })
    public @interface AvailableSince {
        String value();
    }
    
    @Documented
    @Retention(RetentionPolicy.CLASS)
    @Target({ ElementType.TYPE, ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE })
    public @interface ScheduledForRemoval {
        String inVersion() default "";
    }
    
    @Documented
    @Retention(RetentionPolicy.CLASS)
    @Target({ ElementType.TYPE, ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE })
    public @interface Obsolete {
        String since() default "";
    }
    
    @Documented
    @Retention(RetentionPolicy.CLASS)
    @Target({ ElementType.TYPE, ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE })
    public @interface Internal {
    }
    
    @Documented
    @Retention(RetentionPolicy.CLASS)
    @Target({ ElementType.TYPE, ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE })
    public @interface Experimental {
    }
}
