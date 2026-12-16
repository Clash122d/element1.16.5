// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.packets;

import me.neznamy.tab.shared.ProtocolVersion;
import java.util.Iterator;
import org.json.simple.parser.ParseException;
import me.neznamy.tab.shared.TAB;
import org.json.simple.parser.JSONParser;
import java.util.UUID;
import java.util.ArrayList;
import org.json.simple.JSONObject;
import java.util.List;
import me.neznamy.tab.shared.rgb.TextColor;
import me.neznamy.tab.shared.rgb.RGBUtils;

public class IChatBaseComponent
{
    private final String EMPTY_TRANSLATABLE = "{\"translate\":\"\"}";
    private final String EMPTY_TEXT = "{\"text\":\"\"}";
    private static final RGBUtils rgb;
    private String text;
    private TextColor color;
    private Boolean bold;
    private Boolean italic;
    private Boolean underlined;
    private Boolean strikethrough;
    private Boolean obfuscated;
    private ClickAction clickAction;
    private Object clickValue;
    private HoverAction hoverAction;
    private Object hoverValue;
    private List<IChatBaseComponent> extra;
    private JSONObject jsonObject;
    
    public IChatBaseComponent() {
        this.jsonObject = new JSONObject();
    }
    
    public IChatBaseComponent(final String text) {
        this.jsonObject = new JSONObject();
        this.setText(text);
    }
    
    public List<IChatBaseComponent> getExtra() {
        return this.extra;
    }
    
    public IChatBaseComponent setExtra(final List<IChatBaseComponent> components) {
        this.extra = components;
        this.jsonObject.put("extra", this.extra);
        return this;
    }
    
    public IChatBaseComponent addExtra(final IChatBaseComponent child) {
        if (this.extra == null) {
            this.extra = new ArrayList<IChatBaseComponent>();
            this.jsonObject.put("extra", this.extra);
        }
        this.extra.add(child);
        return this;
    }
    
    public String getText() {
        return this.text;
    }
    
    public TextColor getColor() {
        return this.color;
    }
    
    public boolean isBold() {
        return this.bold != null && this.bold;
    }
    
    public boolean isItalic() {
        return this.italic != null && this.italic;
    }
    
    public boolean isUnderlined() {
        return this.underlined != null && this.underlined;
    }
    
    public boolean isStrikethrough() {
        return this.strikethrough != null && this.strikethrough;
    }
    
    public boolean isObfuscated() {
        return this.obfuscated != null && this.obfuscated;
    }
    
    public IChatBaseComponent setText(final String text) {
        this.text = text;
        if (text != null) {
            this.jsonObject.put("text", text);
        }
        else {
            this.jsonObject.remove("text");
        }
        return this;
    }
    
    public IChatBaseComponent setColor(final TextColor color) {
        this.color = color;
        if (color != null) {
            this.jsonObject.put("color", color.toString(true));
        }
        else {
            this.jsonObject.remove("color");
        }
        return this;
    }
    
    public IChatBaseComponent setBold(final Boolean bold) {
        this.bold = bold;
        if (bold != null) {
            this.jsonObject.put("bold", bold);
        }
        else {
            this.jsonObject.remove("bold");
        }
        return this;
    }
    
    public IChatBaseComponent setItalic(final Boolean italic) {
        this.italic = italic;
        if (italic != null) {
            this.jsonObject.put("italic", italic);
        }
        else {
            this.jsonObject.remove("italic");
        }
        return this;
    }
    
    public IChatBaseComponent setUnderlined(final Boolean underlined) {
        this.underlined = underlined;
        if (underlined != null) {
            this.jsonObject.put("underlined", underlined);
        }
        else {
            this.jsonObject.remove("underlined");
        }
        return this;
    }
    
    public IChatBaseComponent setStrikethrough(final Boolean strikethrough) {
        this.strikethrough = strikethrough;
        if (strikethrough != null) {
            this.jsonObject.put("strikethrough", strikethrough);
        }
        else {
            this.jsonObject.remove("strikethrough");
        }
        return this;
    }
    
    public IChatBaseComponent setObfuscated(final Boolean obfuscated) {
        this.obfuscated = obfuscated;
        if (obfuscated != null) {
            this.jsonObject.put("obfuscated", obfuscated);
        }
        else {
            this.jsonObject.remove("obfuscated");
        }
        return this;
    }
    
    public ClickAction getClickAction() {
        return this.clickAction;
    }
    
    public Object getClickValue() {
        return this.clickValue;
    }
    
    public IChatBaseComponent onClickOpenUrl(final String url) {
        return this.onClick(ClickAction.OPEN_URL, url);
    }
    
    public IChatBaseComponent onClickRunCommand(final String command) {
        return this.onClick(ClickAction.RUN_COMMAND, command);
    }
    
    public IChatBaseComponent onClickSuggestCommand(final String command) {
        return this.onClick(ClickAction.SUGGEST_COMMAND, command);
    }
    
    public IChatBaseComponent onClickChangePage(final int newpage) {
        return this.onClick(ClickAction.CHANGE_PAGE, newpage);
    }
    
    private IChatBaseComponent onClick(final ClickAction action, final Object value) {
        this.clickAction = action;
        this.clickValue = value;
        final JSONObject click = new JSONObject();
        click.put("action", action.toString().toLowerCase());
        click.put("value", value);
        this.jsonObject.put("clickEvent", click);
        return this;
    }
    
    public HoverAction getHoverAction() {
        return this.hoverAction;
    }
    
    public Object getHoverValue() {
        return this.hoverValue;
    }
    
    public IChatBaseComponent onHoverShowText(final String text) {
        return this.onHover(HoverAction.SHOW_TEXT, text);
    }
    
    public IChatBaseComponent onHoverShowText(final IChatBaseComponent text) {
        return this.onHover(HoverAction.SHOW_TEXT, text);
    }
    
    public IChatBaseComponent onHoverShowItem(final String serializedItem) {
        return this.onHover(HoverAction.SHOW_ITEM, serializedItem);
    }
    
    public IChatBaseComponent onHoverShowEntity(final UUID id, final String customname, final String type) {
        final JSONObject json = new JSONObject();
        json.put("id", id.toString());
        if (type != null) {
            json.put("type", type);
        }
        if (customname != null) {
            json.put("name", customname);
        }
        return this.onHover(HoverAction.SHOW_ENTITY, json.toString());
    }
    
    private IChatBaseComponent onHover(final HoverAction action, final Object value) {
        this.hoverAction = action;
        this.hoverValue = value;
        final JSONObject hover = new JSONObject();
        hover.put("action", action.toString().toLowerCase());
        hover.put("value", value);
        this.jsonObject.put("hoverEvent", hover);
        return this;
    }
    
    public static IChatBaseComponent fromString(final String json) {
        try {
            if (json == null) {
                return null;
            }
            if (json.startsWith("\"") && json.endsWith("\"")) {
                return new IChatBaseComponent(json.substring(1, json.length() - 1));
            }
            final JSONObject jsonObject = (JSONObject)new JSONParser().parse(json);
            final IChatBaseComponent component = new IChatBaseComponent();
            component.setText(jsonObject.get("text"));
            component.setBold(getBoolean(jsonObject, "bold"));
            component.setItalic(getBoolean(jsonObject, "italic"));
            component.setUnderlined(getBoolean(jsonObject, "underlined"));
            component.setStrikethrough(getBoolean(jsonObject, "strikethrough"));
            component.setObfuscated(getBoolean(jsonObject, "obfuscated"));
            component.setColor(TextColor.fromString(jsonObject.get("color")));
            if (jsonObject.containsKey("clickEvent")) {
                final JSONObject clickEvent = jsonObject.get("clickEvent");
                final String action = clickEvent.get("action");
                final Object value = clickEvent.get("value");
                component.onClick(ClickAction.valueOf(action.toUpperCase()), value);
            }
            if (jsonObject.containsKey("hoverEvent")) {
                final JSONObject hoverEvent = jsonObject.get("hoverEvent");
                final String action = hoverEvent.get("action");
                final String value2 = hoverEvent.get("value");
                component.onHover(HoverAction.valueOf(action.toUpperCase()), value2);
            }
            if (jsonObject.containsKey("extra")) {
                final List<Object> list = jsonObject.get("extra");
                for (final Object extra : list) {
                    component.addExtra(fromString(extra.toString()));
                }
            }
            return component;
        }
        catch (final ParseException e) {
            TAB.getInstance().debug("Failed to parse json object: " + json);
            return fromColoredText(json);
        }
        catch (final Exception e2) {
            TAB.getInstance().getErrorManager().printError("Failed to read component: " + json, e2);
            return fromColoredText(json);
        }
    }
    
    private static Boolean getBoolean(final JSONObject jsonObject, final String key) {
        if (jsonObject.containsKey(key)) {
            return Boolean.parseBoolean(String.valueOf(jsonObject.get(key)));
        }
        return null;
    }
    
    public String toString(final ProtocolVersion clientVersion) {
        return this.toString(clientVersion, false);
    }
    
    public String toString(final ProtocolVersion clientVersion, final boolean sendTranslatableIfEmpty) {
        if (this.extra == null) {
            if (this.text == null) {
                return null;
            }
            if (this.text.length() == 0) {
                if (sendTranslatableIfEmpty) {
                    return "{\"translate\":\"\"}";
                }
                return "{\"text\":\"\"}";
            }
        }
        if (clientVersion.getMinorVersion() < 16) {
            this.convertColorsToLegacy();
        }
        return this.toString();
    }
    
    @Override
    public String toString() {
        return this.jsonObject.toString();
    }
    
    private void convertColorsToLegacy() {
        if (this.color != null) {
            this.jsonObject.put("color", this.color.getLegacyColor().toString().toLowerCase());
        }
        if (this.extra != null) {
            for (final IChatBaseComponent extra : this.extra) {
                extra.convertColorsToLegacy();
            }
        }
        if (this.hoverValue instanceof IChatBaseComponent) {
            ((IChatBaseComponent)this.hoverValue).convertColorsToLegacy();
        }
    }
    
    public static IChatBaseComponent fromColoredText(final String originalText) {
        String text = TAB.getInstance().getPlaceholderManager().color(originalText);
        if (TAB.getInstance().getConfiguration().getSecretOption("rgb-support", true)) {
            text = IChatBaseComponent.rgb.applyFormats(text);
        }
        final List<IChatBaseComponent> components = new ArrayList<IChatBaseComponent>();
        StringBuilder builder = new StringBuilder();
        IChatBaseComponent component = new IChatBaseComponent();
        for (int i = 0; i < text.length(); ++i) {
            char c = text.charAt(i);
            if (c == '§') {
                if (++i >= text.length()) {
                    break;
                }
                c = text.charAt(i);
                if (c >= 'A' && c <= 'Z') {
                    c += ' ';
                }
                final EnumChatFormat format = EnumChatFormat.getByChar(c);
                if (format != null) {
                    if (builder.length() > 0) {
                        component.setText(builder.toString());
                        components.add(component);
                        component = component.copyFormatting();
                        builder = new StringBuilder();
                    }
                    switch (format) {
                        case BOLD: {
                            component.setBold(true);
                            break;
                        }
                        case ITALIC: {
                            component.setItalic(true);
                            break;
                        }
                        case UNDERLINE: {
                            component.setUnderlined(true);
                            break;
                        }
                        case STRIKETHROUGH: {
                            component.setStrikethrough(true);
                            break;
                        }
                        case OBFUSCATED: {
                            component.setObfuscated(true);
                            break;
                        }
                        case RESET: {
                            component = new IChatBaseComponent();
                            component.setColor(new TextColor(EnumChatFormat.WHITE));
                            break;
                        }
                        default: {
                            component = new IChatBaseComponent();
                            component.setColor(new TextColor(format));
                            break;
                        }
                    }
                }
            }
            else if ((boolean)TAB.getInstance().getConfiguration().getSecretOption("rgb-support", true) && c == '#') {
                try {
                    final String hex = text.substring(i + 1, i + 7);
                    final TextColor color = new TextColor(hex);
                    if (builder.length() > 0) {
                        component.setText(builder.toString());
                        components.add(component);
                        builder = new StringBuilder();
                    }
                    component = new IChatBaseComponent();
                    component.setColor(color);
                    i += 6;
                }
                catch (final Exception e) {
                    builder.append(c);
                }
            }
            else {
                builder.append(c);
            }
        }
        component.setText(builder.toString());
        components.add(component);
        return new IChatBaseComponent("").setExtra(components);
    }
    
    public IChatBaseComponent copyFormatting() {
        final IChatBaseComponent component = new IChatBaseComponent();
        component.setBold(this.bold);
        component.setColor(this.color);
        component.setItalic(this.italic);
        component.setObfuscated(this.obfuscated);
        component.setStrikethrough(this.strikethrough);
        component.setUnderlined(this.underlined);
        return component;
    }
    
    public String toLegacyText() {
        final StringBuilder builder = new StringBuilder();
        this.append(builder, "");
        return builder.toString();
    }
    
    private String append(final StringBuilder builder, final String previousFormatting) {
        String formatting = previousFormatting;
        if (this.text != null) {
            formatting = this.getFormatting();
            if (!formatting.equals(previousFormatting)) {
                builder.append(formatting);
            }
            builder.append(this.text);
        }
        if (this.extra != null) {
            for (final IChatBaseComponent component : this.extra) {
                formatting = component.append(builder, formatting);
            }
        }
        return formatting;
    }
    
    private String getFormatting() {
        final StringBuilder builder = new StringBuilder();
        if (this.color != null) {
            if (this.color.getLegacyColor() == EnumChatFormat.WHITE) {
                builder.append(EnumChatFormat.RESET.getFormat());
            }
            else {
                builder.append(this.color.getLegacyColor().getFormat());
            }
        }
        if (this.isBold()) {
            builder.append(EnumChatFormat.BOLD.getFormat());
        }
        if (this.isItalic()) {
            builder.append(EnumChatFormat.ITALIC.getFormat());
        }
        if (this.isUnderlined()) {
            builder.append(EnumChatFormat.UNDERLINE.getFormat());
        }
        if (this.isStrikethrough()) {
            builder.append(EnumChatFormat.STRIKETHROUGH.getFormat());
        }
        if (this.isObfuscated()) {
            builder.append(EnumChatFormat.OBFUSCATED.getFormat());
        }
        return builder.toString();
    }
    
    public String toRawText() {
        final StringBuilder builder = new StringBuilder();
        if (this.text != null) {
            builder.append(this.text);
        }
        if (this.extra != null) {
            for (final IChatBaseComponent extra : this.extra) {
                if (extra.text != null) {
                    builder.append(extra.text);
                }
            }
        }
        return builder.toString();
    }
    
    public static IChatBaseComponent optimizedComponent(final String text) {
        if (text == null) {
            return null;
        }
        if (text.contains("#") || text.contains("&x") || text.contains("§x")) {
            return fromColoredText(text);
        }
        return new IChatBaseComponent(text);
    }
    
    static {
        rgb = new RGBUtils();
    }
    
    public enum ClickAction
    {
        OPEN_URL, 
        @Deprecated
        OPEN_FILE, 
        RUN_COMMAND, 
        @Deprecated
        TWITCH_USER_INFO, 
        CHANGE_PAGE, 
        SUGGEST_COMMAND, 
        COPY_TO_CLIPBOARD;
    }
    
    public enum HoverAction
    {
        SHOW_TEXT, 
        SHOW_ITEM, 
        SHOW_ENTITY, 
        @Deprecated
        SHOW_ACHIEVEMENT;
    }
}
