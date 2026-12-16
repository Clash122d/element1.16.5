// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Documented
@Target({ ElementType.CONSTRUCTOR, ElementType.METHOD, ElementType.TYPE })
public @interface SchedulerSupport {
    public static final String NONE = "none";
    public static final String CUSTOM = "custom";
    public static final String COMPUTATION = "io.reactivex:computation";
    public static final String IO = "io.reactivex:io";
    public static final String NEW_THREAD = "io.reactivex:new-thread";
    public static final String TRAMPOLINE = "io.reactivex:trampoline";
    public static final String SINGLE = "io.reactivex:single";
    
    String value();
}
