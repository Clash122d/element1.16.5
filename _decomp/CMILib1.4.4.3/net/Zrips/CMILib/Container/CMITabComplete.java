// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import java.util.Iterator;
import java.util.Map;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

public class CMITabComplete
{
    public HashMap<String, Object> tabs;
    
    public CMITabComplete() {
        this.tabs = new HashMap<String, Object>();
    }
    
    public List<Object> getTabCompleteList(final String[] args) {
        final StringBuilder str = new StringBuilder();
        for (int z = 0; z < args.length - 1; ++z) {
            if (!str.toString().isEmpty()) {
                str.append(" ");
            }
            str.append(args[z]);
        }
        final String comlpStr = this.getTabComplete(str.toString());
        List<Object> argsList = new ArrayList<Object>();
        if (comlpStr != null) {
            if (args.length > 2) {
                if (str.toString().contains(" ")) {
                    argsList.addAll(Arrays.asList(str.toString().split(" ", 2)[1].split(" ")));
                }
                else {
                    argsList.addAll(Arrays.asList(str.toString()));
                }
            }
            argsList.addAll(Arrays.asList(comlpStr.replace(",", "%%").split(" ")));
            final List<Object> temp = new ArrayList<Object>(argsList);
            for (int iz = argsList.size() - 1; iz >= 0; --iz) {
                final Object one = argsList.get(iz);
                if (one instanceof String) {
                    final String st = (String)one;
                    final StringBuilder strs = new StringBuilder();
                    for (String splited : st.split("%%")) {
                        if (!strs.toString().isEmpty()) {
                            strs.append("%%");
                        }
                        if (splited.startsWith("!")) {
                            splited = splited.substring(1);
                            if (notRepeating(splited, args)) {
                                strs.append(splited);
                            }
                        }
                        else {
                            strs.append(splited);
                        }
                    }
                    temp.set(iz, strs.toString());
                }
            }
            argsList = temp;
        }
        return argsList;
    }
    
    private static boolean notRepeating(final String word, final String[] args) {
        for (final String one : args) {
            if (one.equalsIgnoreCase(word)) {
                return false;
            }
        }
        return true;
    }
    
    public String getTabComplete(final String tab) {
        final String key = tab.split(" ", 2)[0];
        final Object val = this.tabs.get(key.toLowerCase());
        if (val != null || key.isEmpty() || this.tabs.size() < 100) {
            final Object res = this.getTab(tab.toLowerCase(), this.tabs);
            return (res == null) ? null : ((String)res);
        }
        if (!key.isEmpty() && tab.contains(" ")) {
            final StringBuilder res2 = new StringBuilder();
            for (final Map.Entry<String, Object> value : this.tabs.entrySet()) {
                if (value.getValue() == null) {
                    continue;
                }
                for (final Map.Entry<String, Object> subValue : value.getValue().entrySet()) {
                    if (!res2.toString().isEmpty()) {
                        res2.append(",");
                    }
                    res2.append(subValue.getKey());
                }
            }
            return res2.toString();
        }
        return null;
    }
    
    private Object getTab(final String tab, final HashMap<String, Object> map) {
        final StringBuilder res = new StringBuilder();
        if (tab.isEmpty()) {
            for (final Map.Entry<String, Object> value : map.entrySet()) {
                if (!res.toString().isEmpty()) {
                    res.append(",");
                }
                res.append(value.getKey());
            }
            return res.toString();
        }
        final String key = tab.split(" ", 2)[0];
        Object val = map.get(key.toLowerCase());
        if (val instanceof HashMap && tab.contains(" ")) {
            return this.getTab(tab.split(" ", 2)[1], (HashMap<String, Object>)val);
        }
        if (val == null) {
            for (final Map.Entry<String, Object> value2 : map.entrySet()) {
                if (value2.getKey() == null) {
                    continue;
                }
                if (value2.getKey().contains("[") && value2.getKey().contains("]")) {
                    val = value2.getValue();
                    break;
                }
            }
            if (val instanceof HashMap && tab.contains(" ")) {
                return this.getTab(tab.split(" ", 2)[1], (HashMap<String, Object>)val);
            }
        }
        if (val != null) {
            for (final Map.Entry<String, Object> value2 : ((HashMap)val).entrySet()) {
                if (!res.toString().isEmpty()) {
                    res.append(",");
                }
                res.append(value2.getKey());
            }
            return res.toString();
        }
        if (map.containsKey(key.toLowerCase())) {
            return null;
        }
        for (final Map.Entry<String, Object> value2 : map.entrySet()) {
            if (value2.getValue() == null) {
                continue;
            }
            for (final Map.Entry<String, Object> subValue : value2.getValue().entrySet()) {
                if (!res.toString().isEmpty()) {
                    res.append(",");
                }
                res.append(subValue.getKey());
            }
        }
        return res.toString();
    }
    
    public void addTabComplete(String tab) {
        tab = tab.replace("%%", ",");
        this.addTab(tab, this.tabs);
    }
    
    private Object addTab(final String tab, final HashMap<String, Object> map) {
        if (tab.contains(" ")) {
            final String[] split = tab.split(" ", 2);
            for (final String one : split[0].split(",")) {
                Object old = map.get(one.toLowerCase());
                if (old == null) {
                    old = new HashMap();
                    map.put(one.toLowerCase(), old);
                }
                this.addTab(split[1], (HashMap<String, Object>)old);
            }
            return map;
        }
        for (final String one2 : tab.split(",")) {
            Object old2 = map.get(one2.toLowerCase());
            if (old2 == null) {
                old2 = new HashMap();
                map.put(one2.toLowerCase(), old2);
            }
        }
        return map;
    }
}
