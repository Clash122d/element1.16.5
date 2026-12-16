// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.paper.concurrent;

import kotlin.Metadata;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Target;

@Target(allowedTargets = { AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY_GETTER, AnnotationTarget.PROPERTY_SETTER })
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
@java.lang.annotation.Target({ ElementType.METHOD })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000
                                                   
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u001b
                                                   \u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002""" }, d2 = { "Lru/elementcraft/commons/paper/concurrent/BukkitThreadOnly;", "", "paper" })
public @interface BukkitThreadOnly {
}
