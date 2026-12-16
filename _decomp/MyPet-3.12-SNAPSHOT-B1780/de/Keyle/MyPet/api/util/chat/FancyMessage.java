// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.chat;

import java.util.Iterator;
import de.Keyle.MyPet.util.gson.JsonElement;
import de.Keyle.MyPet.util.gson.JsonArray;
import de.Keyle.MyPet.api.util.chat.parts.Translation;
import de.Keyle.MyPet.api.util.chat.parts.ItemTooltip;
import org.bukkit.ChatColor;
import java.util.ArrayList;
import de.Keyle.MyPet.api.util.chat.parts.Text;
import de.Keyle.MyPet.api.util.chat.parts.MessagePart;
import java.util.List;
import de.Keyle.MyPet.util.gson.Gson;
import java.util.regex.Pattern;

public class FancyMessage
{
    static final Pattern colorStylePattern;
    static final Gson gson;
    private final List<MessagePart> messageParts;
    
    public FancyMessage(final String firstPartText) {
        this();
        this.messageParts.add(new Text(firstPartText));
    }
    
    public FancyMessage() {
        this.messageParts = new ArrayList<MessagePart>();
    }
    
    public FancyMessage color(final ChatColor color) {
        if (!color.isColor()) {
            throw new IllegalArgumentException(color.name() + " is not a color");
        }
        this.latest().setColor(color);
        return this;
    }
    
    public FancyMessage style(final ChatColor... styles) {
        for (final ChatColor style : styles) {
            if (!style.isFormat()) {
                throw new IllegalArgumentException(style.name() + " is not a style");
            }
        }
        this.latest().setStyles(styles);
        return this;
    }
    
    public FancyMessage file(final String path) {
        this.onClick("open_file", path);
        return this;
    }
    
    public FancyMessage link(final String url) {
        this.onClick("open_url", url);
        return this;
    }
    
    public FancyMessage suggest(final String command) {
        this.onClick("suggest_command", command);
        return this;
    }
    
    public FancyMessage command(final String command) {
        this.onClick("run_command", command);
        return this;
    }
    
    public FancyMessage itemTooltip(final String itemJSON) {
        this.onHover("show_item", itemJSON);
        return this;
    }
    
    public FancyMessage itemTooltip(final ItemTooltip itemJSON) {
        this.onHover("show_item", itemJSON.toJSONString());
        return this;
    }
    
    public FancyMessage tooltip(final String text) {
        this.onHover("show_text", text);
        return this;
    }
    
    public FancyMessage then(final Object obj) {
        this.messageParts.add(new Text(obj.toString()));
        return this;
    }
    
    public FancyMessage thenTranslate(final String id) {
        this.messageParts.add(new Translation(id));
        return this;
    }
    
    public FancyMessage translateUsing(final String id, final Object... using) {
        this.messageParts.add(new Translation(id, using));
        return this;
    }
    
    public String toJSONString() {
        final JsonArray parts = new JsonArray();
        for (final MessagePart part : this.messageParts) {
            parts.add(part.toJson());
        }
        return FancyMessage.gson.toJson(parts);
    }
    
    public JsonArray toJSON() {
        final JsonArray parts = new JsonArray();
        for (final MessagePart part : this.messageParts) {
            parts.add(part.toJson());
        }
        return parts;
    }
    
    private MessagePart latest() {
        return this.messageParts.get(this.messageParts.size() - 1);
    }
    
    private void onClick(final String name, final String data) {
        final MessagePart latest = this.latest();
        latest.setClickActionName(name);
        latest.setClickActionData(data);
    }
    
    private void onHover(final String name, final String data) {
        final MessagePart latest = this.latest();
        latest.setHoverActionName(name);
        latest.setHoverActionData(data);
    }
    
    static {
        colorStylePattern = Pattern.compile("(?i)§([0-9a-fk-or])");
        gson = new Gson();
    }
}
