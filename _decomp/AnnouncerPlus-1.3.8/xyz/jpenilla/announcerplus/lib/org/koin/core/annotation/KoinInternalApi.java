// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.koin.core.annotation;

import xyz.jpenilla.announcerplus.lib.kotlin.RequiresOptIn;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
import xyz.jpenilla.announcerplus.lib.kotlin.annotation.AnnotationTarget;
import xyz.jpenilla.announcerplus.lib.kotlin.annotation.Target;
import xyz.jpenilla.announcerplus.lib.kotlin.annotation.AnnotationRetention;
import xyz.jpenilla.announcerplus.lib.kotlin.annotation.Retention;

@Retention(AnnotationRetention.BINARY)
@Target(allowedTargets = { AnnotationTarget.CLASS, AnnotationTarget.FUNCTION, AnnotationTarget.FIELD, AnnotationTarget.PROPERTY })
@java.lang.annotation.Retention(RetentionPolicy.CLASS)
@java.lang.annotation.Target({ ElementType.TYPE, ElementType.FIELD, ElementType.METHOD })
@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/org/koin/core/annotation/KoinInternalApi;", "", "koin-core" })
@RequiresOptIn(message = "Used to extend current API with Koin API. Shouldn't be used outside of Koin API", level = RequiresOptIn.Level.ERROR)
public @interface KoinInternalApi {
}
