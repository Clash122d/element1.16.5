// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.ijannotations;

import java.lang.annotation.Documented;

@Documented
@Pattern("(?:[^%]|%%|(?:%(?:\\d+\\$)?(?:[-#+ 0,(<]*)?(?:\\d+)?(?:\\.\\d+)?(?:[tT])?(?:[a-zA-Z%])))*")
public @interface PrintFormat {
}
