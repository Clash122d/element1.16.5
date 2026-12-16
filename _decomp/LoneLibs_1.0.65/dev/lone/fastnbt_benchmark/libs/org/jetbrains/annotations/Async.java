// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.fastnbt_benchmark.libs.org.jetbrains.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

public final class Async
{
    private Async() {
        throw new AssertionError((Object)"Async should not be instantiated");
    }
    
    @Retention(RetentionPolicy.CLASS)
    @Target({ ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.PARAMETER })
    public @interface Execute {
    }
    
    @Retention(RetentionPolicy.CLASS)
    @Target({ ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.PARAMETER })
    public @interface Schedule {
    }
}
