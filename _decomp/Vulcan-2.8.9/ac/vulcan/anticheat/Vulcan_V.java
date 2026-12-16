// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import me.frep.vulcan.spigot.Vulcan_a;
import java.io.PrintWriter;
import java.io.PrintStream;

public class Vulcan_V extends Error implements Vulcan_Q0
{
    private static final long serialVersionUID = 1L;
    protected Vulcan_sE Vulcan_z;
    private Throwable Vulcan_p;
    private static final long a;
    
    public Vulcan_V() {
        this.Vulcan_z = new Vulcan_sE(this);
        this.Vulcan_p = null;
    }
    
    public Vulcan_V(final String message) {
        super(message);
        this.Vulcan_z = new Vulcan_sE(this);
        this.Vulcan_p = null;
    }
    
    public Vulcan_V(final Throwable vulcan_p) {
        this.Vulcan_z = new Vulcan_sE(this);
        this.Vulcan_p = null;
        this.Vulcan_p = vulcan_p;
    }
    
    public Vulcan_V(final String message, final Throwable vulcan_p) {
        super(message);
        this.Vulcan_z = new Vulcan_sE(this);
        this.Vulcan_p = null;
        this.Vulcan_p = vulcan_p;
    }
    
    public Throwable getCause() {
        return this.Vulcan_p;
    }
    
    public String getMessage() {
        final long n = Vulcan_V.a ^ 0x15E633834003L;
        final String[] vulcan_S = Vulcan_QH.Vulcan_S();
        Throwable vulcan_p = null;
        Label_0057: {
            Vulcan_V vulcan_p2 = null;
            Label_0043: {
                Label_0030: {
                    try {
                        vulcan_p = this;
                        vulcan_p2 = this;
                        if (vulcan_S != null) {
                            break Label_0043;
                        }
                        final String s = super.getMessage();
                        if (s != null) {
                            break Label_0030;
                        }
                        break Label_0030;
                    }
                    catch (final Vulcan_QH vulcan_QH) {
                        throw a(vulcan_QH);
                    }
                    try {
                        final String s = super.getMessage();
                        if (s != null) {
                            return super.getMessage();
                        }
                    }
                    catch (final Vulcan_QH vulcan_QH2) {
                        throw a(vulcan_QH2);
                    }
                }
                vulcan_p = (vulcan_p2 = (Vulcan_V)this.Vulcan_p);
                try {
                    if (vulcan_S != null) {
                        return vulcan_p.toString();
                    }
                    if (vulcan_p2 != null) {
                        break Label_0057;
                    }
                    return null;
                }
                catch (final Vulcan_QH vulcan_QH3) {
                    throw a(vulcan_QH3);
                }
            }
            try {
                if (vulcan_p2 == null) {
                    return null;
                }
                vulcan_p = this.Vulcan_p;
            }
            catch (final Vulcan_QH vulcan_QH4) {
                throw a(vulcan_QH4);
            }
        }
        return vulcan_p.toString();
    }
    
    public String Vulcan_c(final Object[] array) {
        final int intValue = (int)array[0];
        final long value = (long)array[1] ^ 0x50D5BC374DB9L;
        try {
            if (intValue == 0) {
                return super.getMessage();
            }
        }
        catch (final Vulcan_QH vulcan_QH) {
            throw a(vulcan_QH);
        }
        return this.Vulcan_z.Vulcan_R(new Object[] { new Long(value), new Integer(intValue) });
    }
    
    public String[] Vulcan_W(final Object[] array) {
        return this.Vulcan_z.Vulcan_P(new Object[] { new Long((long)array[0] ^ 0x2E830ABC8A97L) });
    }
    
    public Throwable Vulcan_d(final Object[] array) {
        return this.Vulcan_z.Vulcan_M(new Object[] { new Long((long)array[0] ^ 0x23118AC274CL), new Integer((int)array[1]) });
    }
    
    public int Vulcan_N(final Object[] array) {
        return this.Vulcan_z.Vulcan_P(new Object[] { new Long((long)array[0] ^ 0x3EA97665AD55L) });
    }
    
    public Throwable[] Vulcan_F(final Object[] array) {
        return this.Vulcan_z.Vulcan_H(new Object[] { new Long((long)array[0] ^ 0x7FB0B05620F9L) });
    }
    
    public int Vulcan_B(final Object[] array) {
        return this.Vulcan_z.Vulcan_K(new Object[] { array[2], new Long(((long)(int)array[0] << 32 | (long)(int)array[1] << 48 >>> 32 | (long)(int)array[3] << 48 >>> 48) ^ 0x69AE8DAD10C5L), new Integer(0) });
    }
    
    public int Vulcan_m(final Object[] array) {
        return this.Vulcan_z.Vulcan_K(new Object[] { array[0], new Long((long)array[1] ^ 0x57A3EC90DF31L), new Integer((int)array[2]) });
    }
    
    public void printStackTrace() {
        this.Vulcan_z.Vulcan_U(new Object[] { new Long(Vulcan_V.a ^ 0x1EEBF4CE56B5L ^ 0x3EDE94DAE04BL) });
    }
    
    public void printStackTrace(final PrintStream printStream) {
        this.Vulcan_z.Vulcan_I(new Object[] { new Long(Vulcan_V.a ^ 0x46CACC85F232L ^ 0x57253C6A399BL), printStream });
    }
    
    public void printStackTrace(final PrintWriter printWriter) {
        this.Vulcan_z.Vulcan_S(new Object[] { printWriter, new Long(Vulcan_V.a ^ 0x1BACD639ED49L ^ 0x345716FA8D92L) });
    }
    
    public final void Vulcan_H(final Object[] array) {
        super.printStackTrace((PrintWriter)array[0]);
    }
    
    static {
        a = Vulcan_a.a(-7257497261783664202L, 2040114896829500848L, null).a(222695264116351L);
    }
    
    private static Vulcan_QH a(final Vulcan_QH vulcan_QH) {
        return vulcan_QH;
    }
}
