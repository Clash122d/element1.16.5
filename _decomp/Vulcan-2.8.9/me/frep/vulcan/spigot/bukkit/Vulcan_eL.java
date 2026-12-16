// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.bukkit;

import com.google.gson.JsonObject;
import java.util.concurrent.Callable;

public class Vulcan_eL extends Vulcan_eK
{
    private final Callable Vulcan_V;
    private static final String c;
    
    public Vulcan_eL(final String s, final Callable vulcan_V) {
        super(s);
        this.Vulcan_V = vulcan_V;
    }
    
    @Override
    protected JsonObject Vulcan_G(final Object[] array) {
        final long longValue = (long)array[0];
        final int[] vulcan__ = Vulcan_eK.Vulcan__();
        final JsonObject jsonObject = new JsonObject();
        final String s = this.Vulcan_V.call();
        final int[] array2 = vulcan__;
        Label_0071: {
            String s2;
            try {
                s2 = s;
                if (longValue <= 0L || array2 != null) {
                    break Label_0071;
                }
                if (s2 == null) {
                    break Label_0071;
                }
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            try {
                if (s2.isEmpty()) {
                    return null;
                }
            }
            catch (final Exception ex2) {
                throw a(ex2);
            }
        }
        jsonObject.addProperty(Vulcan_eL.c, s);
        return jsonObject;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 14);
        final char[] charArray = "(~S\\\r".toCharArray();
        final int length = charArray.length;
        int n4 = 0;
        while (true) {
            Label_0128: {
                if (length > 1) {
                    break Label_0128;
                }
                n3 = (n2 = n4);
                do {
                    final char c2 = charArray[n2];
                    charArray[n3] = (char)(c2 ^ (n ^ switch (n4 % 7) {
                        case 0 -> 80;
                        case 1 -> 17;
                        case 2 -> 49;
                        case 3 -> 39;
                        case 4 -> 102;
                        case 5 -> 46;
                        default -> 44;
                    }));
                    ++n4;
                } while (n == 0);
            }
            if (length <= n4) {
                c = new String(charArray).intern();
                return;
            }
            continue;
        }
    }
}
