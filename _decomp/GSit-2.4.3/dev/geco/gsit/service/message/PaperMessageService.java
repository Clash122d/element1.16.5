// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.service.message;

import java.util.Iterator;
import java.util.regex.Matcher;
import org.bukkit.entity.Player;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;
import org.bukkit.command.CommandSender;
import org.bukkit.ChatColor;
import java.util.Collections;
import java.util.HashMap;
import dev.geco.gsit.GSitMain;
import java.util.Map;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import java.util.regex.Pattern;
import dev.geco.gsit.service.MessageService;

public class PaperMessageService extends MessageService
{
    protected final Pattern PARSED_HEX_PATTERN;
    protected final LegacyComponentSerializer legacyComponentSerializer;
    protected final MiniMessage miniMessage;
    protected final Map<String, String> tags;
    
    public PaperMessageService(final GSitMain gSitMain) {
        super(gSitMain);
        this.PARSED_HEX_PATTERN = Pattern.compile("§x(§[0-9a-fA-F]){6}");
        this.legacyComponentSerializer = LegacyComponentSerializer.builder().character('&').hexColors().build();
        this.miniMessage = MiniMessage.miniMessage();
        final Map<String, String> tags = new HashMap<String, String>();
        tags.put("0", "<black>");
        tags.put("1", "<dark_blue>");
        tags.put("2", "<dark_green>");
        tags.put("3", "<dark_aqua>");
        tags.put("4", "<dark_red>");
        tags.put("5", "<dark_purple>");
        tags.put("6", "<gold>");
        tags.put("7", "<gray>");
        tags.put("8", "<dark_gray>");
        tags.put("9", "<blue>");
        tags.put("a", "<green>");
        tags.put("b", "<aqua>");
        tags.put("c", "<red>");
        tags.put("d", "<light_purple>");
        tags.put("e", "<yellow>");
        tags.put("f", "<white>");
        tags.put("k", "<obfuscated>");
        tags.put("l", "<bold>");
        tags.put("m", "<strikethrough>");
        tags.put("n", "<underlined>");
        tags.put("o", "<italic>");
        tags.put("r", "<reset>");
        this.tags = Collections.unmodifiableMap((Map<? extends String, ? extends String>)tags);
    }
    
    @Override
    public String toFormattedMessage(final String text, final Object... rawReplaceList) {
        return ChatColor.translateAlternateColorCodes('&', this.replaceHexColorsDirectly(this.formatText(text, rawReplaceList)));
    }
    
    @Override
    public void sendMessage(@NotNull final CommandSender target, final String message, final Object... replaceList) {
        final Component translatedMessage = this.getTranslatedComponent(message, this.getLanguageForTarget(target), replaceList);
        if (translatedMessage.equals((Object)Component.empty())) {
            return;
        }
        target.sendMessage(translatedMessage);
    }
    
    @Override
    public void sendActionBarMessage(@NotNull final Player target, final String message, final Object... replaceList) {
        final Component translatedMessage = this.getTranslatedComponent(message, this.getLanguageForTarget((CommandSender)target), replaceList);
        if (translatedMessage.equals((Object)Component.empty())) {
            return;
        }
        target.sendActionBar(translatedMessage);
    }
    
    @NotNull
    private Component getTranslatedComponent(final String message, final String languageCode, final Object... replaceList) {
        return this.toFormattedComponent(this.getRawTranslatedMessage(message, languageCode, replaceList), new Object[0]);
    }
    
    @NotNull
    private Component toFormattedComponent(final String text, final Object... rawReplaceList) {
        return this.miniMessage.deserialize((Object)this.replaceLegacyColors(this.replaceText(text, rawReplaceList)));
    }
    
    private String replaceLegacyColors(final String text) {
        final Matcher matcher = this.HEX_PATTERN.matcher(text);
        StringBuilder result = new StringBuilder(text.length());
        int lastIndex = 0;
        while (matcher.find()) {
            result.append(text, lastIndex, matcher.start()).append("<color:").append(matcher.group()).append(">");
            lastIndex = matcher.end();
        }
        result.append(text, lastIndex, text.length());
        for (Map.Entry<String, String> tag : this.tags.entrySet()) {
            final String key = tag.getKey();
            final String value = tag.getValue();
            final String upperKey = key.toUpperCase();
            result = new StringBuilder(result.toString().replace("&" + key, (CharSequence)value).replace("&" + upperKey, (CharSequence)value).replace("§" + key, (CharSequence)value).replace("§" + upperKey, (CharSequence)value));
        }
        return result.toString();
    }
    
    private String formatText(final String text, final Object... rawReplaceList) {
        return this.legacyComponentSerializer.serialize(this.miniMessage.deserialize((Object)this.replaceParsedLegacyColors(this.replaceText(text, rawReplaceList))));
    }
    
    private String replaceParsedLegacyColors(final String text) {
        if (text.indexOf(167) == -1) {
            return text;
        }
        final Matcher matcher = this.PARSED_HEX_PATTERN.matcher(text);
        int lastMatchEnd = 0;
        final StringBuilder result = new StringBuilder(text.length());
        while (matcher.find()) {
            result.append(text, lastMatchEnd, matcher.start());
            final String hex = text.substring(matcher.start() + 3, matcher.end()).replace("§", "");
            result.append('#').append(hex);
            lastMatchEnd = matcher.end();
        }
        result.append(text, lastMatchEnd, text.length());
        for (int length = result.length(), i = 0; i < length; ++i) {
            if (result.charAt() == '§') {
                result.setCharAt();
            }
        }
        return result.toString();
    }
}
