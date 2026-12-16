// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.bukkit;

import com.google.gson.JsonObject;
import java.util.concurrent.Callable;

public class Vulcan_ea extends Vulcan_eK
{
    private final Callable Vulcan_G;
    private static final String c;
    
    public Vulcan_ea(final String s, final Callable vulcan_G) {
        super(s);
        this.Vulcan_G = vulcan_G;
    }
    
    @Override
    protected JsonObject Vulcan_G(final Object[] array) {
        ((Long)array[0]).longValue();
        final JsonObject jsonObject = new JsonObject();
        final int[] vulcan__ = Vulcan_eK.Vulcan__();
        final int intValue = this.Vulcan_G.call();
        final int[] array2 = vulcan__;
        Label_0060: {
            try {
                if (array2 != null) {
                    return jsonObject;
                }
                final int n = intValue;
                if (n == 0) {
                    break Label_0060;
                }
                break Label_0060;
            }
            catch (final Exception ex) {
                throw a(ex);
            }
            try {
                final int n = intValue;
                if (n == 0) {
                    return null;
                }
            }
            catch (final Exception ex2) {
                throw a(ex2);
            }
        }
        jsonObject.addProperty(Vulcan_ea.c, (Number)intValue);
        return jsonObject;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 57);
        final char[] charArray = ";\u00182\u001a\u001f".toCharArray();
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
                        case 0 -> 116;
                        case 1 -> 64;
                        case 2 -> 103;
                        case 3 -> 86;
                        case 4 -> 67;
                        case 5 -> 110;
                        default -> 53;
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
