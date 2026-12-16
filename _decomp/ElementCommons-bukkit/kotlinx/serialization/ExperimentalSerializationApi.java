// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization;

import kotlin.RequiresOptIn;
import kotlin.Metadata;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Target;
import kotlin.annotation.MustBeDocumented;

@MustBeDocumented
@Target(allowedTargets = { AnnotationTarget.CLASS, AnnotationTarget.PROPERTY, AnnotationTarget.FUNCTION, AnnotationTarget.TYPEALIAS })
@Documented
@Retention(RetentionPolicy.RUNTIME)
@java.lang.annotation.Target({ ElementType.TYPE, ElementType.METHOD })
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002" }, d2 = { "Lkotlinx/serialization/ExperimentalSerializationApi;", "", "kotlinx-serialization-core" })
@RequiresOptIn(level = RequiresOptIn.Level.WARNING)
public @interface ExperimentalSerializationApi {
}
