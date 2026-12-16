// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java;

import xyz.jpenilla.announcerplus.lib.kotlin.KotlinVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public final class JavaTypeEnhancementState
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Jsr305Settings jsr305;
    @NotNull
    private final Function1<FqName, ReportLevel> getReportLevelForAnnotation;
    private final boolean disabledDefaultAnnotations;
    @NotNull
    private static final JavaTypeEnhancementState DEFAULT;
    
    public JavaTypeEnhancementState(@NotNull final Jsr305Settings jsr305, @NotNull final Function1<? super FqName, ? extends ReportLevel> getReportLevelForAnnotation) {
        Intrinsics.checkNotNullParameter(jsr305, "jsr305");
        Intrinsics.checkNotNullParameter(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.jsr305 = jsr305;
        this.getReportLevelForAnnotation = (Function1<FqName, ReportLevel>)getReportLevelForAnnotation;
        this.disabledDefaultAnnotations = (this.jsr305.isDisabled() || this.getReportLevelForAnnotation.invoke(JavaNullabilityAnnotationSettingsKt.getJSPECIFY_ANNOTATIONS_PACKAGE()) == ReportLevel.IGNORE);
    }
    
    @NotNull
    public final Jsr305Settings getJsr305() {
        return this.jsr305;
    }
    
    @NotNull
    public final Function1<FqName, ReportLevel> getGetReportLevelForAnnotation() {
        return this.getReportLevelForAnnotation;
    }
    
    public final boolean getDisabledDefaultAnnotations() {
        return this.disabledDefaultAnnotations;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.jsr305 + ", getReportLevelForAnnotation=" + this.getReportLevelForAnnotation + ')';
    }
    
    public static final /* synthetic */ JavaTypeEnhancementState access$getDEFAULT$cp() {
        return JavaTypeEnhancementState.DEFAULT;
    }
    
    static {
        Companion = new Companion(null);
        DEFAULT = new JavaTypeEnhancementState(JavaNullabilityAnnotationSettingsKt.getDefaultJsr305Settings$default(null, 1, null), (Function1<? super FqName, ? extends ReportLevel>)JavaTypeEnhancementState$Companion$DEFAULT.JavaTypeEnhancementState$Companion$DEFAULT$1.INSTANCE);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final JavaTypeEnhancementState getDEFAULT() {
            return JavaTypeEnhancementState.access$getDEFAULT$cp();
        }
    }
}
