// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntriesKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.enums.EnumEntries;

public enum RenderingFormat
{
    PLAIN, 
    HTML;
    
    private static final /* synthetic */ RenderingFormat[] $VALUES;
    
    @NotNull
    public abstract String escape(@NotNull final String p0);
    
    static {
        $VALUES = $values();
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])RenderingFormat.$VALUES);
    }
    
    static final class PLAIN extends RenderingFormat
    {
        PLAIN(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @NotNull
        @Override
        public String escape(@NotNull final String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            return string;
        }
    }
    
    static final class HTML extends RenderingFormat
    {
        HTML(final String $enum$name, final int $enum$ordinal) {
            super($enum$name, $enum$ordinal, null);
        }
        
        @NotNull
        @Override
        public String escape(@NotNull final String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(string, "<", "&lt;", false, 4, null), ">", "&gt;", false, 4, null);
        }
    }
}
