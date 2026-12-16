// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.c;

import java.util.LinkedHashMap;
import java.util.function.BiConsumer;
import java.util.LinkedList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.HashMap;
import java.io.Serializable;

public class b implements Serializable
{
    private static final long a = 1L;
    private static final HashMap<String, List<String>> b;
    
    private static void b() {
        eu.nononitas.plhidepro.c.b.b.forEach((p0, c) -> {
            final HashSet set = new HashSet(c);
            c.clear();
            c.addAll(set);
        });
    }
    
    public static void a(String lowerCase, final String s) {
        lowerCase = lowerCase.toLowerCase();
        if (eu.nononitas.plhidepro.c.b.b.containsKey(lowerCase) && !eu.nononitas.plhidepro.c.b.b.get(lowerCase).contains(s)) {
            eu.nononitas.plhidepro.c.b.b.get(lowerCase).add(s);
        }
        else {
            final LinkedList value = new LinkedList();
            value.add(s);
            eu.nononitas.plhidepro.c.b.b.put(lowerCase, value);
        }
    }
    
    public static void a(String lowerCase, final List<String> value) {
        lowerCase = lowerCase.toLowerCase();
        if (eu.nononitas.plhidepro.c.b.b.containsKey(lowerCase)) {
            eu.nononitas.plhidepro.c.b.b.get(lowerCase).addAll(value);
            b();
        }
        else {
            eu.nononitas.plhidepro.c.b.b.put(lowerCase, value);
        }
    }
    
    public static void a(final HashMap<String, List<String>> hashMap) {
        hashMap.forEach(eu.nononitas.plhidepro.c.b::a);
    }
    
    public static List<String> a(String lowerCase) {
        lowerCase = lowerCase.toLowerCase();
        if (eu.nononitas.plhidepro.c.b.b.containsKey(lowerCase)) {
            return eu.nononitas.plhidepro.c.b.b.get(lowerCase);
        }
        return new LinkedList<String>();
    }
    
    public static HashMap<String, List<String>> a() {
        return eu.nononitas.plhidepro.c.b.b;
    }
    
    static {
        b = new LinkedHashMap<String, List<String>>();
    }
}
