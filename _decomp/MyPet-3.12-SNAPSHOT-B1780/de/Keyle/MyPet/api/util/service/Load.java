// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.service;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface Load {
    State value() default State.OnEnable;
    
    public enum State
    {
        OnEnable, 
        OnLoad, 
        AfterHooks, 
        OnReady;
    }
}
