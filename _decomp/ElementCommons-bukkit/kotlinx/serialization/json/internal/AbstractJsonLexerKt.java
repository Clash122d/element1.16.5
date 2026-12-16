// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 2, xi = 48, d1 = { "\u0000\"\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\n\n\u0002\u0010\u0005\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\b\u001a\u0010\u0010#\u001a\u00020\u00012\u0006\u0010$\u001a\u00020\u0013H\u0000\u001a\u0010\u0010%\u001a\u00020\u00132\u0006\u0010&\u001a\u00020\bH\u0000\u001a\u0010\u0010'\u001a\u00020\b2\u0006\u0010&\u001a\u00020 H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\r\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000e\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u000f\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0010\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0011\u001a\u00020\bX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0012\u001a\u00020\u0013X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0014\u001a\u00020\u0013X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0015\u001a\u00020\u0013X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0016\u001a\u00020\u0013X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0017\u001a\u00020\u0013X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0018\u001a\u00020\u0013X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0019\u001a\u00020\u0013X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001a\u001a\u00020\u0013X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001b\u001a\u00020\u0013X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001c\u001a\u00020\u0013X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001d\u001a\u00020\u0013X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001e\u001a\u00020\u0013X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u001f\u001a\u00020 X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010!\u001a\u00020 X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\"\u001a\u00020 X\u0080T¢\u0006\u0002\n\u0000¨\u0006(" }, d2 = { "lenientHint", "", "coerceInputValuesHint", "specialFlowingValuesHint", "ignoreUnknownKeysHint", "allowStructuredMapKeysHint", "NULL", "COMMA", "", "COLON", "BEGIN_OBJ", "END_OBJ", "BEGIN_LIST", "END_LIST", "STRING", "STRING_ESC", "INVALID", "UNICODE_ESC", "TC_OTHER", "", "TC_STRING", "TC_STRING_ESC", "TC_WHITESPACE", "TC_COMMA", "TC_COLON", "TC_BEGIN_OBJ", "TC_END_OBJ", "TC_BEGIN_LIST", "TC_END_LIST", "TC_EOF", "TC_INVALID", "CTC_MAX", "", "ESC2C_MAX", "asciiCaseMask", "tokenDescription", "token", "charToTokenClass", "c", "escapeToChar", "kotlinx-serialization-json" })
public final class AbstractJsonLexerKt
{
    @NotNull
    public static final String lenientHint = "Use 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.";
    @NotNull
    public static final String coerceInputValuesHint = "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.";
    @NotNull
    public static final String specialFlowingValuesHint = "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'";
    @NotNull
    public static final String ignoreUnknownKeysHint = "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.";
    @NotNull
    public static final String allowStructuredMapKeysHint = "Use 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.";
    @NotNull
    public static final String NULL = "null";
    public static final char COMMA = ',';
    public static final char COLON = ':';
    public static final char BEGIN_OBJ = '{';
    public static final char END_OBJ = '}';
    public static final char BEGIN_LIST = '[';
    public static final char END_LIST = ']';
    public static final char STRING = '\"';
    public static final char STRING_ESC = '\\';
    public static final char INVALID = '\0';
    public static final char UNICODE_ESC = 'u';
    public static final byte TC_OTHER = 0;
    public static final byte TC_STRING = 1;
    public static final byte TC_STRING_ESC = 2;
    public static final byte TC_WHITESPACE = 3;
    public static final byte TC_COMMA = 4;
    public static final byte TC_COLON = 5;
    public static final byte TC_BEGIN_OBJ = 6;
    public static final byte TC_END_OBJ = 7;
    public static final byte TC_BEGIN_LIST = 8;
    public static final byte TC_END_LIST = 9;
    public static final byte TC_EOF = 10;
    public static final byte TC_INVALID = Byte.MAX_VALUE;
    private static final int CTC_MAX = 126;
    private static final int ESC2C_MAX = 117;
    public static final int asciiCaseMask = 32;
    
    @NotNull
    public static final String tokenDescription(final byte token) {
        return (token == 1) ? "quotation mark '\"'" : ((token == 2) ? "string escape sequence '\\'" : ((token == 4) ? "comma ','" : ((token == 5) ? "colon ':'" : ((token == 6) ? "start of the object '{'" : ((token == 7) ? "end of the object '}'" : ((token == 8) ? "start of the array '['" : ((token == 9) ? "end of the array ']'" : ((token == 10) ? "end of the input" : ((token == 127) ? "invalid token" : "valid token")))))))));
    }
    
    public static final byte charToTokenClass(final char c) {
        return (byte)((c < '~') ? CharMappings.CHAR_TO_TOKEN[c] : 0);
    }
    
    public static final char escapeToChar(final int c) {
        return (c < 117) ? CharMappings.ESCAPE_2_CHAR[c] : '\0';
    }
}
