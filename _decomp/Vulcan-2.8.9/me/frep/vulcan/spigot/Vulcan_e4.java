// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot;

import java.util.Base64;
import java.security.spec.AlgorithmParameterSpec;
import java.security.Key;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.Cipher;

public class Vulcan_e4 implements Vulcan_ey
{
    private static String[] Vulcan_W;
    private static final String[] b;
    
    @Override
    public byte[] Vulcan_A(final Object[] array) {
        final byte[] src = (byte[])array[0];
        final byte[] key = (byte[])array[1];
        final byte[] iv = (byte[])array[2];
        try {
            final String[] b = Vulcan_e4.b;
            final Cipher instance = Cipher.getInstance(b[0]);
            instance.init(2, new SecretKeySpec(key, 0, key.length, b[1]), new IvParameterSpec(iv));
            return instance.doFinal(Base64.getDecoder().decode(src));
        }
        catch (final Exception ex) {
            ex.printStackTrace();
            return new byte[0];
        }
    }
    
    @Override
    public String Vulcan_J(final Object[] array) {
        return Vulcan_e4.b[2];
    }
    
    public static void Vulcan_G(final String[] vulcan_W) {
        Vulcan_e4.Vulcan_W = vulcan_W;
    }
    
    public static String[] Vulcan_x() {
        return Vulcan_e4.Vulcan_W;
    }
    
    static {
        final String[] b2 = new String[3];
        final String[] array = null;
        int n = 0;
        Vulcan_G(array);
        final String s;
        final int length = (s = "V\u001e\u000fL6 X8\u000b\u0017 &WKv?8\n\u001b\u0005\u0003V\u001e\u000f\u0003V\u001e\u000f").length();
        int char1 = 20;
        int index = -1;
        Label_0026: {
            break Label_0026;
            do {
                char1 = s.charAt(index);
                int n4;
                int n3;
                final int n2 = n3 = (n4 = 76);
                ++index;
                final String s2 = s;
                final int beginIndex = index;
                final char[] charArray = s2.substring(beginIndex, beginIndex + char1).toCharArray();
                final int length2 = charArray.length;
                int n5 = 0;
                while (true) {
                    Label_0196: {
                        if (length2 > 1) {
                            break Label_0196;
                        }
                        n4 = (n3 = n5);
                        do {
                            final char c = charArray[n3];
                            charArray[n4] = (char)(c ^ (n2 ^ switch (n5 % 7) {
                                case 0 -> 91;
                                case 1 -> 23;
                                case 2 -> 16;
                                case 3 -> 47;
                                case 4 -> 57;
                                case 5 -> 46;
                                default -> 87;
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
            } while ((index += char1) < length);
        }
        b = b2;
    }
}
