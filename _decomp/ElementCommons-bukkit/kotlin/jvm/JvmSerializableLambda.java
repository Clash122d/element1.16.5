// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.jvm;

import kotlin.SinceKotlin;
import kotlin.Metadata;
import java.lang.annotation.RetentionPolicy;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.Retention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Target;

@Target(allowedTargets = { AnnotationTarget.EXPRESSION })
@Retention(AnnotationRetention.SOURCE)
@java.lang.annotation.Retention(RetentionPolicy.SOURCE)
@java.lang.annotation.Target({})
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002" }, d2 = { "Lkotlin/jvm/JvmSerializableLambda;", "", "kotlin-stdlib" })
@SinceKotlin(version = "1.8")
public @interface JvmSerializableLambda {
}
