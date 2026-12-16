// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.text;

import org.bukkit.Bukkit;
import java.util.HashMap;

public class Declinations
{
    static HashMap<String, HashMap<DeclinationsType, String>> wordlist;
    
    public static void registerForNumbers(final String key, final String _1, final String _234, final String _056789) {
        final HashMap<DeclinationsType, String> map = getOrDefault(key);
        map.put(DeclinationsType.nominative, _1);
        map.put(DeclinationsType.genitive, _234);
        map.put(DeclinationsType.multiple_genitive, _056789);
    }
    
    public static void register(final String key, final DeclinationsType type, final String value) {
        getOrDefault(key).put(type, value);
    }
    
    public static String cast(final String key, int number) {
        number = Math.abs(number);
        if (number > 100) {
            number %= 100;
        }
        if (number > 20) {
            number %= 20;
        }
        if (!Declinations.wordlist.containsKey(key)) {
            Bukkit.getLogger().warning("\u0421\u043a\u043b\u043e\u043d\u0435\u043d\u0438\u044f \u0434\u043b\u044f " + key + " \u043d\u0435 \u0437\u0430\u0440\u0435\u0433\u0438\u0441\u0442\u0440\u0438\u0440\u043e\u0432\u0430\u043d\u044b");
        }
        switch (number) {
            case 1: {
                return cast(key, DeclinationsType.nominative);
            }
            case 2:
            case 3:
            case 4: {
                return cast(key, DeclinationsType.genitive);
            }
            default: {
                return cast(key, DeclinationsType.multiple_genitive);
            }
        }
    }
    
    public static String cast(final String key, final DeclinationsType type) {
        return getOrDefault(key).getOrDefault(type, key);
    }
    
    private static HashMap<DeclinationsType, String> getOrDefault(final String key) {
        if (!Declinations.wordlist.containsKey(key)) {
            return Declinations.wordlist.put(key, new HashMap<DeclinationsType, String>());
        }
        return Declinations.wordlist.get(key);
    }
    
    static {
        Declinations.wordlist = new HashMap<String, HashMap<DeclinationsType, String>>();
    }
}
