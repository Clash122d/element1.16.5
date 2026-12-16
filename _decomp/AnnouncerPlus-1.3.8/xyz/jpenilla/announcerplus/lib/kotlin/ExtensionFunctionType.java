// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;
import xyz.jpenilla.announcerplus.lib.kotlin.annotation.MustBeDocumented;
import xyz.jpenilla.announcerplus.lib.kotlin.annotation.AnnotationTarget;
import xyz.jpenilla.announcerplus.lib.kotlin.annotation.Target;

@Target(allowedTargets = { AnnotationTarget.TYPE })
@MustBeDocumented
@Documented
@Retention(RetentionPolicy.RUNTIME)
@java.lang.annotation.Target({})
@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
public @interface ExtensionFunctionType {
}
