// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.io.PrintWriter;
import java.io.PrintStream;

public class Vulcan_so extends UnsupportedOperationException implements Vulcan_Q0
{
    private static final String Vulcan_v;
    private static final long serialVersionUID = -6894122266938754088L;
    private Vulcan_sE Vulcan_C;
    private Throwable Vulcan_E;
    private static final long a;
    private static final String[] b;
    
    public Vulcan_so() {
        super(Vulcan_so.b[1]);
        this.Vulcan_C = new Vulcan_sE(this);
    }
    
    public Vulcan_so(final String s) {
        final long n = Vulcan_so.a ^ 0x449386F2BCDDL;
        super((s == null) ? Vulcan_so.b[0] : s);
        this.Vulcan_C = new Vulcan_sE(this);
    }
    
    public Vulcan_so(final Throwable vulcan_E) {
        super(Vulcan_so.b[1]);
        this.Vulcan_C = new Vulcan_sE(this);
        this.Vulcan_E = vulcan_E;
    }
    
    public Vulcan_so(final String s, final Throwable vulcan_E) {
        final long n = Vulcan_so.a ^ 0x6684E1E5646AL;
        super((s == null) ? Vulcan_so.b[1] : s);
        this.Vulcan_C = new Vulcan_sE(this);
        this.Vulcan_E = vulcan_E;
    }
    
    public Vulcan_so(final Class obj) {
        final long n = Vulcan_so.a ^ 0x30B76F7E08BCL;
        super((obj == null) ? Vulcan_so.b[1] : (Vulcan_so.b[2] + obj));
        this.Vulcan_C = new Vulcan_sE(this);
    }
    
    public Throwable getCause() {
        return this.Vulcan_E;
    }
    
    public String getMessage() {
        final long n = Vulcan_so.a ^ 0x4C783BB63EC9L;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        Throwable vulcan_E = null;
        Label_0057: {
            Vulcan_so vulcan_E2 = null;
            Label_0043: {
                Label_0030: {
                    try {
                        vulcan_E = this;
                        vulcan_E2 = this;
                        if (!vulcan_t) {
                            break Label_0043;
                        }
                        final String s = super.getMessage();
                        if (s != null) {
                            break Label_0030;
                        }
                        break Label_0030;
                    }
                    catch (final Vulcan_so vulcan_so) {
                        throw a(vulcan_so);
                    }
                    try {
                        final String s = super.getMessage();
                        if (s != null) {
                            return super.getMessage();
                        }
                    }
                    catch (final Vulcan_so vulcan_so2) {
                        throw a(vulcan_so2);
                    }
                }
                vulcan_E = (vulcan_E2 = (Vulcan_so)this.Vulcan_E);
                try {
                    if (!vulcan_t) {
                        return vulcan_E.toString();
                    }
                    if (vulcan_E2 != null) {
                        break Label_0057;
                    }
                    return null;
                }
                catch (final Vulcan_so vulcan_so3) {
                    throw a(vulcan_so3);
                }
            }
            try {
                if (vulcan_E2 == null) {
                    return null;
                }
                vulcan_E = this.Vulcan_E;
            }
            catch (final Vulcan_so vulcan_so4) {
                throw a(vulcan_so4);
            }
        }
        return vulcan_E.toString();
    }
    
    public String Vulcan_c(final Object[] array) {
        final int intValue = (int)array[0];
        final long value = (long)array[1] ^ 0x50D5BC374DB9L;
        try {
            if (intValue == 0) {
                return super.getMessage();
            }
        }
        catch (final Vulcan_so vulcan_so) {
            throw a(vulcan_so);
        }
        return this.Vulcan_C.Vulcan_R(new Object[] { new Long(value), new Integer(intValue) });
    }
    
    public String[] Vulcan_W(final Object[] array) {
        return this.Vulcan_C.Vulcan_P(new Object[] { new Long((long)array[0] ^ 0x2E830ABC8A97L) });
    }
    
    public Throwable Vulcan_d(final Object[] array) {
        return this.Vulcan_C.Vulcan_M(new Object[] { new Long((long)array[0] ^ 0x23118AC274CL), new Integer((int)array[1]) });
    }
    
    public int Vulcan_N(final Object[] array) {
        return this.Vulcan_C.Vulcan_P(new Object[] { new Long((long)array[0] ^ 0x3EA97665AD55L) });
    }
    
    public Throwable[] Vulcan_F(final Object[] array) {
        return this.Vulcan_C.Vulcan_H(new Object[] { new Long((long)array[0] ^ 0x7FB0B05620F9L) });
    }
    
    public int Vulcan_B(final Object[] array) {
        return this.Vulcan_C.Vulcan_K(new Object[] { array[2], new Long(((long)(int)array[0] << 32 | (long)(int)array[1] << 48 >>> 32 | (long)(int)array[3] << 48 >>> 48) ^ 0x69AE8DAD10C5L), new Integer(0) });
    }
    
    public int Vulcan_m(final Object[] array) {
        return this.Vulcan_C.Vulcan_K(new Object[] { array[0], new Long((long)array[1] ^ 0x57A3EC90DF31L), new Integer((int)array[2]) });
    }
    
    public void printStackTrace() {
        this.Vulcan_C.Vulcan_U(new Object[] { new Long(Vulcan_so.a ^ 0x5DC27099D226L ^ 0xFA1B24E199FL) });
    }
    
    public void printStackTrace(final PrintStream printStream) {
        this.Vulcan_C.Vulcan_I(new Object[] { new Long(Vulcan_so.a ^ 0x25464C9A978CL ^ 0x46FF1EB62162L), printStream });
    }
    
    public void printStackTrace(final PrintWriter printWriter) {
        this.Vulcan_C.Vulcan_S(new Object[] { printWriter, new Long(Vulcan_so.a ^ 0x2361BB1D133AL ^ 0x7ECCD91D0EA6L) });
    }
    
    public final void Vulcan_H(final Object[] array) {
        super.printStackTrace((PrintWriter)array[0]);
    }
    
    static {
        a = Vulcan_a.a(-2316354216138477758L, -1934846700739165725L, null).a(192514772224839L);
        final String[] b2 = new String[3];
        int n = 0;
        final String s;
        final int length = (s = "L\u0012N5[^B/\u0013E$[^\\\u007f\u0011O=\u001eYEj\u0019\u0017L\u0012N5[^B/\u0013E$[^\\\u007f\u0011O=\u001eYEj\u0019\u001bL\u0012N5[^B/\u0013E$[^\\\u007f\u0011O=\u001eYEj\u0019\n9\u0015\u0017").length();
        int char1 = 23;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 98);
            ++index;
            final String s2 = s;
            final int beginIndex = index;
            final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
            final int length2 = charArray.length;
            int n5 = 0;
            while (true) {
                Label_0172: {
                    if (length2 > 1) {
                        break Label_0172;
                    }
                    n4 = (n3 = n5);
                    do {
                        final char c = charArray[n3];
                        charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                            case 0 -> 109;
                            case 1 -> 31;
                            case 2 -> 72;
                            case 3 -> 50;
                            case 4 -> 25;
                            case 5 -> 85;
                            default -> 83;
                        }));
                        ++n5;
                    } while (n2 == 0);
                }
                if (length2 > n5) {
                    continue;
                }
                break;
            }
            b2[n++] = new String(charArray).intern();
            if ((index += char1) >= length) {
                break;
            }
            char1 = s.charAt(index);
        }
        b = b2;
        Vulcan_v = Vulcan_so.b[1];
    }
    
    private static Vulcan_so a(final Vulcan_so vulcan_so) {
        return vulcan_so;
    }
}
