// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import org.bukkit.entity.Entity;

public class Vulcan_h
{
    private Vulcan__u Vulcan_c;
    public Vulcan_QI Vulcan_L;
    public Vulcan_L Vulcan_W;
    public Vulcan_J Vulcan_m;
    public Entity Vulcan_P;
    private static final String[] a;
    
    public Vulcan_h(final Vulcan_J vulcan_J, final Vulcan_L vulcan_L, final Vulcan__u vulcan__u) {
        this(Vulcan_QI.BLOCK, vulcan_J, vulcan_L, vulcan__u);
    }
    
    public Vulcan_h(final Vulcan_J vulcan_J, final Vulcan_L vulcan_L) {
        this(Vulcan_QI.BLOCK, vulcan_J, vulcan_L, Vulcan__u.Vulcan_v);
    }
    
    public Vulcan_h(final Entity entity) {
        this(entity, new Vulcan_J(entity.getLocation().getX(), entity.getLocation().getY(), entity.getLocation().getZ()));
    }
    
    public Vulcan_h(final Vulcan_QI vulcan_L, final Vulcan_J vulcan_J, final Vulcan_L vulcan_W, final Vulcan__u vulcan_c) {
        this.Vulcan_L = vulcan_L;
        this.Vulcan_c = vulcan_c;
        this.Vulcan_W = vulcan_W;
        this.Vulcan_m = new Vulcan_J(vulcan_J.Vulcan_O(new Object[0]), vulcan_J.Vulcan_f(new Object[0]), vulcan_J.Vulcan_Q(new Object[0]));
    }
    
    public Vulcan_h(final Entity vulcan_P, final Vulcan_J vulcan_m) {
        this.Vulcan_L = Vulcan_QI.ENTITY;
        this.Vulcan_P = vulcan_P;
        this.Vulcan_m = vulcan_m;
    }
    
    public Vulcan__u Vulcan_r(final Object[] array) {
        return this.Vulcan_c;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        final String[] a = Vulcan_h.a;
        return sb.append(a[2]).append(this.Vulcan_L).append(a[0]).append(this.Vulcan_c).append(a[4]).append(this.Vulcan_W).append(a[1]).append(this.Vulcan_m).append(a[3]).append(this.Vulcan_P).append('}').toString();
    }
    
    static {
        final String[] a2 = new String[5];
        int n = 0;
        String s;
        int n2 = (s = "8\u0000OaF8:dO^0\u00068\u0000]bZf\u000f\\IY_L($xTVyP+4)").length();
        int n3 = 11;
        int n4 = -1;
    Label_0022:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 35));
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
                        Label_0251: {
                            if (length > 1) {
                                break Label_0251;
                            }
                            n7 = (n6 = n10);
                            do {
                                final char c = charArray[n6];
                                charArray[n7] = (char)(c ^ (n5 ^ switch (n10 % 7) {
                                    case 0 -> 55;
                                    case 1 -> 3;
                                    case 2 -> 14;
                                    case 3 -> 46;
                                    case 4 -> 10;
                                    case 5 -> 120;
                                    default -> 114;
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
                                continue Label_0022;
                            }
                            n2 = (s = "Ay1\u001a$K\\\u0014d\u0004Ay2I").length();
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
                            break Label_0022;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 90)));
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
