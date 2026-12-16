// 
// Decompiled by Procyon v0.6.0
// 

package ac.vulcan.anticheat;

import java.io.ByteArrayInputStream;
import java.io.ObjectInputStream;
import java.io.InputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.Serializable;

public class Vulcan_a
{
    private static final long a;
    private static final String[] b;
    
    public static Object Vulcan_w(final Object[] array) {
        final Serializable s = (Serializable)array[0];
        final long n = Vulcan_a.a ^ (long)array[1];
        final long n2 = n ^ 0x167CF9E05F19L;
        return Vulcan_L(new Object[] { new Long(n ^ 0x554DAAD449D6L), Vulcan_d(new Object[] { s, new Integer((int)(n2 >>> 32)), new Integer((int)(n2 << 32 >>> 32)) }) });
    }
    
    public static void Vulcan_I(final Object[] array) {
        final long longValue = (long)array[0];
        final Serializable obj = (Serializable)array[1];
        final OutputStream out = (OutputStream)array[2];
        final long n = Vulcan_a.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        try {
            if (out == null) {
                throw new IllegalArgumentException(Vulcan_a.b[2]);
            }
        }
        catch (final IOException ex) {
            throw a(ex);
        }
        ObjectOutputStream objectOutputStream = null;
        try {
            objectOutputStream = new ObjectOutputStream(out);
            objectOutputStream.writeObject(obj);
            try {
                final ObjectOutputStream objectOutputStream2 = objectOutputStream;
                if (!vulcan_t || objectOutputStream2 != null) {
                    objectOutputStream2.close();
                }
            }
            catch (final IOException ex2) {}
        }
        catch (final IOException ex3) {
            throw new Vulcan_QB(ex3);
        }
        finally {
            try {
                Label_0139: {
                    ObjectOutputStream objectOutputStream3 = null;
                    Label_0136: {
                        try {
                            objectOutputStream3 = objectOutputStream;
                            if (!vulcan_t) {
                                break Label_0136;
                            }
                            if (objectOutputStream3 == null) {
                                break Label_0139;
                            }
                        }
                        catch (final IOException ex4) {
                            throw a(ex4);
                        }
                    }
                    objectOutputStream3.close();
                }
            }
            catch (final IOException ex5) {}
        }
    }
    
    public static byte[] Vulcan_d(final Object[] array) {
        final Serializable s = (Serializable)array[0];
        final long value = ((long)(int)array[1] << 32 | (long)(int)array[2] << 32 >>> 32) ^ Vulcan_a.a ^ 0x5E55AE8D78C6L;
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        Vulcan_I(new Object[] { new Long(value), s, byteArrayOutputStream });
        return byteArrayOutputStream.toByteArray();
    }
    
    public static Object Vulcan_T(final Object[] array) {
        final long longValue = (long)array[0];
        final InputStream in = (InputStream)array[1];
        final long n = Vulcan_a.a ^ longValue;
        final boolean vulcan_t = Vulcan_B.Vulcan_t();
        try {
            if (in == null) {
                throw new IllegalArgumentException(Vulcan_a.b[1]);
            }
        }
        catch (final IOException ex) {
            throw a(ex);
        }
        ObjectInputStream objectInputStream = null;
        try {
            objectInputStream = new ObjectInputStream(in);
            return objectInputStream.readObject();
        }
        catch (final ClassNotFoundException ex2) {
            throw new Vulcan_QB(ex2);
        }
        catch (final IOException ex3) {
            throw new Vulcan_QB(ex3);
        }
        finally {
            try {
                Label_0149: {
                    ObjectInputStream objectInputStream2 = null;
                    Label_0146: {
                        try {
                            objectInputStream2 = objectInputStream;
                            if (!vulcan_t) {
                                break Label_0146;
                            }
                            if (objectInputStream2 == null) {
                                break Label_0149;
                            }
                        }
                        catch (final IOException ex4) {
                            throw a(ex4);
                        }
                    }
                    objectInputStream2.close();
                }
            }
            catch (final IOException ex5) {}
        }
    }
    
    public static Object Vulcan_L(final Object[] array) {
        final long longValue = (long)array[0];
        final byte[] buf = (byte[])array[1];
        final long value = Vulcan_a.a ^ longValue ^ 0x377087D5ED5FL;
        try {
            if (buf == null) {
                throw new IllegalArgumentException(Vulcan_a.b[0]);
            }
        }
        catch (final IllegalArgumentException ex) {
            throw a(ex);
        }
        return Vulcan_T(new Object[] { new Long(value), new ByteArrayInputStream(buf) });
    }
    
    static {
        a = me.frep.vulcan.spigot.Vulcan_a.a(-2473656776154398635L, 5145157167310239340L, null).a(18398282484038L);
        final String[] b2 = new String[3];
        int n = 0;
        final String s;
        final int length = (s = "q\u0001a/\u00152&@2Y/\u001a>!QIj`\u0003k0@Ijz\u001b' q\u0001a/>%\"P\u001dW{\u0005.3HIiz\u0004?rK\u0006p/\u0015.rK\u001chc!q\u0001a/8>&U\u001cp\\\u000397D\u0004$b\u00028&\u0005\u0007k{W)7\u0005\u0007qc\u001b").length();
        int char1 = 27;
        int index = -1;
        while (true) {
            int n4;
            int n3;
            final int n2 = n3 = (n4 = 112);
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
                            case 0 -> 85;
                            case 1 -> 25;
                            case 2 -> 116;
                            case 3 -> 127;
                            case 4 -> 7;
                            case 5 -> 59;
                            default -> 34;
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
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
}
