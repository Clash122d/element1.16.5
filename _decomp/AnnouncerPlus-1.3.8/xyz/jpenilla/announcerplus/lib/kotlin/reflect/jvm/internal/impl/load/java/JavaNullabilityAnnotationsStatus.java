// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.KotlinVersion;
import org.jetbrains.annotations.NotNull;

public final class JavaNullabilityAnnotationsStatus
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final ReportLevel reportLevelBefore;
    @Nullable
    private final KotlinVersion sinceVersion;
    @NotNull
    private final ReportLevel reportLevelAfter;
    @NotNull
    private static final JavaNullabilityAnnotationsStatus DEFAULT;
    
    public JavaNullabilityAnnotationsStatus(@NotNull final ReportLevel reportLevelBefore, @Nullable final KotlinVersion sinceVersion, @NotNull final ReportLevel reportLevelAfter) {
        Intrinsics.checkNotNullParameter(reportLevelBefore, "reportLevelBefore");
        Intrinsics.checkNotNullParameter(reportLevelAfter, "reportLevelAfter");
        this.reportLevelBefore = reportLevelBefore;
        this.sinceVersion = sinceVersion;
        this.reportLevelAfter = reportLevelAfter;
    }
    
    @NotNull
    public final ReportLevel getReportLevelBefore() {
        return this.reportLevelBefore;
    }
    
    @Nullable
    public final KotlinVersion getSinceVersion() {
        return this.sinceVersion;
    }
    
    @NotNull
    public final ReportLevel getReportLevelAfter() {
        return this.reportLevelAfter;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "JavaNullabilityAnnotationsStatus(reportLevelBefore=" + this.reportLevelBefore + ", sinceVersion=" + this.sinceVersion + ", reportLevelAfter=" + this.reportLevelAfter + ')';
    }
    
    @Override
    public int hashCode() {
        int result = this.reportLevelBefore.hashCode();
        result = result * 31 + ((this.sinceVersion == null) ? 0 : this.sinceVersion.hashCode());
        result = result * 31 + this.reportLevelAfter.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JavaNullabilityAnnotationsStatus)) {
            return false;
        }
        final JavaNullabilityAnnotationsStatus javaNullabilityAnnotationsStatus = (JavaNullabilityAnnotationsStatus)other;
        return this.reportLevelBefore == javaNullabilityAnnotationsStatus.reportLevelBefore && Intrinsics.areEqual(this.sinceVersion, javaNullabilityAnnotationsStatus.sinceVersion) && this.reportLevelAfter == javaNullabilityAnnotationsStatus.reportLevelAfter;
    }
    
    public static final /* synthetic */ JavaNullabilityAnnotationsStatus access$getDEFAULT$cp() {
        return JavaNullabilityAnnotationsStatus.DEFAULT;
    }
    
    static {
        Companion = new Companion(null);
        DEFAULT = new JavaNullabilityAnnotationsStatus(ReportLevel.STRICT, null, null, 6, null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final JavaNullabilityAnnotationsStatus getDEFAULT() {
            return JavaNullabilityAnnotationsStatus.access$getDEFAULT$cp();
        }
    }
}
