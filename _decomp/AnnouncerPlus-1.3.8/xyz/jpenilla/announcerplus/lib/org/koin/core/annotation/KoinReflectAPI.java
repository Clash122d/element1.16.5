// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.annotation;

import xyz.jpenilla.announcerplus.lib.kotlin.RequiresOptIn;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import xyz.jpenilla.announcerplus.lib.kotlin.annotation.AnnotationTarget;
import xyz.jpenilla.announcerplus.lib.kotlin.annotation.Target;

@Target(allowedTargets = { AnnotationTarget.CLASS, AnnotationTarget.TYPEALIAS, AnnotationTarget.FUNCTION, AnnotationTarget.PROPERTY, AnnotationTarget.FIELD, AnnotationTarget.CONSTRUCTOR })
@Deprecated(message = "Koin Reflection API is deprecated")
@Retention(RetentionPolicy.RUNTIME)
@java.lang.annotation.Target({ ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.CONSTRUCTOR })
@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/annotation/KoinReflectAPI;", "", "koin-core" })
@RequiresOptIn(message = "This API is using reflection and implies some introspection performance penalties on limited capacity devices (Android)", level = RequiresOptIn.Level.WARNING)
public @interface KoinReflectAPI {
}
