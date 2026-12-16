// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.chat.parts;

import de.Keyle.MyPet.util.gson.JsonElement;
import de.Keyle.MyPet.util.gson.JsonObject;
import org.bukkit.ChatColor;

public class MessagePart
{
    ChatColor color;
    ChatColor[] styles;
    String clickActionName;
    String clickActionData;
    String hoverActionName;
    String hoverActionData;
    
    public MessagePart() {
        this.color = null;
        this.styles = null;
        this.clickActionName = null;
        this.clickActionData = null;
        this.hoverActionName = null;
        this.hoverActionData = null;
    }
    
    public JsonObject toJson() {
        final JsonObject json = new JsonObject();
        if (this.color != null) {
            json.addProperty("color", this.color.name().toLowerCase());
        }
        if (this.styles != null) {
            for (final Style style : Style.values()) {
                json.addProperty(style.getName(), "true");
            }
        }
        if (this.clickActionName != null && this.clickActionData != null) {
            final JsonObject actionJson = new JsonObject();
            json.add("clickEvent", actionJson);
            actionJson.addProperty("action", this.clickActionName);
            actionJson.addProperty("value", this.clickActionData);
        }
        if (this.hoverActionName != null && this.hoverActionData != null) {
            final JsonObject hoverJson = new JsonObject();
            json.add("hoverEvent", hoverJson);
            hoverJson.addProperty("action", this.hoverActionName);
            hoverJson.addProperty("value", this.hoverActionData);
        }
        return json;
    }
    
    public ChatColor getColor() {
        return this.color;
    }
    
    public MessagePart setColor(final ChatColor color) {
        this.color = color;
        return this;
    }
    
    public ChatColor[] getStyles() {
        return this.styles;
    }
    
    public MessagePart setStyles(final ChatColor[] styles) {
        this.styles = styles;
        return this;
    }
    
    public String getClickActionName() {
        return this.clickActionName;
    }
    
    public MessagePart setClickActionName(final String clickActionName) {
        this.clickActionName = clickActionName;
        return this;
    }
    
    public String getClickActionData() {
        return this.clickActionData;
    }
    
    public MessagePart setClickActionData(final String clickActionData) {
        this.clickActionData = clickActionData;
        return this;
    }
    
    public String getHoverActionName() {
        return this.hoverActionName;
    }
    
    public MessagePart setHoverActionName(final String hoverActionName) {
        this.hoverActionName = hoverActionName;
        return this;
    }
    
    public String getHoverActionData() {
        return this.hoverActionData;
    }
    
    public MessagePart setHoverActionData(final String hoverActionData) {
        this.hoverActionData = hoverActionData;
        return this;
    }
}
