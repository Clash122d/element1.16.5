// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.js;

import kotlin.SinceKotlin;
import kotlin.RequiresOptIn;
import kotlin.Metadata;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Documented;
import kotlin.annotation.MustBeDocumented;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Target;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;

@Retention(AnnotationRetention.BINARY)
@Target(allowedTargets = { AnnotationTarget.CLASS, AnnotationTarget.FUNCTION })
@MustBeDocumented
@Documented
@java.lang.annotation.Retention(RetentionPolicy.CLASS)
@java.lang.annotation.Target({ ElementType.TYPE, ElementType.METHOD })
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002" }, d2 = { "Lkotlin/js/ExperimentalJsCollectionsApi;", "", "kotlin-stdlib" })
@RequiresOptIn(level = RequiresOptIn.Level.WARNING)
@SinceKotlin(version = "2.0")
public @interface ExperimentalJsCollectionsApi {
}
