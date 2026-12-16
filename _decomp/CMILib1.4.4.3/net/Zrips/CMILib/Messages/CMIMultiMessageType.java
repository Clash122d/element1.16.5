// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Messages;

import java.util.HashMap;
import java.util.regex.Pattern;

public enum CMIMultiMessageType
{
    plain(""), 
    actionBar("^(?i)(!actionbar!)"), 
    timedActionBar("^(?i)(!actionbar:)(\\d+)(!)"), 
    title("(?i)(!title(:(\\d+(\\.\\d+)?))?!)((.*?(?=!subtitle!))(!subtitle!))?(.*)"), 
    toast("^(?i)(!toast!)( -t:([^\\s]+))?( -icon:([^\\s]+))?"), 
    broadcast("^(?i)(!broadcast!)"), 
    json("^(<T>)(.*)(<\\/T>)"), 
    customText("^(?i)(!customtext:)(.+[^\\s])(!)"), 
    bossBar("^(?i)(!bossBar:)(\\w+[^\\s])(-((\\d+.)?\\d+))?(!)");
    
    private Pattern patern;
    private static HashMap<String, CMIMultiMessageType> map;
    
    private CMIMultiMessageType(final String regex) {
        this.patern = Pattern.compile(regex);
    }
    
    public Pattern getRegex() {
        return this.patern;
    }
    
    public static CMIMultiMessageType getByName(final String name) {
        return CMIMultiMessageType.map.get(name.toLowerCase());
    }
    
    static {
        CMIMultiMessageType.map = new HashMap<String, CMIMultiMessageType>();
        for (final CMIMultiMessageType one : values()) {
            CMIMultiMessageType.map.put(one.toString().toLowerCase(), one);
        }
    }
}
