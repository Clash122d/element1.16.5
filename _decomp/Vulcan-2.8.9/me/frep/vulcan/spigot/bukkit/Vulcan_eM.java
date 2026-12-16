// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.bukkit;

import java.util.Iterator;
import me.frep.vulcan.spigot.check.AbstractCheck;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonArray;
import java.util.Map;
import com.google.gson.JsonObject;
import java.util.concurrent.Callable;

public class Vulcan_eM extends Vulcan_eK
{
    private final Callable Vulcan_f;
    private static final String c;
    
    public Vulcan_eM(final String s, final Callable vulcan_f) {
        super(s);
        this.Vulcan_f = vulcan_f;
    }
    
    @Override
    protected JsonObject Vulcan_G(final Object[] array) {
        final long longValue = (long)array[0];
        final JsonObject jsonObject = new JsonObject();
        final int[] vulcan__ = Vulcan_eK.Vulcan__();
        final JsonObject jsonObject2 = new JsonObject();
        final int[] array2 = vulcan__;
        final Map map = this.Vulcan_f.call();
        Map map4 = null;
        Label_0102: {
            Label_0094: {
                Map map3 = null;
                Label_0074: {
                    int[] array3;
                    try {
                        final Map map2 = map3 = (map4 = map);
                        array3 = array2;
                        if (longValue <= 0L) {
                            break Label_0074;
                        }
                        if (array3 != null) {
                            break Label_0074;
                        }
                        if (map2 == null) {
                            break Label_0094;
                        }
                    }
                    catch (final Exception ex) {
                        throw a(ex);
                    }
                    map4 = (map3 = map);
                    try {
                        if (array3 != null) {
                            break Label_0102;
                        }
                        final boolean b = map3.isEmpty();
                        if (b) {
                            break Label_0094;
                        }
                        break Label_0094;
                    }
                    catch (final Exception ex2) {
                        throw a(ex2);
                    }
                }
                try {
                    final boolean b = map3.isEmpty();
                    if (b) {
                        return null;
                    }
                }
                catch (final Exception ex3) {
                    throw a(ex3);
                }
            }
            map4 = map;
        }
    Label_0114:
        while (true) {
            for (final Map.Entry<String, V> entry : map4.entrySet()) {
                final JsonArray jsonArray = new JsonArray();
                JsonObject jsonObject3 = null;
                Label_0223: {
                    try {
                        jsonArray.add((JsonElement)new JsonPrimitive((Number)entry.getValue()));
                        jsonObject2.add((String)entry.getKey(), (JsonElement)jsonArray);
                        Block_23: {
                            while (longValue >= 0L && array2 == null) {
                                if (array2 == null) {
                                    continue Label_0114;
                                }
                                if (longValue > 0L) {
                                    break Block_23;
                                }
                            }
                            break Label_0223;
                        }
                    }
                    catch (final Exception ex4) {
                        throw a(ex4);
                    }
                    break;
                    try {
                        jsonObject3 = jsonObject;
                        final int vulcan_U = AbstractCheck.Vulcan_U();
                        if (longValue < 0L || vulcan_U == 0) {
                            Vulcan_eK.Vulcan_M(new int[vulcan_U]);
                        }
                    }
                    catch (final Exception ex5) {
                        throw a(ex5);
                    }
                }
                return jsonObject3;
            }
            jsonObject.add(Vulcan_eM.c, (JsonElement)jsonObject2);
            continue;
        }
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 98);
        final char[] charArray = "MSw{p+".toCharArray();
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
                        case 0 -> 89;
                        case 1 -> 80;
                        case 2 -> 121;
                        case 3 -> 108;
                        case 4 -> 119;
                        case 5 -> 58;
                        default -> 97;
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
