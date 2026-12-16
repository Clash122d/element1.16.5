// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.commands;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD })
public @interface CAnnotation {
    int priority();
    
    String info();
    
    String args();
    
    String[] explanation();
    
    String[] tab();
    
    int[] regVar();
    
    int[] consoleVar();
}
