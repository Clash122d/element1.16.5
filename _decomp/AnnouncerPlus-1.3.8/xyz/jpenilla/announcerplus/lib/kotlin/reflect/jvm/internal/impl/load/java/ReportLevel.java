// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;

public enum ReportLevel
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String description;
    
    IGNORE("ignore"), 
    WARN("warn"), 
    STRICT("strict");
    
    private static final /* synthetic */ ReportLevel[] $VALUES;
    
    private ReportLevel(final String description) {
        this.description = description;
    }
    
    @NotNull
    public final String getDescription() {
        return this.description;
    }
    
    public final boolean isWarning() {
        return this == ReportLevel.WARN;
    }
    
    public final boolean isIgnore() {
        return this == ReportLevel.IGNORE;
    }
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])ReportLevel.$VALUES);
        Companion = new Companion(null);
    }
    
    @SourceDebugExtension({ "SMAP\nReportLevel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReportLevel.kt\norg/jetbrains/kotlin/load/java/ReportLevel$Companion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,20:1\n1310#2,2:21\n*S KotlinDebug\n*F\n+ 1 ReportLevel.kt\norg/jetbrains/kotlin/load/java/ReportLevel$Companion\n*L\n15#1:21,2\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
