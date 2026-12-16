// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.annotations;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.SOURCE)
public @interface Expensive {
    boolean singleCall() default true;
    
    boolean calledInLoop() default true;
    
    boolean calledInLambda() default true;
}
