// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import javax.annotation.Nullable;
import java.util.Collection;
import java.util.stream.Collector;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.Comparator;
import java.util.Collections;
import java.util.Iterator;
import org.bukkit.ChatColor;
import java.util.Map;
import java.util.ArrayList;
import org.bukkit.plugin.Plugin;
import dev.lone.LoneLibs.data.HashMapPrimitive;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

public class aR
{
    final G ke;
    public final int kf;
    public final List<Character> kg;
    public final List<String> kh;
    public final LinkedHashMap<String, aS> ki;
    public final HashMap<String, aS> kj;
    private final HashMapPrimitive<Character, HashMap<Character, aS>> kk;
    private final HashMapPrimitive<Character, aS> kl;
    public final rd km;
    
    public aR(final Plugin plugin, final G ke) {
        this.kg = new ArrayList<Character>();
        this.kh = new ArrayList<String>();
        this.ki = new LinkedHashMap<String, aS>();
        this.kj = new HashMap<String, aS>();
        this.kk = (HashMapPrimitive<Character, HashMap<Character, aS>>)new HashMapPrimitive();
        this.kl = (HashMapPrimitive<Character, aS>)new HashMapPrimitive();
        this.ke = ke;
        this.kg.clear();
        for (int i = 57344; i < 63488; ++i) {
            this.kg.add((char)i);
        }
        for (int j = 63536; j <= 63743; ++j) {
            this.kg.add((char)j);
        }
        for (int k = 10240; k <= 10495; ++k) {
            this.kg.add((char)k);
        }
        this.kf = this.kg.size();
        this.km = new rd(plugin, true, "storage/font_images_unicode_cache.yml", false, false);
        final Map<String, Object> cj = this.km.cJ("");
        if (cj != null && cj.size() > 0) {
            cj.forEach((s, o) -> {
                if (o instanceof Integer) {
                    this.km.cH(s);
                    this.km.c(s, String.valueOf(this.kg.get((int)o)));
                }
            });
        }
    }
    
    public void t() {
        this.ki.clear();
        this.kj.clear();
        this.kk.clear();
        this.kl.clear();
        this.km.reload();
    }
    
    public void cV() {
        for (rd rd : this.ke.p()) {
            final List<String> ci = rd.cI("font_images");
            if (ci == null) {
                if (!R.du) {
                    continue;
                }
                ru.dT(ChatColor.YELLOW + "    No font_images found in file " + rd.oU());
            }
            else {
                final String cm = rd.cM("info.namespace");
                for (String s : ci) {
                    if (R.du) {
                        ru.dT("    Detected font image: " + s);
                    }
                    if (!rd.a("font_images." + s + ".enabled", Boolean.valueOf(true))) {
                        continue;
                    }
                    String s2 = null;
                    if (rd.cG("font_images." + s + ".manual_character")) {
                        s2 = rd.cM("font_images." + s + ".manual_character");
                    }
                    else if (rd.cG("font_images." + s + ".symbol")) {
                        s2 = rd.cM("font_images." + s + ".symbol");
                    }
                    if (s2 != null) {
                        this.a(cm, s, s2);
                    }
                    else {
                        this.l(cm, s);
                    }
                    final aS value = new aS(cm, s, rd.cM("font_images." + s + ".path"), rd.l("font_images." + s + ".y_position", 0), rd.l("font_images." + s + ".scale_ratio", 0), rd.B("font_images." + s + ".permission", "UNKNOWN"), rd.a("font_images." + s + ".show_in_gui", Boolean.valueOf(false)), rd.a("font_images." + s + ".suggest_in_command", Boolean.valueOf(true)));
                    String s3 = this.k(cm, s);
                    if (s3.length() > 2 || (s3.length() == 2 && (!aS.b(s3.charAt(0)) || !aS.b(s3.charAt(1))))) {
                        s3 = this.k(cm, s);
                        ru.dU("Error: font_image '" + s + "' has a bad symbol. Some emojis are not supported, and you can use only 1 character.\nForcing usage of another unicode character.File: " + rd.oV());
                    }
                    value.aq(s3);
                    this.ki.put(value.getNamespacedID(), value);
                    this.kj.put(value.getId(), value);
                    if (value.dm()) {
                        final char char1 = value.r(false).charAt(0);
                        final char char2 = value.r(false).charAt(1);
                        if (!this.kk.containsKey((Object)char1)) {
                            this.kk.put((Object)char1, (Object)new HashMap());
                        }
                        ((HashMap)this.kk.get((Object)char1)).put(char2, value);
                    }
                    else {
                        this.kl.put((Object)value.r(false).charAt(0), (Object)value);
                    }
                }
            }
        }
        this.ki.forEach((p0, as) -> {
            if (as.di()) {
                this.kh.add(as.dl());
            }
            return;
        });
        this.cW();
    }
    
    private int j(final String s, final String s2) {
        if (this.km.cG(s + ":" + s2)) {
            return this.km.cN(s + ":" + s2);
        }
        final Map<String, Object> cj = this.km.cJ("");
        if (cj == null || cj.size() == 0) {
            this.km.c(s + ":" + s2, (Object)0);
            return 0;
        }
        final Map map = (Map)cj.entrySet().stream().sorted(Map.Entry.comparingByValue(Collections.reverseOrder())).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue, (o, p1) -> o, LinkedHashMap::new));
        int i = -1;
        for (int j = 0; j < Integer.MAX_VALUE; ++j) {
            if (!map.containsValue(j)) {
                i = j;
                break;
            }
        }
        this.km.c(s + ":" + s2, (Object)i);
        return i;
    }
    
    private String k(final String s, final String s2) {
        if (this.km.cG(s + ":" + s2)) {
            return this.km.cM(s + ":" + s2);
        }
        final Map<String, Object> cj = this.km.cJ("");
        if (cj == null || cj.size() == 0) {
            final String string = this.kg.get(0).toString();
            this.km.c(s + ":" + s2, (Object)string);
            return string;
        }
        final HashMap hashMap = new HashMap();
        for (final Map.Entry<String, V> entry : cj.entrySet()) {
            final String s3 = entry.getKey();
            final V value = entry.getValue();
            for (int i = 0; i < this.kg.size(); ++i) {
                if (this.kg.get(i).toString().equals(value)) {
                    hashMap.put(s3, i);
                    break;
                }
            }
        }
        final Map map = (Map)hashMap.entrySet().stream().sorted(Map.Entry.comparingByValue(Collections.reverseOrder())).collect(Collectors.toMap((Function<? super Object, ?>)Map.Entry::getKey, (Function<? super Object, ?>)Map.Entry::getValue, (n2, p1) -> n2, LinkedHashMap::new));
        int n = -1;
        for (int j = 0; j < Integer.MAX_VALUE; ++j) {
            if (!map.containsValue(j)) {
                n = j;
                break;
            }
        }
        final String string2 = this.kg.get(n).toString();
        this.km.c(s + ":" + s2, (Object)string2);
        return string2;
    }
    
    public void a(final String s, final String s2, final String s3) {
        if (this.km.cG(s + ":" + s2)) {
            this.km.cH(s + ":" + s2);
        }
        this.km.c(s + ":" + s2, (Object)s3);
    }
    
    public void l(final String s, final String s2) {
        if (this.km.cG(s + ":" + s2)) {
            final String cm = this.km.cM(s + ":" + s2);
            for (int i = 0; i < this.kg.size(); ++i) {
                if (this.kg.get(i).toString().equals(cm)) {
                    return;
                }
            }
            this.km.cH(s + ":" + s2);
        }
    }
    
    private void al(final String s) {
        this.km.c(s, null);
    }
    
    private void cW() {
        this.km.oW();
    }
    
    public int cX() {
        final List<String> ci = this.km.cI("");
        if (ci == null || ci.size() == 0) {
            return 0;
        }
        return ci.size();
    }
    
    private int cY() {
        final ArrayList coll = new ArrayList();
        final Iterator<String> iterator = this.km.cI("").iterator();
        while (iterator.hasNext()) {
            coll.add(this.km.cN(iterator.next()));
        }
        return (int)Collections.max((Collection<?>)coll);
    }
    
    public aS am(final String s) {
        return this.kj.get(s.toLowerCase().replace(":", ""));
    }
    
    @Deprecated
    @Nullable
    public aS an(final String anObject) {
        for (final aS as : this.ki.values()) {
            if (as.r(false).equals(anObject)) {
                return as;
            }
        }
        return null;
    }
    
    public String ao(String s) {
        s = s.replace(":", "");
        if (rL.g(s)) {
            return null;
        }
        s = s.replace("offset_", "").replace("", "");
        int int1;
        try {
            int1 = Integer.parseInt(s);
        }
        catch (final NumberFormatException ex) {
            return null;
        }
        if (int1 == 0) {
            return null;
        }
        if (int1 >= 0) {
            return aW.kM.get(Math.abs(int1));
        }
        return aW.kN.get(Math.abs(int1));
    }
    
    @Nullable
    private aS a(final char c) {
        if (aS.b(c)) {
            return null;
        }
        return (aS)this.kl.get((Object)c);
    }
    
    @Nullable
    private aS a(final char c, final char c2) {
        final HashMap hashMap = (HashMap)this.kk.get((Object)c);
        if (hashMap == null) {
            return null;
        }
        return (aS)hashMap.get(c2);
    }
    
    @Nullable
    public aS a(final String s, final int index) {
        final char char1 = s.charAt(index);
        if (char1 >= '\ud7fc' && char1 <= '\udfff') {
            if (index + 1 > s.length() - 1) {
                return null;
            }
            final char char2 = s.charAt(index + 1);
            if (char2 >= '\ud7fc' && char2 <= '\udfff') {
                return this.a(char1, char2);
            }
        }
        return this.a(char1);
    }
}
