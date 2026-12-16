// 
// Decompiled by Procyon v0.6.0
// 

package me.frep.vulcan.spigot.bukkit;

import java.util.Iterator;
import com.google.gson.JsonElement;
import java.util.Map;
import com.google.gson.JsonObject;
import java.util.concurrent.Callable;

public class Vulcan_en extends Vulcan_eK
{
    private final Callable Vulcan_f;
    private static final String c;
    
    public Vulcan_en(final String s, final Callable vulcan_f) {
        super(s);
        this.Vulcan_f = vulcan_f;
    }
    
    public JsonObject Vulcan_G(final Object[] array) {
        final long longValue = (long)array[0];
        final JsonObject jsonObject = new JsonObject();
        final int[] vulcan__ = Vulcan_eK.Vulcan__();
        final JsonObject jsonObject2 = new JsonObject();
        final int[] array2 = vulcan__;
        final Map map = this.Vulcan_f.call();
        boolean empty = false;
        Label_0101: {
            Label_0094: {
                boolean b = false;
                Label_0074: {
                    Map map2;
                    try {
                        map2 = map;
                        if (longValue < 0L || array2 != null) {
                            break Label_0074;
                        }
                        if (map2 == null) {
                            break Label_0094;
                        }
                    }
                    catch (final Exception ex) {
                        throw a(ex);
                    }
                    try {
                        b = (empty = map2.isEmpty());
                        if (array2 != null) {
                            break Label_0101;
                        }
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
                    if (b) {
                        return null;
                    }
                }
                catch (final Exception ex3) {
                    throw a(ex3);
                }
            }
            empty = true;
        }
        int n = empty ? 1 : 0;
        JsonObject jsonObject3 = null;
    Label_0313_Outer:
        for (final Map.Entry<Object, V> entry : map.entrySet()) {
            jsonObject3 = new JsonObject();
            if (longValue > 0L) {
                final JsonObject jsonObject4 = jsonObject3;
                int n2 = 1;
                if (array2 == null) {
                Label_0313:
                    while (true) {
                        for (final Map.Entry<String, V> entry2 : ((Map)map.get(entry.getKey())).entrySet()) {
                            jsonObject4.addProperty((String)entry2.getKey(), (Number)entry2.getValue());
                            n2 = 0;
                            int[] array3 = null;
                            Label_0315: {
                                try {
                                    do {
                                        array3 = array2;
                                        if (longValue <= 0L) {
                                            break Label_0315;
                                        }
                                        if (array3 != null) {
                                            break Label_0313;
                                        }
                                        if (array2 != null) {
                                            continue Label_0313_Outer;
                                        }
                                        continue Label_0313;
                                    } while (longValue < 0L);
                                }
                                catch (final Exception ex4) {
                                    throw a(ex4);
                                }
                                break;
                            }
                            if (array3 != null) {
                                break Label_0313_Outer;
                            }
                            continue Label_0313_Outer;
                        }
                        Label_0296: {
                            int n3 = 0;
                            Label_0294: {
                                try {
                                    if (longValue < 0L) {
                                        break Label_0296;
                                    }
                                    n3 = n2;
                                    if (array2 != null) {
                                        break Label_0294;
                                    }
                                    if (n3 != 0) {
                                        continue Label_0313;
                                    }
                                }
                                catch (final Exception ex5) {
                                    throw a(ex5);
                                }
                            }
                            n = n3;
                        }
                        jsonObject2.add((String)entry.getKey(), (JsonElement)jsonObject4);
                        continue Label_0313;
                    }
                }
            }
            return jsonObject3;
        }
        try {
            if (longValue < 0L || longValue <= 0L) {
                return jsonObject3;
            }
            if (n != 0) {
                return null;
            }
        }
        catch (final Exception ex6) {
            throw a(ex6);
        }
        jsonObject.add(Vulcan_en.c, (JsonElement)jsonObject2);
        return jsonObject3;
    }
    
    private static Exception a(final Exception ex) {
        return ex;
    }
    
    static {
        int n3;
        int n2;
        final int n = n2 = (n3 = 16);
        final char[] charArray = "_\u0005L/GB".toCharArray();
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
                        case 0 -> 57;
                        case 1 -> 116;
                        case 2 -> 48;
                        case 3 -> 74;
                        case 4 -> 50;
                        case 5 -> 33;
                        default -> 7;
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
