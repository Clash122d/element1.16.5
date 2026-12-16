// 
// Decompiled by Procyon v0.6.0
// 

package kotlinx.serialization.json.internal;

import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u0005\n\u0000\b\u00c0\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0002J\b\u0010\n\u001a\u00020\tH\u0002J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002J\u0018\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u0010\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013" }, d2 = { "Lkotlinx/serialization/json/internal/CharMappings;", "", "<init>", "()V", "ESCAPE_2_CHAR", "", "CHAR_TO_TOKEN", "", "initEscape", "", "initCharToToken", "initC2ESC", "c", "", "esc", "", "initC2TC", "cl", "", "kotlinx-serialization-json" })
public final class CharMappings
{
    @NotNull
    public static final CharMappings INSTANCE;
    @JvmField
    @NotNull
    public static final char[] ESCAPE_2_CHAR;
    @JvmField
    @NotNull
    public static final byte[] CHAR_TO_TOKEN;
    
    private CharMappings() {
    }
    
    private final void initEscape() {
        for (int i = 0; i < 32; ++i) {
            this.initC2ESC(i, 'u');
        }
        this.initC2ESC(8, 'b');
        this.initC2ESC(9, 't');
        this.initC2ESC(10, 'n');
        this.initC2ESC(12, 'f');
        this.initC2ESC(13, 'r');
        this.initC2ESC('/', '/');
        this.initC2ESC('\"', '\"');
        this.initC2ESC('\\', '\\');
    }
    
    private final void initCharToToken() {
        for (int i = 0; i < 33; ++i) {
            this.initC2TC(i, (byte)127);
        }
        this.initC2TC(9, (byte)3);
        this.initC2TC(10, (byte)3);
        this.initC2TC(13, (byte)3);
        this.initC2TC(32, (byte)3);
        this.initC2TC(',', (byte)4);
        this.initC2TC(':', (byte)5);
        this.initC2TC('{', (byte)6);
        this.initC2TC('}', (byte)7);
        this.initC2TC('[', (byte)8);
        this.initC2TC(']', (byte)9);
        this.initC2TC('\"', (byte)1);
        this.initC2TC('\\', (byte)2);
    }
    
    private final void initC2ESC(final int c, final char esc) {
        if (esc != 'u') {
            CharMappings.ESCAPE_2_CHAR[esc] = (char)c;
        }
    }
    
    private final void initC2ESC(final char c, final char esc) {
        this.initC2ESC((int)c, esc);
    }
    
    private final void initC2TC(final int c, final byte cl) {
        CharMappings.CHAR_TO_TOKEN[c] = cl;
    }
    
    private final void initC2TC(final char c, final byte cl) {
        this.initC2TC((int)c, cl);
    }
    
    static {
        INSTANCE = new CharMappings();
        ESCAPE_2_CHAR = new char[117];
        CHAR_TO_TOKEN = new byte[126];
        CharMappings.INSTANCE.initEscape();
        CharMappings.INSTANCE.initCharToToken();
    }
}
