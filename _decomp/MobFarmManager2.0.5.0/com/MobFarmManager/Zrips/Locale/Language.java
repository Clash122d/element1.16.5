// 
// Decompiled by Procyon v0.6.0
// 

package com.MobFarmManager.Zrips.Locale;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Arrays;
import java.util.List;
import net.Zrips.CMILib.Colors.CMIChatColor;
import org.bukkit.plugin.java.JavaPlugin;
import net.Zrips.CMILib.Locale.YmlMaker;
import java.io.File;
import com.MobFarmManager.Zrips.MFM;
import org.bukkit.configuration.file.FileConfiguration;

public class Language
{
    public FileConfiguration enlocale;
    public FileConfiguration Customlocale;
    private MFM plugin;
    
    public Language(final MFM plugin) {
        this.plugin = plugin;
    }
    
    public void reload() {
        this.enlocale = new YmlMaker((JavaPlugin)this.plugin, "Locale" + File.separator + "Locale_EN.yml").getConfig();
        this.Customlocale = new YmlMaker((JavaPlugin)this.plugin, "Locale" + File.separator + "Locale_" + this.plugin.getConfigManager().getLanguage() + ".yml").getConfig();
    }
    
    public String getMessage(final String str, final Object... array) {
        final String string = "Missing locale for " + str + " ";
        String s;
        if (this.Customlocale != null && this.Customlocale.isString(str)) {
            s = CMIChatColor.translate(this.Customlocale.getString(str));
        }
        else {
            s = (this.enlocale.isString(str) ? CMIChatColor.translate(this.enlocale.getString(str)) : string);
        }
        if (array.length > 0) {
            for (int i = 0; i < array.length; ++i, ++i) {
                if (array.length >= i + 2) {
                    Object translate = array[i + 1];
                    if (translate instanceof MFMLC) {
                        translate = CMIChatColor.translate(((MFMLC)translate).getText());
                    }
                    s = replace(s, array[i], translate);
                }
            }
        }
        final StringBuilder sb = new StringBuilder();
        if (s.contains("/n")) {
            int n = 0;
            String[] split;
            for (int length = (split = s.split("/n")).length, j = 0; j < length; ++j) {
                final String str2 = split[j];
                ++n;
                sb.append(str2);
                if (n < s.split("/n").length) {
                    sb.append("\n  ");
                }
            }
            s = sb.toString();
        }
        return s.replace("!prefix!", this.getM(MFMLC.info_prefix));
    }
    
    private String getM(final MFMLC mfmlc) {
        final String pt = mfmlc.getPt();
        final String string = "Missing locale for " + pt + " ";
        String translate;
        if (this.Customlocale != null && this.Customlocale.isString(pt)) {
            translate = CMIChatColor.translate(this.Customlocale.getString(pt));
        }
        else {
            translate = (this.enlocale.isString(pt) ? CMIChatColor.translate(this.enlocale.getString(pt)) : string);
        }
        return translate;
    }
    
    private static String replace(final String s, final Object obj, final Object obj2) {
        return s.replace(String.valueOf(obj), String.valueOf(obj2));
    }
    
    public String getDefaultMessage(final String str) {
        final String string = "Missing locale for " + str + " ";
        String string2 = this.enlocale.isString(str) ? CMIChatColor.translate(this.enlocale.getString(str)) : string;
        final StringBuilder sb = new StringBuilder();
        if (string2.contains("/n")) {
            int n = 0;
            String[] split;
            for (int length = (split = string2.split("/n")).length, i = 0; i < length; ++i) {
                final String str2 = split[i];
                ++n;
                sb.append(str2);
                if (n < string2.split("/n").length) {
                    sb.append("\n  ");
                }
            }
            string2 = sb.toString();
        }
        return string2;
    }
    
    public List<String> getMessageList(final String str, final Object... array) {
        final String string = "Missing locale for " + str + " ";
        List<String> colorsArray;
        if (this.Customlocale != null && this.Customlocale.isList(str)) {
            colorsArray = this.ColorsArray(this.Customlocale.getStringList(str), true);
        }
        else {
            colorsArray = (this.enlocale.getStringList(str).isEmpty() ? Arrays.asList(string) : this.ColorsArray(this.enlocale.getStringList(str), true));
        }
        if (array.length > 0) {
            for (int i = 0; i < array.length; ++i) {
                int n = 0;
                for (final String s : colorsArray) {
                    ++n;
                    if (array.length >= i + 2) {
                        colorsArray.set(n, s.replace(String.valueOf(array[i]), String.valueOf(array[i + 1])));
                    }
                }
            }
        }
        int n2 = 0;
        final Iterator<String> iterator2 = colorsArray.iterator();
        while (iterator2.hasNext()) {
            colorsArray.set(n2, iterator2.next().replace("!prefix!", this.getM(MFMLC.info_prefix)));
            ++n2;
        }
        return colorsArray;
    }
    
    public List<String> ColorsArray(final List<String> list, final Boolean b) {
        final ArrayList list2 = new ArrayList();
        for (String colors : list) {
            if (b) {
                colors = Colors(colors);
            }
            list2.add(Colors(colors));
        }
        return list2;
    }
    
    public static String Colors(final String s) {
        return CMIChatColor.translate(s);
    }
    
    public boolean isList(final String s) {
        if (this.Customlocale != null && this.Customlocale.contains(s)) {
            return this.Customlocale.isList(s);
        }
        return this.enlocale.contains(s) && this.enlocale.isList(s);
    }
    
    public boolean containsKey(final String s) {
        return (this.Customlocale != null && this.Customlocale.contains(s)) || this.enlocale.contains(s);
    }
    
    public boolean isString(final String s) {
        return this.enlocale.isString(s);
    }
}
