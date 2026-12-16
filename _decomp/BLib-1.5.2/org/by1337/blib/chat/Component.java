// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.chat;

import org.by1337.blib.chat.hover.HoverEventContents;
import org.by1337.blib.chat.hover.HoverEventContentsString;
import com.google.gson.internal.LinkedTreeMap;
import java.awt.Color;
import org.by1337.blib.chat.hover.HoverEvent;

@Deprecated(since = "1.0.7", forRemoval = true)
public class Component
{
    private boolean bold;
    private boolean italic;
    private boolean strikethrough;
    private boolean underlined;
    private boolean obfuscated;
    private ChatColor color;
    private String text;
    private HoverEvent hoverEvent;
    private ClickEvent clickEvent;
    
    public Component() {
        this.bold = false;
        this.italic = false;
        this.strikethrough = false;
        this.underlined = false;
        this.obfuscated = false;
        this.color = new ChatColor(Color.WHITE);
        this.text = "";
        this.hoverEvent = null;
        this.clickEvent = null;
    }
    
    public Component(final String text) {
        this.bold = false;
        this.italic = false;
        this.strikethrough = false;
        this.underlined = false;
        this.obfuscated = false;
        this.color = new ChatColor(Color.WHITE);
        this.text = "";
        this.hoverEvent = null;
        this.clickEvent = null;
        this.text = text;
    }
    
    public Component(final boolean bold, final boolean italic, final boolean strikethrough, final boolean underlined, final boolean obfuscated, final ChatColor color, final String text, final HoverEvent hoverEvent, final ClickEvent clickEvent) {
        this.bold = false;
        this.italic = false;
        this.strikethrough = false;
        this.underlined = false;
        this.obfuscated = false;
        this.color = new ChatColor(Color.WHITE);
        this.text = "";
        this.hoverEvent = null;
        this.clickEvent = null;
        this.bold = bold;
        this.italic = italic;
        this.strikethrough = strikethrough;
        this.underlined = underlined;
        this.obfuscated = obfuscated;
        this.color = color;
        this.text = text;
        this.hoverEvent = hoverEvent;
        this.clickEvent = clickEvent;
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder().append("{").append(String.format("\"text\":\"%s\"", this.text));
        if (this.bold) {
            sb.append(",").append("\"bold\":true");
        }
        if (this.italic) {
            sb.append(",").append("\"italic\":true");
        }
        if (this.strikethrough) {
            sb.append(",").append("\"strikethrough\":true");
        }
        if (this.underlined) {
            sb.append(",").append("\"underlined\":true");
        }
        if (this.obfuscated) {
            sb.append(",").append("\"obfuscated\":true");
        }
        sb.append(String.format(",\"color\":\"%s\"", this.color.toHex()));
        if (this.hoverEvent != null) {
            sb.append(",").append(this.hoverEvent);
        }
        if (this.clickEvent != null) {
            sb.append(",").append(this.clickEvent);
        }
        sb.append("}");
        return sb.toString();
    }
    
    public static Component parse(final LinkedTreeMap<Object, Object> linkedTreeMap) {
        HoverEvent hoverEvent = null;
        ClickEvent clickEvent = null;
        final String text = (String)linkedTreeMap.get((Object)"text");
        final boolean bold = (boolean)linkedTreeMap.getOrDefault((Object)"bold", (Object)false);
        final boolean italic = (boolean)linkedTreeMap.getOrDefault((Object)"italic", (Object)false);
        final boolean strikethrough = (boolean)linkedTreeMap.getOrDefault((Object)"strikethrough", (Object)false);
        final boolean underlined = (boolean)linkedTreeMap.getOrDefault((Object)"underlined", (Object)false);
        final boolean obfuscated = (boolean)linkedTreeMap.getOrDefault((Object)"obfuscated", (Object)false);
        final ChatColor color = ChatColor.fromHex((String)linkedTreeMap.getOrDefault((Object)"color", (Object)new ChatColor(Color.WHITE).toHex()));
        if (linkedTreeMap.containsKey((Object)"hoverEvent")) {
            hoverEvent = new HoverEvent(HoverEventContentsString.parse((LinkedTreeMap<Object, Object>)linkedTreeMap.get((Object)"hoverEvent")));
        }
        if (linkedTreeMap.containsKey((Object)"clickEvent")) {
            clickEvent = ClickEvent.parse((LinkedTreeMap<?, ?>)linkedTreeMap.get((Object)"clickEvent"));
        }
        return new Component(bold, italic, strikethrough, underlined, obfuscated, color, text, hoverEvent, clickEvent);
    }
    
    public String toSource() {
        return String.format(".addComponent(new Component(ChatColor.fromHex(\"%s\"), \"%s\")%s%s%s%s%s%s%s)", this.color.toHex(), this.text, this.bold ? ".bold(true)" : "", this.italic ? ".italic(true)" : "", this.strikethrough ? ".strikethrough(true)" : "", this.underlined ? ".underlined(true)" : "", this.obfuscated ? ".obfuscated(true)" : "", (this.clickEvent == null) ? "" : this.clickEvent.toSource(), (this.hoverEvent == null) ? "" : this.hoverEvent.toSource());
    }
    
    public Component(final ChatColor color, final String text) {
        this.bold = false;
        this.italic = false;
        this.strikethrough = false;
        this.underlined = false;
        this.obfuscated = false;
        this.color = new ChatColor(Color.WHITE);
        this.text = "";
        this.hoverEvent = null;
        this.clickEvent = null;
        this.color = color;
        this.text = text;
    }
    
    public Component bold(final boolean bold) {
        this.bold = bold;
        return this;
    }
    
    public Component italic(final boolean italic) {
        this.italic = italic;
        return this;
    }
    
    public Component strikethrough(final boolean strikethrough) {
        this.strikethrough = strikethrough;
        return this;
    }
    
    public Component underlined(final boolean underlined) {
        this.underlined = underlined;
        return this;
    }
    
    public Component obfuscated(final boolean obfuscated) {
        this.obfuscated = obfuscated;
        return this;
    }
    
    public Component color(final ChatColor color) {
        this.color = color;
        return this;
    }
    
    public Component text(final String text) {
        this.text = text;
        return this;
    }
    
    public Component hoverEvent(final HoverEvent hoverEvent) {
        this.hoverEvent = hoverEvent;
        return this;
    }
    
    public Component clickEvent(final ClickEvent clickEvent) {
        this.clickEvent = clickEvent;
        return this;
    }
}
