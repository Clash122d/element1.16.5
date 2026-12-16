// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.text;

import xyz.jpenilla.announcerplus.lib.kotlin.internal.InlineOnly;
import xyz.jpenilla.announcerplus.lib.kotlin.Unit;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.ExperimentalStdlibApi;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0004\u0011\u0012\u0013\u0014B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0015" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat;", "", "upperCase", "", "bytes", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$BytesHexFormat;", "number", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$NumberHexFormat;", "(ZLkotlin/text/HexFormat$BytesHexFormat;Lkotlin/text/HexFormat$NumberHexFormat;)V", "getBytes", "()Lkotlin/text/HexFormat$BytesHexFormat;", "getNumber", "()Lkotlin/text/HexFormat$NumberHexFormat;", "getUpperCase", "()Z", "toString", "", "Builder", "BytesHexFormat", "Companion", "NumberHexFormat", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
@ExperimentalStdlibApi
@SinceKotlin(version = "1.9")
public final class HexFormat
{
    @NotNull
    public static final Companion Companion;
    private final boolean upperCase;
    @NotNull
    private final BytesHexFormat bytes;
    @NotNull
    private final NumberHexFormat number;
    @NotNull
    private static final HexFormat Default;
    @NotNull
    private static final HexFormat UpperCase;
    
    public HexFormat(final boolean upperCase, @NotNull final BytesHexFormat bytes, @NotNull final NumberHexFormat number) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(number, "number");
        this.upperCase = upperCase;
        this.bytes = bytes;
        this.number = number;
    }
    
    public final boolean getUpperCase() {
        return this.upperCase;
    }
    
    @NotNull
    public final BytesHexFormat getBytes() {
        return this.bytes;
    }
    
    @NotNull
    public final NumberHexFormat getNumber() {
        return this.number;
    }
    
    @NotNull
    @Override
    public String toString() {
        final StringBuilder $this$toString_u24lambda_u240;
        final StringBuilder sb = $this$toString_u24lambda_u240 = new StringBuilder();
        final int n = 0;
        final StringBuilder append = $this$toString_u24lambda_u240.append("HexFormat(");
        Intrinsics.checkNotNullExpressionValue(append, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append.append('\n'), "append(...)");
        final StringBuilder append2 = $this$toString_u24lambda_u240.append("    upperCase = ").append(this.upperCase);
        Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
        final StringBuilder append3 = append2.append(",");
        Intrinsics.checkNotNullExpressionValue(append3, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append3.append('\n'), "append(...)");
        final StringBuilder append4 = $this$toString_u24lambda_u240.append("    bytes = BytesHexFormat(");
        Intrinsics.checkNotNullExpressionValue(append4, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append4.append('\n'), "append(...)");
        Intrinsics.checkNotNullExpressionValue(this.bytes.appendOptionsTo$kotlin_stdlib($this$toString_u24lambda_u240, "        ").append('\n'), "append(...)");
        final StringBuilder append5 = $this$toString_u24lambda_u240.append("    ),");
        Intrinsics.checkNotNullExpressionValue(append5, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append5.append('\n'), "append(...)");
        final StringBuilder append6 = $this$toString_u24lambda_u240.append("    number = NumberHexFormat(");
        Intrinsics.checkNotNullExpressionValue(append6, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append6.append('\n'), "append(...)");
        Intrinsics.checkNotNullExpressionValue(this.number.appendOptionsTo$kotlin_stdlib($this$toString_u24lambda_u240, "        ").append('\n'), "append(...)");
        final StringBuilder append7 = $this$toString_u24lambda_u240.append("    )");
        Intrinsics.checkNotNullExpressionValue(append7, "append(...)");
        Intrinsics.checkNotNullExpressionValue(append7.append('\n'), "append(...)");
        $this$toString_u24lambda_u240.append(")");
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
    
    public static final /* synthetic */ HexFormat access$getDefault$cp() {
        return HexFormat.Default;
    }
    
    public static final /* synthetic */ HexFormat access$getUpperCase$cp() {
        return HexFormat.UpperCase;
    }
    
    static {
        Companion = new Companion(null);
        Default = new HexFormat(false, BytesHexFormat.Companion.getDefault$kotlin_stdlib(), NumberHexFormat.Companion.getDefault$kotlin_stdlib());
        UpperCase = new HexFormat(true, BytesHexFormat.Companion.getDefault$kotlin_stdlib(), NumberHexFormat.Companion.getDefault$kotlin_stdlib());
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 #2\u00020\u0001:\u0002\"#B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0002\u0010\nJ%\u0010\u001b\u001a\u00060\u001cj\u0002`\u001d2\n\u0010\u001e\u001a\u00060\u001cj\u0002`\u001d2\u0006\u0010\u001f\u001a\u00020\u0006H\u0000¢\u0006\u0002\b J\b\u0010!\u001a\u00020\u0006H\u0016R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0014\u0010\u0013\u001a\u00020\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u0014X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016¨\u0006$" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$BytesHexFormat;", "", "bytesPerLine", "", "bytesPerGroup", "groupSeparator", "", "byteSeparator", "bytePrefix", "byteSuffix", "(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBytePrefix", "()Ljava/lang/String;", "getByteSeparator", "getByteSuffix", "getBytesPerGroup", "()I", "getBytesPerLine", "getGroupSeparator", "ignoreCase", "", "getIgnoreCase$kotlin_stdlib", "()Z", "noLineAndGroupSeparator", "getNoLineAndGroupSeparator$kotlin_stdlib", "shortByteSeparatorNoPrefixAndSuffix", "getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib", "appendOptionsTo", "Ljava/lang/StringBuilder;", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/StringBuilder;", "sb", "indent", "appendOptionsTo$kotlin_stdlib", "toString", "Builder", "Companion", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
    public static final class BytesHexFormat
    {
        @NotNull
        public static final Companion Companion;
        private final int bytesPerLine;
        private final int bytesPerGroup;
        @NotNull
        private final String groupSeparator;
        @NotNull
        private final String byteSeparator;
        @NotNull
        private final String bytePrefix;
        @NotNull
        private final String byteSuffix;
        private final boolean noLineAndGroupSeparator;
        private final boolean shortByteSeparatorNoPrefixAndSuffix;
        private final boolean ignoreCase;
        @NotNull
        private static final BytesHexFormat Default;
        
        public BytesHexFormat(final int bytesPerLine, final int bytesPerGroup, @NotNull final String groupSeparator, @NotNull final String byteSeparator, @NotNull final String bytePrefix, @NotNull final String byteSuffix) {
            Intrinsics.checkNotNullParameter(groupSeparator, "groupSeparator");
            Intrinsics.checkNotNullParameter(byteSeparator, "byteSeparator");
            Intrinsics.checkNotNullParameter(bytePrefix, "bytePrefix");
            Intrinsics.checkNotNullParameter(byteSuffix, "byteSuffix");
            this.bytesPerLine = bytesPerLine;
            this.bytesPerGroup = bytesPerGroup;
            this.groupSeparator = groupSeparator;
            this.byteSeparator = byteSeparator;
            this.bytePrefix = bytePrefix;
            this.byteSuffix = byteSuffix;
            this.noLineAndGroupSeparator = (this.bytesPerLine == Integer.MAX_VALUE && this.bytesPerGroup == Integer.MAX_VALUE);
            this.shortByteSeparatorNoPrefixAndSuffix = (this.bytePrefix.length() == 0 && this.byteSuffix.length() == 0 && this.byteSeparator.length() <= 1);
            this.ignoreCase = (HexFormatKt.access$isCaseSensitive(this.groupSeparator) || HexFormatKt.access$isCaseSensitive(this.byteSeparator) || HexFormatKt.access$isCaseSensitive(this.bytePrefix) || HexFormatKt.access$isCaseSensitive(this.byteSuffix));
        }
        
        public final int getBytesPerLine() {
            return this.bytesPerLine;
        }
        
        public final int getBytesPerGroup() {
            return this.bytesPerGroup;
        }
        
        @NotNull
        public final String getGroupSeparator() {
            return this.groupSeparator;
        }
        
        @NotNull
        public final String getByteSeparator() {
            return this.byteSeparator;
        }
        
        @NotNull
        public final String getBytePrefix() {
            return this.bytePrefix;
        }
        
        @NotNull
        public final String getByteSuffix() {
            return this.byteSuffix;
        }
        
        public final boolean getNoLineAndGroupSeparator$kotlin_stdlib() {
            return this.noLineAndGroupSeparator;
        }
        
        public final boolean getShortByteSeparatorNoPrefixAndSuffix$kotlin_stdlib() {
            return this.shortByteSeparatorNoPrefixAndSuffix;
        }
        
        public final boolean getIgnoreCase$kotlin_stdlib() {
            return this.ignoreCase;
        }
        
        @NotNull
        @Override
        public String toString() {
            final StringBuilder $this$toString_u24lambda_u240;
            final StringBuilder sb = $this$toString_u24lambda_u240 = new StringBuilder();
            final int n = 0;
            final StringBuilder append = $this$toString_u24lambda_u240.append("BytesHexFormat(");
            Intrinsics.checkNotNullExpressionValue(append, "append(...)");
            Intrinsics.checkNotNullExpressionValue(append.append('\n'), "append(...)");
            Intrinsics.checkNotNullExpressionValue(this.appendOptionsTo$kotlin_stdlib($this$toString_u24lambda_u240, "    ").append('\n'), "append(...)");
            $this$toString_u24lambda_u240.append(")");
            final String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        
        @NotNull
        public final StringBuilder appendOptionsTo$kotlin_stdlib(@NotNull final StringBuilder sb, @NotNull final String indent) {
            Intrinsics.checkNotNullParameter(sb, "sb");
            Intrinsics.checkNotNullParameter(indent, "indent");
            final StringBuilder append = sb.append(indent).append("bytesPerLine = ").append(this.bytesPerLine);
            Intrinsics.checkNotNullExpressionValue(append, "append(...)");
            final StringBuilder append2 = append.append(",");
            Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
            Intrinsics.checkNotNullExpressionValue(append2.append('\n'), "append(...)");
            final StringBuilder append3 = sb.append(indent).append("bytesPerGroup = ").append(this.bytesPerGroup);
            Intrinsics.checkNotNullExpressionValue(append3, "append(...)");
            final StringBuilder append4 = append3.append(",");
            Intrinsics.checkNotNullExpressionValue(append4, "append(...)");
            Intrinsics.checkNotNullExpressionValue(append4.append('\n'), "append(...)");
            final StringBuilder append5 = sb.append(indent).append("groupSeparator = \"").append(this.groupSeparator);
            Intrinsics.checkNotNullExpressionValue(append5, "append(...)");
            final StringBuilder append6 = append5.append("\",");
            Intrinsics.checkNotNullExpressionValue(append6, "append(...)");
            Intrinsics.checkNotNullExpressionValue(append6.append('\n'), "append(...)");
            final StringBuilder append7 = sb.append(indent).append("byteSeparator = \"").append(this.byteSeparator);
            Intrinsics.checkNotNullExpressionValue(append7, "append(...)");
            final StringBuilder append8 = append7.append("\",");
            Intrinsics.checkNotNullExpressionValue(append8, "append(...)");
            Intrinsics.checkNotNullExpressionValue(append8.append('\n'), "append(...)");
            final StringBuilder append9 = sb.append(indent).append("bytePrefix = \"").append(this.bytePrefix);
            Intrinsics.checkNotNullExpressionValue(append9, "append(...)");
            final StringBuilder append10 = append9.append("\",");
            Intrinsics.checkNotNullExpressionValue(append10, "append(...)");
            Intrinsics.checkNotNullExpressionValue(append10.append('\n'), "append(...)");
            sb.append(indent).append("byteSuffix = \"").append(this.byteSuffix).append("\"");
            return sb;
        }
        
        public static final /* synthetic */ BytesHexFormat access$getDefault$cp() {
            return BytesHexFormat.Default;
        }
        
        static {
            Companion = new Companion(null);
            Default = new BytesHexFormat(Integer.MAX_VALUE, Integer.MAX_VALUE, "  ", "", "", "");
        }
        
        @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\r\u0010\u001c\u001a\u00020\u001dH\u0000¢\u0006\u0002\b\u001eR$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR$\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR$\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\tR$\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0010@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0003\u001a\u00020\u0010@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0013\"\u0004\b\u0018\u0010\u0015R\u001a\u0010\u0019\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0007\"\u0004\b\u001b\u0010\t¨\u0006\u001f" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$BytesHexFormat$Builder;", "", "()V", "value", "", "bytePrefix", "getBytePrefix", "()Ljava/lang/String;", "setBytePrefix", "(Ljava/lang/String;)V", "byteSeparator", "getByteSeparator", "setByteSeparator", "byteSuffix", "getByteSuffix", "setByteSuffix", "", "bytesPerGroup", "getBytesPerGroup", "()I", "setBytesPerGroup", "(I)V", "bytesPerLine", "getBytesPerLine", "setBytesPerLine", "groupSeparator", "getGroupSeparator", "setGroupSeparator", "build", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$BytesHexFormat;", "build$kotlin_stdlib", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
        public static final class Builder
        {
            private int bytesPerLine;
            private int bytesPerGroup;
            @NotNull
            private String groupSeparator;
            @NotNull
            private String byteSeparator;
            @NotNull
            private String bytePrefix;
            @NotNull
            private String byteSuffix;
            
            public Builder() {
                this.bytesPerLine = BytesHexFormat.Companion.getDefault$kotlin_stdlib().getBytesPerLine();
                this.bytesPerGroup = BytesHexFormat.Companion.getDefault$kotlin_stdlib().getBytesPerGroup();
                this.groupSeparator = BytesHexFormat.Companion.getDefault$kotlin_stdlib().getGroupSeparator();
                this.byteSeparator = BytesHexFormat.Companion.getDefault$kotlin_stdlib().getByteSeparator();
                this.bytePrefix = BytesHexFormat.Companion.getDefault$kotlin_stdlib().getBytePrefix();
                this.byteSuffix = BytesHexFormat.Companion.getDefault$kotlin_stdlib().getByteSuffix();
            }
            
            public final int getBytesPerLine() {
                return this.bytesPerLine;
            }
            
            public final void setBytesPerLine(final int value) {
                if (value <= 0) {
                    throw new IllegalArgumentException("Non-positive values are prohibited for bytesPerLine, but was " + value);
                }
                this.bytesPerLine = value;
            }
            
            public final int getBytesPerGroup() {
                return this.bytesPerGroup;
            }
            
            public final void setBytesPerGroup(final int value) {
                if (value <= 0) {
                    throw new IllegalArgumentException("Non-positive values are prohibited for bytesPerGroup, but was " + value);
                }
                this.bytesPerGroup = value;
            }
            
            @NotNull
            public final String getGroupSeparator() {
                return this.groupSeparator;
            }
            
            public final void setGroupSeparator(@NotNull final String <set-?>) {
                Intrinsics.checkNotNullParameter(<set-?>, "<set-?>");
                this.groupSeparator = <set-?>;
            }
            
            @NotNull
            public final String getByteSeparator() {
                return this.byteSeparator;
            }
            
            public final void setByteSeparator(@NotNull final String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (StringsKt__StringsKt.contains$default(value, '\n', false, 2, null) || StringsKt__StringsKt.contains$default(value, '\r', false, 2, null)) {
                    throw new IllegalArgumentException("LF and CR characters are prohibited in byteSeparator, but was " + value);
                }
                this.byteSeparator = value;
            }
            
            @NotNull
            public final String getBytePrefix() {
                return this.bytePrefix;
            }
            
            public final void setBytePrefix(@NotNull final String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (StringsKt__StringsKt.contains$default(value, '\n', false, 2, null) || StringsKt__StringsKt.contains$default(value, '\r', false, 2, null)) {
                    throw new IllegalArgumentException("LF and CR characters are prohibited in bytePrefix, but was " + value);
                }
                this.bytePrefix = value;
            }
            
            @NotNull
            public final String getByteSuffix() {
                return this.byteSuffix;
            }
            
            public final void setByteSuffix(@NotNull final String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (StringsKt__StringsKt.contains$default(value, '\n', false, 2, null) || StringsKt__StringsKt.contains$default(value, '\r', false, 2, null)) {
                    throw new IllegalArgumentException("LF and CR characters are prohibited in byteSuffix, but was " + value);
                }
                this.byteSuffix = value;
            }
            
            @NotNull
            public final BytesHexFormat build$kotlin_stdlib() {
                return new BytesHexFormat(this.bytesPerLine, this.bytesPerGroup, this.groupSeparator, this.byteSeparator, this.bytePrefix, this.byteSuffix);
            }
        }
        
        @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$BytesHexFormat$Companion;", "", "()V", "Default", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$BytesHexFormat;", "getDefault$kotlin_stdlib", "()Lkotlin/text/HexFormat$BytesHexFormat;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
        public static final class Companion
        {
            private Companion() {
            }
            
            @NotNull
            public final BytesHexFormat getDefault$kotlin_stdlib() {
                return BytesHexFormat.access$getDefault$cp();
            }
        }
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u0018\u0019B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J%\u0010\u0011\u001a\u00060\u0012j\u0002`\u00132\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u00132\u0006\u0010\u0015\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u0014\u0010\b\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001a" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$NumberHexFormat;", "", "prefix", "", "suffix", "removeLeadingZeros", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "ignoreCase", "getIgnoreCase$kotlin_stdlib", "()Z", "isDigitsOnly", "isDigitsOnly$kotlin_stdlib", "getPrefix", "()Ljava/lang/String;", "getRemoveLeadingZeros", "getSuffix", "appendOptionsTo", "Ljava/lang/StringBuilder;", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/StringBuilder;", "sb", "indent", "appendOptionsTo$kotlin_stdlib", "toString", "Builder", "Companion", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
    public static final class NumberHexFormat
    {
        @NotNull
        public static final Companion Companion;
        @NotNull
        private final String prefix;
        @NotNull
        private final String suffix;
        private final boolean removeLeadingZeros;
        private final boolean isDigitsOnly;
        private final boolean ignoreCase;
        @NotNull
        private static final NumberHexFormat Default;
        
        public NumberHexFormat(@NotNull final String prefix, @NotNull final String suffix, final boolean removeLeadingZeros) {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(suffix, "suffix");
            this.prefix = prefix;
            this.suffix = suffix;
            this.removeLeadingZeros = removeLeadingZeros;
            this.isDigitsOnly = (this.prefix.length() == 0 && this.suffix.length() == 0);
            this.ignoreCase = (HexFormatKt.access$isCaseSensitive(this.prefix) || HexFormatKt.access$isCaseSensitive(this.suffix));
        }
        
        @NotNull
        public final String getPrefix() {
            return this.prefix;
        }
        
        @NotNull
        public final String getSuffix() {
            return this.suffix;
        }
        
        public final boolean getRemoveLeadingZeros() {
            return this.removeLeadingZeros;
        }
        
        public final boolean isDigitsOnly$kotlin_stdlib() {
            return this.isDigitsOnly;
        }
        
        public final boolean getIgnoreCase$kotlin_stdlib() {
            return this.ignoreCase;
        }
        
        @NotNull
        @Override
        public String toString() {
            final StringBuilder $this$toString_u24lambda_u240;
            final StringBuilder sb = $this$toString_u24lambda_u240 = new StringBuilder();
            final int n = 0;
            final StringBuilder append = $this$toString_u24lambda_u240.append("NumberHexFormat(");
            Intrinsics.checkNotNullExpressionValue(append, "append(...)");
            Intrinsics.checkNotNullExpressionValue(append.append('\n'), "append(...)");
            Intrinsics.checkNotNullExpressionValue(this.appendOptionsTo$kotlin_stdlib($this$toString_u24lambda_u240, "    ").append('\n'), "append(...)");
            $this$toString_u24lambda_u240.append(")");
            final String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        
        @NotNull
        public final StringBuilder appendOptionsTo$kotlin_stdlib(@NotNull final StringBuilder sb, @NotNull final String indent) {
            Intrinsics.checkNotNullParameter(sb, "sb");
            Intrinsics.checkNotNullParameter(indent, "indent");
            final StringBuilder append = sb.append(indent).append("prefix = \"").append(this.prefix);
            Intrinsics.checkNotNullExpressionValue(append, "append(...)");
            final StringBuilder append2 = append.append("\",");
            Intrinsics.checkNotNullExpressionValue(append2, "append(...)");
            Intrinsics.checkNotNullExpressionValue(append2.append('\n'), "append(...)");
            final StringBuilder append3 = sb.append(indent).append("suffix = \"").append(this.suffix);
            Intrinsics.checkNotNullExpressionValue(append3, "append(...)");
            final StringBuilder append4 = append3.append("\",");
            Intrinsics.checkNotNullExpressionValue(append4, "append(...)");
            Intrinsics.checkNotNullExpressionValue(append4.append('\n'), "append(...)");
            sb.append(indent).append("removeLeadingZeros = ").append(this.removeLeadingZeros);
            return sb;
        }
        
        public static final /* synthetic */ NumberHexFormat access$getDefault$cp() {
            return NumberHexFormat.Default;
        }
        
        static {
            Companion = new Companion(null);
            Default = new NumberHexFormat("", "", false);
        }
        
        @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\r\u0010\u0013\u001a\u00020\u0014H\u0000¢\u0006\u0002\b\u0015R$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0004@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\t¨\u0006\u0016" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$NumberHexFormat$Builder;", "", "()V", "value", "", "prefix", "getPrefix", "()Ljava/lang/String;", "setPrefix", "(Ljava/lang/String;)V", "removeLeadingZeros", "", "getRemoveLeadingZeros", "()Z", "setRemoveLeadingZeros", "(Z)V", "suffix", "getSuffix", "setSuffix", "build", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$NumberHexFormat;", "build$kotlin_stdlib", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
        public static final class Builder
        {
            @NotNull
            private String prefix;
            @NotNull
            private String suffix;
            private boolean removeLeadingZeros;
            
            public Builder() {
                this.prefix = NumberHexFormat.Companion.getDefault$kotlin_stdlib().getPrefix();
                this.suffix = NumberHexFormat.Companion.getDefault$kotlin_stdlib().getSuffix();
                this.removeLeadingZeros = NumberHexFormat.Companion.getDefault$kotlin_stdlib().getRemoveLeadingZeros();
            }
            
            @NotNull
            public final String getPrefix() {
                return this.prefix;
            }
            
            public final void setPrefix(@NotNull final String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (StringsKt__StringsKt.contains$default(value, '\n', false, 2, null) || StringsKt__StringsKt.contains$default(value, '\r', false, 2, null)) {
                    throw new IllegalArgumentException("LF and CR characters are prohibited in prefix, but was " + value);
                }
                this.prefix = value;
            }
            
            @NotNull
            public final String getSuffix() {
                return this.suffix;
            }
            
            public final void setSuffix(@NotNull final String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (StringsKt__StringsKt.contains$default(value, '\n', false, 2, null) || StringsKt__StringsKt.contains$default(value, '\r', false, 2, null)) {
                    throw new IllegalArgumentException("LF and CR characters are prohibited in suffix, but was " + value);
                }
                this.suffix = value;
            }
            
            public final boolean getRemoveLeadingZeros() {
                return this.removeLeadingZeros;
            }
            
            public final void setRemoveLeadingZeros(final boolean <set-?>) {
                this.removeLeadingZeros = <set-?>;
            }
            
            @NotNull
            public final NumberHexFormat build$kotlin_stdlib() {
                return new NumberHexFormat(this.prefix, this.suffix, this.removeLeadingZeros);
            }
        }
        
        @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$NumberHexFormat$Companion;", "", "()V", "Default", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$NumberHexFormat;", "getDefault$kotlin_stdlib", "()Lkotlin/text/HexFormat$NumberHexFormat;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
        public static final class Companion
        {
            private Companion() {
            }
            
            @NotNull
            public final NumberHexFormat getDefault$kotlin_stdlib() {
                return NumberHexFormat.access$getDefault$cp();
            }
        }
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0001¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0001J%\u0010\u0007\u001a\u00020\u00152\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00150\u0017¢\u0006\u0002\b\u0018H\u0087\b\u00f8\u0001\u0000J%\u0010\n\u001a\u00020\u00152\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00150\u0017¢\u0006\u0002\b\u0018H\u0087\b\u00f8\u0001\u0000R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0019" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$Builder;", "", "()V", "_bytes", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$BytesHexFormat$Builder;", "_number", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$NumberHexFormat$Builder;", "bytes", "getBytes", "()Lkotlin/text/HexFormat$BytesHexFormat$Builder;", "number", "getNumber", "()Lkotlin/text/HexFormat$NumberHexFormat$Builder;", "upperCase", "", "getUpperCase", "()Z", "setUpperCase", "(Z)V", "build", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat;", "", "builderAction", "Lxyz/jpenilla/announcerplus/lib/kotlin/Function1;", "Lxyz/jpenilla/announcerplus/lib/kotlin/ExtensionFunctionType;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
    public static final class Builder
    {
        private boolean upperCase;
        @Nullable
        private BytesHexFormat.Builder _bytes;
        @Nullable
        private NumberHexFormat.Builder _number;
        
        @PublishedApi
        public Builder() {
            this.upperCase = HexFormat.Companion.getDefault().getUpperCase();
        }
        
        public final boolean getUpperCase() {
            return this.upperCase;
        }
        
        public final void setUpperCase(final boolean <set-?>) {
            this.upperCase = <set-?>;
        }
        
        @NotNull
        public final BytesHexFormat.Builder getBytes() {
            if (this._bytes == null) {
                this._bytes = new BytesHexFormat.Builder();
            }
            final BytesHexFormat.Builder bytes = this._bytes;
            Intrinsics.checkNotNull(bytes);
            return bytes;
        }
        
        @NotNull
        public final NumberHexFormat.Builder getNumber() {
            if (this._number == null) {
                this._number = new NumberHexFormat.Builder();
            }
            final NumberHexFormat.Builder number = this._number;
            Intrinsics.checkNotNull(number);
            return number;
        }
        
        @InlineOnly
        private final void bytes(final Function1<? super BytesHexFormat.Builder, Unit> builderAction) {
            Intrinsics.checkNotNullParameter(builderAction, "builderAction");
            builderAction.invoke(this.getBytes());
        }
        
        @InlineOnly
        private final void number(final Function1<? super NumberHexFormat.Builder, Unit> builderAction) {
            Intrinsics.checkNotNullParameter(builderAction, "builderAction");
            builderAction.invoke(this.getNumber());
        }
        
        @PublishedApi
        @NotNull
        public final HexFormat build() {
            final boolean upperCase = this.upperCase;
            final BytesHexFormat.Builder bytes = this._bytes;
            BytesHexFormat bytes2;
            if (bytes == null || (bytes2 = bytes.build$kotlin_stdlib()) == null) {
                bytes2 = BytesHexFormat.Companion.getDefault$kotlin_stdlib();
            }
            final NumberHexFormat.Builder number = this._number;
            NumberHexFormat number2;
            if (number == null || (number2 = number.build$kotlin_stdlib()) == null) {
                number2 = NumberHexFormat.Companion.getDefault$kotlin_stdlib();
            }
            return new HexFormat(upperCase, bytes2, number2);
        }
    }
    
    @Metadata(mv = { 1, 9, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006¨\u0006\t" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat$Companion;", "", "()V", "Default", "Lxyz/jpenilla/announcerplus/lib/kotlin/text/HexFormat;", "getDefault", "()Lkotlin/text/HexFormat;", "UpperCase", "getUpperCase", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final HexFormat getDefault() {
            return HexFormat.access$getDefault$cp();
        }
        
        @NotNull
        public final HexFormat getUpperCase() {
            return HexFormat.access$getUpperCase$cp();
        }
    }
}
