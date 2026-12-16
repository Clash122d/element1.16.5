// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

public final class Vulcan__I extends Vulcan__u
{
    public int Vulcan__;
    public int Vulcan_d;
    public int Vulcan_N;
    private static final String Vulcan_V;
    
    private Vulcan__I(final int vulcan__, final int vulcan_d, final int vulcan_N) {
        super(0, 0, 0);
        this.Vulcan__ = vulcan__;
        this.Vulcan_d = vulcan_d;
        this.Vulcan_N = vulcan_N;
    }
    
    @Override
    public int Vulcan_O(final Object[] array) {
        return this.Vulcan__;
    }
    
    @Override
    public int Vulcan_A(final Object[] array) {
        return this.Vulcan_d;
    }
    
    @Override
    public int Vulcan_m(final Object[] array) {
        return this.Vulcan_N;
    }
    
    @Override
    public Vulcan__4 Vulcan_j(final Object[] array) {
        return super.Vulcan_J(new Object[] { array[0] });
    }
    
    Vulcan__I(final int n, final int n2, final int n3, final Object o) {
        this(n, n2, n3);
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 4);
        final char[] charArray = "ntr\u001e\u0005=*\u001f\u000b\u001f\u0017".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0132: {
                if (length > 1) {
                    break Label_0132;
                }
                n3 = (n2 = n4);
                do {
                    final char c = charArray[n2];
                    charArray[n3] = (char)(c ^ (n ^ switch (n4 % 7) {
                        case 0 -> 41;
                        case 1 -> 60;
                        case 2 -> 41;
                        case 3 -> 42;
                        case 4 -> 49;
                        case 5 -> 9;
                        default -> 30;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                Vulcan_V = new String(charArray).intern();
                final String vulcan_V = Vulcan__I.Vulcan_V;
                return;
            }
            continue;
        }
    }
}
