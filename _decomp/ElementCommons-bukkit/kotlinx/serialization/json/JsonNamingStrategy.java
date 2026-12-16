// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.SerialDescriptor;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlinx.serialization.ExperimentalSerializationApi;

@ExperimentalSerializationApi
@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u00e7\u0080\u0001\u0018\u0000 \t2\u00020\u0001:\u0001\tJ \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H&¨\u0006\n" }, d2 = { "Lkotlinx/serialization/json/JsonNamingStrategy;", "", "serialNameForJson", "", "descriptor", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "elementIndex", "", "serialName", "Builtins", "kotlinx-serialization-json" })
public interface JsonNamingStrategy
{
    @NotNull
    public static final Builtins Builtins = JsonNamingStrategy.Builtins.$$INSTANCE;
    
    @NotNull
    String serialNameForJson(@NotNull final SerialDescriptor p0, final int p1, @NotNull final String p2);
    
    @ExperimentalSerializationApi
    @Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\f\n\u0000\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\n\u0010\u0003\u001a\u0004\b\u000b\u0010\b¨\u0006\u0011" }, d2 = { "Lkotlinx/serialization/json/JsonNamingStrategy$Builtins;", "", "<init>", "()V", "SnakeCase", "Lkotlinx/serialization/json/JsonNamingStrategy;", "getSnakeCase$annotations", "getSnakeCase", "()Lkotlinx/serialization/json/JsonNamingStrategy;", "KebabCase", "getKebabCase$annotations", "getKebabCase", "convertCamelCase", "", "serialName", "delimiter", "", "kotlinx-serialization-json" })
    @SourceDebugExtension({ "SMAP\nJsonNamingStrategy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonNamingStrategy.kt\nkotlinx/serialization/json/JsonNamingStrategy$Builtins\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,178:1\n1179#2:179\n1180#2:181\n1#3:180\n*S KotlinDebug\n*F\n+ 1 JsonNamingStrategy.kt\nkotlinx/serialization/json/JsonNamingStrategy$Builtins\n*L\n149#1:179\n149#1:181\n*E\n" })
    public static final class Builtins
    {
        static final /* synthetic */ Builtins $$INSTANCE;
        @NotNull
        private static final JsonNamingStrategy SnakeCase;
        @NotNull
        private static final JsonNamingStrategy KebabCase;
        
        private Builtins() {
        }
        
        @NotNull
        public final JsonNamingStrategy getSnakeCase() {
            return Builtins.SnakeCase;
        }
        
        @NotNull
        public final JsonNamingStrategy getKebabCase() {
            return Builtins.KebabCase;
        }
        
        private final String convertCamelCase(final String serialName, final char delimiter) {
            final StringBuilder $this$convertCamelCase_u24lambda_u241;
            final StringBuilder sb = $this$convertCamelCase_u24lambda_u241 = new StringBuilder(serialName.length() * 2);
            final int n = 0;
            Object bufferedChar = null;
            int previousUpperCharsCount = 0;
            final CharSequence $this$forEach$iv = serialName;
            final int $i$f$forEach = 0;
            for (int i = 0; i < $this$forEach$iv.length(); ++i) {
                final char c;
                final char element$iv = c = $this$forEach$iv.charAt(i);
                final int n2 = 0;
                if (Character.isUpperCase(c)) {
                    if (previousUpperCharsCount == 0 && $this$convertCamelCase_u24lambda_u241.length() > 0 && StringsKt___StringsKt.last($this$convertCamelCase_u24lambda_u241) != delimiter) {
                        $this$convertCamelCase_u24lambda_u241.append(delimiter);
                    }
                    final Object o = bufferedChar;
                    if (o != null) {
                        final char p0 = (char)o;
                        final int n3 = 0;
                        $this$convertCamelCase_u24lambda_u241.append(p0);
                    }
                    ++previousUpperCharsCount;
                    bufferedChar = Character.toLowerCase(c);
                }
                else {
                    if (bufferedChar != null) {
                        if (previousUpperCharsCount > 1 && Character.isLetter(c)) {
                            $this$convertCamelCase_u24lambda_u241.append(delimiter);
                        }
                        $this$convertCamelCase_u24lambda_u241.append((char)bufferedChar);
                        previousUpperCharsCount = 0;
                        bufferedChar = null;
                    }
                    $this$convertCamelCase_u24lambda_u241.append(c);
                }
            }
            if (bufferedChar != null) {
                $this$convertCamelCase_u24lambda_u241.append((char)bufferedChar);
            }
            final String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        
        static {
            $$INSTANCE = new Builtins();
            SnakeCase = (JsonNamingStrategy)new JsonNamingStrategy$Builtins$SnakeCase.JsonNamingStrategy$Builtins$SnakeCase$1();
            KebabCase = (JsonNamingStrategy)new JsonNamingStrategy$Builtins$KebabCase.JsonNamingStrategy$Builtins$KebabCase$1();
        }
    }
}
