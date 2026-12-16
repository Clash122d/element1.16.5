// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import org.bukkit.entity.Entity;

public class Vulcan_Ns
{
    private Vulcan__u Vulcan_W;
    public Vulcan_N4 Vulcan_G;
    public Vulcan_L Vulcan_S;
    public Vulcan__7 Vulcan__;
    public Entity Vulcan_A;
    private static final String[] a;
    
    public Vulcan_Ns(final Vulcan__7 vulcan__7, final Vulcan_L vulcan_L, final Vulcan__u vulcan__u) {
        this(Vulcan_N4.BLOCK, vulcan__7, vulcan_L, vulcan__u);
    }
    
    public Vulcan_Ns(final Vulcan__7 vulcan__7, final Vulcan_L vulcan_L) {
        this(Vulcan_N4.BLOCK, vulcan__7, vulcan_L, Vulcan__u.Vulcan_v);
    }
    
    public Vulcan_Ns(final Entity entity) {
        this(entity, new Vulcan__7(entity.getLocation().getX(), entity.getLocation().getY(), entity.getLocation().getZ()));
    }
    
    public Vulcan_Ns(final Vulcan_N4 vulcan_G, final Vulcan__7 vulcan__7, final Vulcan_L vulcan_S, final Vulcan__u vulcan_W) {
        this.Vulcan_G = vulcan_G;
        this.Vulcan_W = vulcan_W;
        this.Vulcan_S = vulcan_S;
        this.Vulcan__ = new Vulcan__7(vulcan__7.Vulcan_N, vulcan__7.Vulcan_h, vulcan__7.Vulcan_L);
    }
    
    public Vulcan_Ns(final Entity vulcan_A, final Vulcan__7 vulcan__) {
        this.Vulcan_G = Vulcan_N4.ENTITY;
        this.Vulcan_A = vulcan_A;
        this.Vulcan__ = vulcan__;
    }
    
    public Vulcan__u Vulcan_l(final Object[] array) {
        return this.Vulcan_W;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        final String[] a = Vulcan_Ns.a;
        return sb.append(a[4]).append(this.Vulcan_G).append(a[2]).append(this.Vulcan_W).append(a[0]).append(this.Vulcan_S).append(a[1]).append(this.Vulcan__).append(a[3]).append(this.Vulcan_A).append('}').toString();
    }
    
    static {
        final String[] a2 = new String[5];
        int n = 0;
        String s;
        int n2 = (s = "TtU\u0003\u0006TtCQ\u001d\u001e\u000bTtQR\u0001@*\b;@\u0003").length();
        int n3 = 4;
        int n4 = -1;
    Label_0021:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 59));
                ++n4;
                final String s2 = s;
                final int beginIndex = n4;
                String s3 = s2.substring(beginIndex, beginIndex + n3);
                int n9 = -1;
                while (true) {
                    final char[] charArray = s3.toCharArray();
                    final int length = charArray.length;
                    int n10 = 0;
                    while (true) {
                        Label_0247: {
                            if (length > 1) {
                                break Label_0247;
                            }
                            n7 = (n6 = n10);
                            do {
                                final char c = charArray[n6];
                                charArray[n7] = (char)(c ^ (n5 ^ switch (n10 % 7) {
                                    case 0 -> 67;
                                    case 1 -> 111;
                                    case 2 -> 8;
                                    case 3 -> 5;
                                    case 4 -> 85;
                                    case 5 -> 24;
                                    default -> 122;
                                }));
                                ++n10;
                            } while (n8 == 0);
                        }
                        if (length > n10) {
                            continue;
                        }
                        break;
                    }
                    final String intern = new String(charArray).intern();
                    switch (n9) {
                        default: {
                            a2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                continue Label_0021;
                            }
                            n2 = (s = "kKio%u\n>V\u000f\u000f\u0002xS4o\u000b+\u001fwu(l\u001bz").length();
                            n3 = 9;
                            n4 = -1;
                            break;
                        }
                        case 0: {
                            a2[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                break;
                            }
                            break Label_0021;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 4)));
                    ++n4;
                    final String s4 = s;
                    final int beginIndex2 = n4;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n3);
                    n9 = 0;
                }
            }
            break;
        }
        a = a2;
    }
}
