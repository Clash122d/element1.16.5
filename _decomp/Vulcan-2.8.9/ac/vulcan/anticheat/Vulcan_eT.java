// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.CLASS)
@Target({ ElementType.PARAMETER, ElementType.METHOD })
public @interface Vulcan_eT {
    public static final String Vulcan_f = array2[2];
    public static final String Vulcan_n = array2[3];
    public static final String Vulcan_z = array2[0];
    public static final String Vulcan_Z = array2[1];
    public static final String Vulcan_I = array2[4];
    
    String Vulcan_B() default "The method argument (if parameter was annotated) or this container (if instance method was annotated)";
    
    boolean Vulcan_F() default false;
    
    String Vulcan_P() default "This container (if the parameter was annotated) or the return value (if instance method was annotated)";
    
    boolean Vulcan_C() default false;
    
    default static {
        final String[] array = new String[5];
        int n = 0;
        String s;
        int n2 = (s = "\u000fO1gU[A5S9}\u001b]\\{\u000f1rULF>\u0007(u\u0007YC>S=fUOO(\u00079z\u001bWZ:S=p\\\u0018A)\u0007,|\u0010\u0018\\>S-f\u001b\u0018X:K-qU\u0010G=\u00071z\u0006LO5D=4\u0018]Z3H<4\u0002Y]{F6z\u001aLO/B<=\u001f\u000fO=4\u0007]Z.U64\u0003YB.Bx{\u0013\u0018Z3N+4\u0018]Z3H<e\u000fO=4\u0018]Z3H<4\u0014JI.J=z\u0001\u0018\u00062Axd\u0014JO6B,q\u0007\u0018Y:Txu\u001bVA/F,q\u0011\u0011\u000e4Ux`\u001dQ]{D7z\u0001YG5B*4]QH{N6g\u0001Y@8Bxy\u0010LF4Cxc\u0014K\u000e:I6{\u0001YZ>Cq").length();
        int n3 = 102;
        int n4 = -1;
    Label_0023:
        while (true) {
            while (true) {
                int n8;
                int n7;
                int n6;
                int n5 = n6 = (n7 = (n8 = 48));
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
                        Label_0284: {
                            if (length > 1) {
                                break Label_0284;
                            }
                            n7 = (n6 = n10);
                            do {
                                final char c = charArray[n6];
                                charArray[n7] = (char)(c ^ (n5 ^ switch (n10 % 7) {
                                    case 0 -> 107;
                                    case 1 -> 23;
                                    case 2 -> 104;
                                    case 3 -> 36;
                                    case 4 -> 69;
                                    case 5 -> 8;
                                    default -> 30;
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
                            array[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                continue Label_0023;
                            }
                            n2 = (s = "\u000en\u0010F\u0004\u000en\u0010F").length();
                            n3 = 4;
                            n4 = -1;
                            break;
                        }
                        case 0: {
                            array[n++] = intern;
                            if ((n4 += n3) < n2) {
                                n3 = s.charAt(n4);
                                break;
                            }
                            break Label_0023;
                        }
                    }
                    n5 = (n6 = (n7 = (n8 = 17)));
                    ++n4;
                    final String s4 = s;
                    final int beginIndex2 = n4;
                    s3 = s4.substring(beginIndex2, beginIndex2 + n3);
                    n9 = 0;
                }
            }
            break;
        }
        final String[] array2 = array;
    }
}
