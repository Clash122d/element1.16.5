// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.RawMessages;

import net.Zrips.CMILib.commands.CommandsHandler;
import net.Zrips.CMILib.Shadow.ShadowCommand;
import net.Zrips.CMILib.Shadow.ShadowCommandType;
import net.Zrips.CMILib.Items.CMIItemStack;
import net.Zrips.CMILib.CMILib;
import java.util.Arrays;
import org.bukkit.command.CommandSender;
import net.Zrips.CMILib.Messages.CMIMessages;
import net.Zrips.CMILib.Container.CMICommandSender;
import java.util.HashSet;
import org.bukkit.entity.Player;
import java.util.Set;
import net.Zrips.CMILib.NBT.CMINBT;
import net.Zrips.CMILib.Locale.LC;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import java.util.Iterator;
import java.util.regex.Matcher;
import net.Zrips.CMILib.Version.Version;
import net.Zrips.CMILib.Colors.CMIChatColor;
import java.util.ArrayList;
import java.util.regex.Pattern;
import java.util.LinkedHashMap;
import java.util.List;

public class RawMessage
{
    List<String> parts;
    List<String> onlyText;
    private LinkedHashMap<RawMessagePartType, String> temp;
    RawMessageFragment fragment;
    RawMessageFragment hoverFragment;
    private RawMessageFragment frozenFragment;
    private boolean freezeFormat;
    private String combined;
    String combinedClean;
    private boolean dontBreakLine;
    private static final String nl = "¥n";
    static Pattern patern;
    
    public RawMessage() {
        this.parts = new ArrayList<String>();
        this.onlyText = new ArrayList<String>();
        this.temp = new LinkedHashMap<RawMessagePartType, String>();
        this.fragment = new RawMessageFragment();
        this.hoverFragment = new RawMessageFragment();
        this.frozenFragment = new RawMessageFragment();
        this.freezeFormat = false;
        this.combined = "";
        this.combinedClean = "";
        this.dontBreakLine = false;
    }
    
    public RawMessage RawMessage() {
        return this;
    }
    
    public void clear() {
        this.parts = new ArrayList<String>();
        this.onlyText = new ArrayList<String>();
        this.combined = "";
        this.combinedClean = "";
    }
    
    private String textIntoJson(String text, final boolean hover) {
        if (text.isEmpty()) {
            return "";
        }
        if (text.equalsIgnoreCase(" ")) {
            return " ";
        }
        text = CMIChatColor.deColorize(text);
        final Matcher match = CMIChatColor.fullPattern.matcher(text);
        String matcher = null;
        final List<RawMessageFragment> fragments = new ArrayList<RawMessageFragment>();
        RawMessageFragment f = hover ? this.hoverFragment : this.fragment;
        while (match.find()) {
            matcher = match.group();
            final String[] split = text.split(matcher.replace("#", "\\#").replace("{", "\\{").replace("}", "\\}"), 2);
            text = "";
            for (int i = 1; i < split.length; ++i) {
                text += split[i];
            }
            if (split[0] != null && !split[0].isEmpty()) {
                final String t = split[0];
                f.setText(t);
                fragments.add(f);
                f = new RawMessageFragment(f);
            }
            if (matcher.startsWith("{@")) {
                f.setFont(matcher);
            }
            else {
                final CMIChatColor color = CMIChatColor.getColor(matcher);
                if (color == null) {
                    continue;
                }
                if (color.isColor()) {
                    f.setLastColor(color);
                }
                else {
                    f.addFormat(color);
                }
            }
        }
        if (!text.isEmpty()) {
            final RawMessageFragment t2 = new RawMessageFragment(f);
            t2.setText(text);
            fragments.add(t2);
        }
        if (hover) {
            this.hoverFragment = f;
        }
        else {
            this.fragment = f;
        }
        final StringBuilder finalText = new StringBuilder();
        for (final RawMessageFragment one : fragments) {
            if (!finalText.toString().isEmpty()) {
                finalText.append("},{");
            }
            final StringBuilder options = new StringBuilder();
            for (final CMIChatColor format : one.getFormats()) {
                if (!options.toString().isEmpty()) {
                    options.append(",");
                }
                if (format.equals(CMIChatColor.UNDERLINE)) {
                    options.append("\"underlined\":true");
                }
                else if (format.equals(CMIChatColor.BOLD)) {
                    options.append("\"bold\":true");
                }
                else if (format.equals(CMIChatColor.ITALIC)) {
                    options.append("\"italic\":true");
                }
                else if (format.equals(CMIChatColor.STRIKETHROUGH)) {
                    options.append("\"strikethrough\":true");
                }
                else {
                    if (!format.equals(CMIChatColor.OBFUSCATED)) {
                        continue;
                    }
                    options.append("\"obfuscated\":true");
                }
            }
            if (!options.toString().isEmpty()) {
                finalText.append(options.toString());
                finalText.append(",");
            }
            if (one.getFont() != null) {
                finalText.append("\"font\":\"" + one.getFont() + "\",");
            }
            if (one.getLastColor() != null) {
                if (one.getLastColor().getHex() != null) {
                    finalText.append("\"color\":\"#" + one.getLastColor().getHex() + "\",");
                }
                else if (one.getLastColor().getName() != null) {
                    finalText.append("\"color\":\"" + one.getLastColor().getName().toLowerCase() + "\",");
                }
            }
            String t3 = one.getText();
            if (Version.isCurrentLower(Version.v1_16_R1)) {
                final StringBuilder oldColors = new StringBuilder();
                if (one.getLastColor() != null && one.getLastColor().getName() != null) {
                    oldColors.append(one.getLastColor().getColorCode());
                }
                for (final CMIChatColor format2 : one.getFormats()) {
                    if (format2.equals(CMIChatColor.UNDERLINE)) {
                        oldColors.append("&n");
                    }
                    else if (format2.equals(CMIChatColor.BOLD)) {
                        oldColors.append("&l");
                    }
                    else if (format2.equals(CMIChatColor.ITALIC)) {
                        oldColors.append("&o");
                    }
                    else if (format2.equals(CMIChatColor.STRIKETHROUGH)) {
                        oldColors.append("&m");
                    }
                    else {
                        if (!format2.equals(CMIChatColor.OBFUSCATED)) {
                            continue;
                        }
                        oldColors.append("&k");
                    }
                }
                t3 = oldColors.toString() + t3;
            }
            finalText.append("\"text\":\"" + escape(t3, !hover && this.isDontBreakLine()) + "\"");
        }
        if (finalText.toString().isEmpty()) {
            return "";
        }
        return "{" + finalText.toString() + "}";
    }
    
    @Deprecated
    public RawMessage add(final String text, final String hoverText, final String command, final String suggestion, final String url) {
        this.add(text, hoverText, command, suggestion, url, null);
        return this;
    }
    
    @Deprecated
    public RawMessage add(final String text, final String hoverText, final String command, final String suggestion, final String url, final String insertion) {
        this.addText(text);
        this.addHover(hoverText);
        this.addCommand(command);
        this.addSuggestion(suggestion);
        this.addUrl(url);
        this.addInsertion(insertion);
        return this;
    }
    
    @Deprecated
    public RawMessage addUrl(final String text, final String url) {
        this.addUrl(text, url, null);
        return this;
    }
    
    @Deprecated
    public RawMessage addUrl(final String text, final String url, final String hoverText) {
        this.addText(text);
        this.addHover(hoverText);
        this.addUrl(url);
        return this;
    }
    
    @Deprecated
    public RawMessage add(final String text) {
        return this.add(text, null, null, null, null);
    }
    
    @Deprecated
    public RawMessage add(final String text, final String hoverText) {
        return this.add(text, hoverText, null, null, null);
    }
    
    @Deprecated
    public RawMessage add(final String text, final List<String> hoverText) {
        String hover = "";
        if (hoverText != null) {
            for (final String one : hoverText) {
                if (!hover.isEmpty()) {
                    hover += "\n";
                }
                hover += one;
            }
        }
        return this.add(text, hover.isEmpty() ? null : hover, null, null, null);
    }
    
    @Deprecated
    public RawMessage add(final String text, final String hoverText, final RawMessageCommand rmc) {
        return this.add(text, hoverText, rmc.getCommand(), null, null);
    }
    
    @Deprecated
    public RawMessage add(final String text, final String hoverText, final String command) {
        return this.add(text, hoverText, command, null, null);
    }
    
    @Deprecated
    public RawMessage add(final String text, final String hoverText, final String command, final String suggestion) {
        return this.add(text, hoverText, command, suggestion, null);
    }
    
    @Deprecated
    public RawMessage addHoverText(final List<String> hoverText) {
        return this.addHover(hoverText);
    }
    
    @Deprecated
    public RawMessage addHoverText(final String hover) {
        return this.addHover(hover);
    }
    
    public RawMessage addRM(final RawMessage rm) {
        return this.addRM(rm, false);
    }
    
    public RawMessage addRM(final RawMessage rm, final boolean sameLine) {
        rm.build();
        if (!sameLine && !this.parts.isEmpty()) {
            this.addText("\n");
        }
        this.build();
        this.parts.addAll(rm.parts);
        this.onlyText.addAll(rm.onlyText);
        return this;
    }
    
    public RawMessage addItem(final String text, final ItemStack item, final String command, final String suggestion, final String insertion) {
        this.addText(text);
        this.addCommand(command);
        this.addSuggestion(suggestion);
        this.addInsertion(insertion);
        this.addItem(item);
        return this;
    }
    
    public RawMessage addText(final LC lc) {
        return this.addText(lc.getLocale(new Object[0]));
    }
    
    public RawMessage addText(String text) {
        if (text == null || text.isEmpty()) {
            return this;
        }
        if (this.temp.containsKey(RawMessagePartType.Text)) {
            this.build();
        }
        this.onlyText.add(CMIChatColor.translate(text));
        text = this.textIntoJson(text, false);
        String f = "";
        if (text.isEmpty()) {
            f = "\"text\":\"\"";
        }
        else if (text.equalsIgnoreCase(" ")) {
            f = "\"text\":\" \"";
        }
        else {
            f = "\"text\":\"\",\"extra\":[" + CMIChatColor.translate(text).replace("{\uff06#", "{#").replace("\uff06", "&") + "]";
        }
        this.temp.put(RawMessagePartType.Text, f);
        return this;
    }
    
    public RawMessage addHover(final List<String> hoverText) {
        final StringBuilder hover = new StringBuilder();
        if (hoverText != null) {
            for (final String one : hoverText) {
                if (!hover.toString().isEmpty()) {
                    hover.append("\n");
                }
                hover.append(one);
            }
        }
        return this.addHover(hover.toString());
    }
    
    public RawMessage addHover(final LC lc) {
        return this.addHover(lc.getLocale(new Object[0]));
    }
    
    public RawMessage addHover(String hover) {
        this.hoverFragment = new RawMessageFragment();
        if (hover == null || hover.isEmpty()) {
            return this;
        }
        hover = this.textIntoJson(hover, true);
        String f = "";
        if (hover.isEmpty()) {
            f = "\"text\":\"\"";
        }
        else if (hover.equalsIgnoreCase(" ")) {
            f = "\"text\":\" \"";
        }
        else {
            f = "\"hoverEvent\":{\"action\":\"show_text\",\"value\":{\"text\":\"\",\"extra\":[" + CMIChatColor.translate(hover).replace("\uff06", "&") + "]}}";
        }
        this.temp.put(RawMessagePartType.HoverText, f);
        return this;
    }
    
    public RawMessage addCommand(final RawMessageCommand rmc) {
        if (rmc == null || rmc.getCommand().isEmpty()) {
            return this;
        }
        this.addCommand(rmc.getCommand());
        return this;
    }
    
    public RawMessage addCommand(String command) {
        if (command == null || command.isEmpty()) {
            return this;
        }
        if (!command.startsWith("/")) {
            command = "/" + command;
        }
        command = escape(command, true);
        final String f = "\"clickEvent\":{\"action\":\"run_command\",\"value\":\"" + CMIChatColor.deColorize(command).replace("\uff06", "&") + "\"}";
        this.temp.put(RawMessagePartType.ClickCommand, f);
        return this;
    }
    
    public RawMessage addSuggestion(String suggestion) {
        if (suggestion == null || suggestion.isEmpty()) {
            return this;
        }
        suggestion = escape(suggestion, true);
        final String f = "\"clickEvent\":{\"action\":\"suggest_command\",\"value\":\"" + CMIChatColor.deColorize(suggestion, false).replace("\uff06", "&") + "\"}";
        this.temp.put(RawMessagePartType.ClickSuggestion, f);
        return this;
    }
    
    public RawMessage addInsertion(String insertion) {
        if (insertion == null || insertion.isEmpty()) {
            return this;
        }
        insertion = escape(insertion, true);
        final String f = "\"insertion\":\"" + CMIChatColor.deColorize(insertion).replace("\uff06", "&") + "\"";
        this.temp.put(RawMessagePartType.ClickInsertion, f);
        return this;
    }
    
    public RawMessage addItem(ItemStack item) {
        if (item == null) {
            return this;
        }
        item = item.clone();
        String res = CMINBT.toJson(item);
        res = res.replaceAll("\\\"bold\\\":false,|\\\"underlined\\\":false,|\\\"strikethrough\\\":false,|\\\"obfuscated\\\":false,", "");
        try {
            if (res.length() > 32566) {
                return this;
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
        final String f = "\"hoverEvent\":{\"action\":\"show_item\",\"value\":\"" + escape(res, true) + "\"}";
        this.temp.put(RawMessagePartType.HoverItem, f);
        return this;
    }
    
    public RawMessage addUrl(String url) {
        if (url == null || url.isEmpty()) {
            return this;
        }
        if (!url.toLowerCase().startsWith("http://") && !url.toLowerCase().startsWith("https://")) {
            url = "http://" + url;
        }
        url = url.replace("\"", "");
        url = url.replace("'", "");
        url = Matcher.quoteReplacement(url);
        final String f = "\"clickEvent\":{\"action\":\"open_url\",\"value\":\"" + CMIChatColor.deColorize(url).replace("\uff06", "&") + "\"}";
        this.temp.put(RawMessagePartType.ClickLink, f);
        return this;
    }
    
    public RawMessage build() {
        if (this.temp.isEmpty()) {
            return this;
        }
        if (!this.temp.containsKey(RawMessagePartType.Text)) {
            return this;
        }
        String part = "";
        for (final RawMessagePartType one : RawMessagePartType.values()) {
            final String t = this.temp.get(one);
            if (t != null) {
                if (!part.isEmpty()) {
                    part += ",";
                }
                part += t;
            }
        }
        part = "{" + part + "}";
        this.temp.clear();
        this.parts.add(part);
        return this;
    }
    
    private static String escape(final String s, final boolean escapeNewLn) {
        if (s == null) {
            return null;
        }
        final StringBuffer sb = new StringBuffer();
        escape(s, sb);
        if (escapeNewLn) {
            return sb.toString().replace("¥n", "\\\\n");
        }
        return sb.toString().replace("¥n", "\\n");
    }
    
    private static void escape(String s, final StringBuffer sb) {
        s = s.replace("\n", "¥n");
        s = s.replace("\\n", "¥n");
        for (int i = 0; i < s.length(); ++i) {
            final char ch = s.charAt(i);
            switch (ch) {
                case '\"': {
                    sb.append("\\\"");
                    break;
                }
                case '\n': {
                    sb.append("\\n");
                    break;
                }
                case '\\': {
                    sb.append("\\\\");
                    break;
                }
                case '\b': {
                    sb.append("\\b");
                    break;
                }
                case '\f': {
                    sb.append("\\f");
                    break;
                }
                case '\r': {
                    sb.append("\\r");
                    break;
                }
                case '\t': {
                    sb.append("\\t");
                    break;
                }
                case '/': {
                    sb.append("\\/");
                    break;
                }
                default: {
                    if ((ch >= '\0' && ch <= '\u001f') || (ch >= '\u007f' && ch <= '\u009f') || (ch >= '\u2000' && ch <= '\u20ff')) {
                        final String ss = Integer.toHexString(ch);
                        sb.append("\\u");
                        for (int k = 0; k < 4 - ss.length(); ++k) {
                            sb.append('0');
                        }
                        sb.append(ss.toUpperCase());
                        break;
                    }
                    sb.append(ch);
                    break;
                }
            }
        }
    }
    
    public List<String> softCombine() {
        final List<String> ls = new ArrayList<String>();
        String f = "";
        for (final String part : this.parts) {
            if (f.isEmpty()) {
                f = "[\"\",";
            }
            else {
                if (f.length() > 30000) {
                    ls.add(f + "]");
                    f = "[\"\"," + part;
                    continue;
                }
                f += ",";
            }
            f += part;
        }
        if (!f.isEmpty()) {
            f += "]";
        }
        ls.add(f);
        return ls;
    }
    
    private RawMessage combine() {
        String f = "";
        for (final String part : this.parts) {
            if (f.isEmpty()) {
                f = "[\"\",";
            }
            else {
                f += ",";
            }
            f += part;
        }
        if (!f.isEmpty()) {
            f += "]";
        }
        if (f.isEmpty()) {
            f = "{\"text\":\" \"}";
        }
        this.combined = f;
        return this;
    }
    
    public RawMessage combineClean() {
        String f = "";
        for (final String part : this.onlyText) {
            f += part.replace("\\\"", "\"");
        }
        this.combinedClean = f;
        return this;
    }
    
    public RawMessage show(final Set<Player> player) {
        return this.show(player, true);
    }
    
    public RawMessage show(final Set<Player> players, final boolean softCombined) {
        if (players == null) {
            return this;
        }
        if (this.combined.isEmpty()) {
            this.build();
            this.combine();
        }
        if (players.isEmpty()) {
            return this;
        }
        if (softCombined) {
            for (final String one : this.softCombine()) {
                if (one.isEmpty()) {
                    continue;
                }
                RawMessageManager.send(players, truncate(one));
            }
        }
        else {
            RawMessageManager.send(players, truncate(this.combined));
        }
        return this;
    }
    
    private static String truncate(String value) {
        if (value.length() < 5000) {
            return value;
        }
        value = value.replace("\"bold\":false,", "");
        value = value.replace("\\\"bold\\\":false,", "");
        value = value.replace("\"italic\":false,", "");
        value = value.replace("\\\"italic\\\":false,", "");
        value = value.replace("\"obfuscated\":false,", "");
        value = value.replace("\\\"obfuscated\\\":false,", "");
        value = value.replace("\"strikethrough\":false,", "");
        value = value.replace("\\\"strikethrough\\\":false,", "");
        value = value.replace("\"underlined\":false,", "");
        value = value.replace("\\\"underlined\\\":false,", "");
        return value;
    }
    
    public RawMessage show(final Player player) {
        return this.show(player, true);
    }
    
    public RawMessage show(final Player player, final boolean softCombined) {
        final HashSet<Player> set = new HashSet<Player>();
        set.add(player);
        return this.show(set, softCombined);
    }
    
    public int getFinalLength() {
        String f = "";
        for (final String part : this.parts) {
            if (f.isEmpty()) {
                f = "[\"\",";
            }
            else {
                f += ",";
            }
            f += part;
        }
        for (final String part : this.temp.values()) {
            if (f.isEmpty()) {
                f = "[\"\",";
            }
            else {
                f += ",";
            }
            f += part;
        }
        if (!f.isEmpty()) {
            f += "]";
        }
        return f.length();
    }
    
    public RawMessage show(final CMICommandSender sender) {
        if (sender.isPlayer()) {
            return this.show(sender.getPlayer(), true);
        }
        CMIMessages.sendMessage(sender.getSender(), this.combineClean().combinedClean);
        return this;
    }
    
    public int getFinalLenght() {
        String f = "";
        for (final String part : this.parts) {
            if (f.isEmpty()) {
                f = "[\"\",";
            }
            else {
                f += ",";
            }
            f += part;
        }
        if (!f.isEmpty()) {
            f += "]";
        }
        return f.length();
    }
    
    public RawMessage show(final CommandSender sender) {
        if (this.combined.isEmpty()) {
            this.build();
            this.combine();
        }
        if (sender instanceof Player) {
            this.show((Player)sender);
        }
        else {
            CMIMessages.sendMessage(sender, this.combineClean().combinedClean);
        }
        return this;
    }
    
    public String getTextOnly() {
        return this.combineClean().combinedClean;
    }
    
    public String getRaw() {
        if (this.combined.isEmpty()) {
            this.build();
            this.combine();
        }
        return this.combined;
    }
    
    public void setCombined(final String combined) {
        this.combined = combined;
    }
    
    public String getShortRaw() {
        this.build();
        String f = "";
        for (final String part : this.parts) {
            if (!f.isEmpty()) {
                f += ",";
            }
            f += part;
        }
        f = truncate(f);
        return f;
    }
    
    public boolean isDontBreakLine() {
        return this.dontBreakLine;
    }
    
    public void setDontBreakLine(final boolean dontBreakLine) {
        this.dontBreakLine = dontBreakLine;
    }
    
    public boolean isFormatFrozen() {
        return this.freezeFormat;
    }
    
    public void freezeFormat() {
        this.frozenFragment = new RawMessageFragment(this.fragment);
        this.freezeFormat = true;
    }
    
    public void unFreezeFormat() {
        this.fragment = new RawMessageFragment(this.frozenFragment);
        this.freezeFormat = false;
    }
    
    public static RawMessage translateRawMessage(final CommandSender sender, final String textLine) {
        return translateRawMessage(sender, textLine, false);
    }
    
    public static RawMessage translateRawMessage(final CommandSender sender, String textLine, final boolean book) {
        final RawMessage rm = new RawMessage();
        textLine = textLine.replace("\n", "\\n");
        final List<String> split = new ArrayList<String>();
        if (textLine.contains("<Next>")) {
            split.addAll(Arrays.asList(textLine.split("<Next>")));
        }
        else {
            split.add(textLine);
        }
        final ArrayList<String> temp = new ArrayList<String>(split);
        split.clear();
        for (final String one : temp) {
            if (one.split("<T>").length > 2) {
                for (final String spone : one.split("<T>")) {
                    if (spone != null) {
                        if (!spone.isEmpty()) {
                            split.add("<T>" + spone);
                        }
                    }
                }
            }
            else {
                split.add(one);
            }
        }
        for (final String message : split) {
            if (message.contains("<T>")) {
                final String text = message.replaceAll(".*\\<T>|\\</T>.*", "");
                final Matcher match = RawMessage.patern.matcher(text);
                if (match.find()) {
                    String url = match.group();
                    final String[] sp = text.split(url);
                    if (sp.length > 0) {
                        if (sp[0].endsWith("&")) {
                            rm.addText(CMIChatColor.translate(sp[0]) + url.substring(0, 1));
                            url = url.substring(1);
                        }
                        else {
                            final String t = CMIChatColor.translate(sp[0]);
                            if (!t.equals(url)) {
                                rm.addText(t);
                            }
                        }
                    }
                    rm.addText(url);
                    rm.addUrl(url);
                    if (sp.length > 1) {
                        rm.addText(sp[1]);
                    }
                }
                else {
                    rm.addText(text);
                }
            }
            if (message.contains("<H>")) {
                rm.addHover(message.replaceAll(".*\\<H>|\\</H>.*", ""));
            }
            if (message.contains("<ITEM>")) {
                final String st = message.replaceAll(".*\\<ITEM>|\\</ITEM>.*", "");
                CMIItemStack stack = null;
                if (st.equalsIgnoreCase("%itemInHand%")) {
                    if (sender instanceof Player) {
                        stack = new CMIItemStack(CMILib.getInstance().getReflectionManager().getItemInMainHand((Player)sender));
                    }
                }
                else if (st.equalsIgnoreCase("%itemInOffHand%")) {
                    if (sender instanceof Player) {
                        stack = new CMIItemStack(CMILib.getInstance().getReflectionManager().getItemInOffHand((Player)sender));
                    }
                }
                else {
                    stack = CMILib.getInstance().getItemManager().getItem(st);
                }
                if (stack != null) {
                    rm.addItem(stack.getItemStack());
                }
            }
            String command = null;
            if (message.contains("<C>")) {
                command = message.replaceAll(".*\\<C>|\\</C>.*", "");
            }
            if (message.contains("<URL>")) {
                rm.addUrl(message.replaceAll(".*\\<URL>|\\</URL>.*", ""));
            }
            String consoleCommand = null;
            if (sender instanceof Player) {
                if (message.contains("<CC>")) {
                    final Player player = (Player)sender;
                    consoleCommand = message.replaceAll(".*\\<CC>|\\</CC>.*", "");
                    final String id = ShadowCommand.addShadowCmd(player, consoleCommand, false, ShadowCommandType.Console);
                    command = CommandsHandler.getLabel() + " shadowcmd " + id + " (" + consoleCommand + ")";
                    if (book) {
                        command = consoleCommand;
                    }
                }
                if (message.contains("<CCI>")) {
                    final Player player = (Player)sender;
                    consoleCommand = message.replaceAll(".*\\<CCI>|\\</CCI>.*", "");
                    final String id = ShadowCommand.addShadowCmd(player, consoleCommand, true, ShadowCommandType.Console);
                    command = CommandsHandler.getLabel() + " shadowcmd " + id + " (" + consoleCommand + ")";
                    if (book) {
                        command = consoleCommand;
                    }
                }
            }
            if (message.contains("<SC>")) {
                rm.addSuggestion(message.replaceAll(".*\\<SC>|\\</SC>.*", ""));
            }
            if (message.contains("<SI>")) {
                rm.addInsertion(message.replaceAll(".*\\<SI>|\\</SI>.*", ""));
            }
            rm.addCommand(command);
        }
        return rm;
    }
    
    public LinkedHashMap<RawMessagePartType, String> getTemporyCache() {
        return this.temp;
    }
    
    static {
        RawMessage.patern = Pattern.compile("((http|https|ftp|ftps)\\:\\/\\/)?[a-zA-Z0-9\\-]+\\.[a-zA-Z]{2,3}(\\/\\S*)?([^\\s|^\\)]+)");
    }
}
