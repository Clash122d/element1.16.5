// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization;

import kotlin.Metadata;
import java.lang.annotation.ElementType;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Documented;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Target;
import kotlin.annotation.MustBeDocumented;

@MustBeDocumented
@Target(allowedTargets = { AnnotationTarget.CLASS })
@Retention(AnnotationRetention.BINARY)
@ExperimentalSerializationApi
@Documented
@java.lang.annotation.Retention(RetentionPolicy.CLASS)
@java.lang.annotation.Target({ ElementType.TYPE })
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0002\u0018\u00002\u00020\u0001B\f\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003R\u0013\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0005" }, d2 = { "Lkotlinx/serialization/Serializer;", "", "forClass", "Lkotlin/reflect/KClass;", "()Ljava/lang/Class;", "kotlinx-serialization-core" })
public @interface Serializer {
    Class<?> forClass();
}
