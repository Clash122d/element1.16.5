// 
// Decompiled by Procyon v0.6.0
// 

package me.jasperjh.animatedscoreboard.display;

import java.util.function.BiFunction;
import java.util.Map;
import org.bukkit.ChatColor;
import me.jasperjh.animatedscoreboard.util.Strings;
import org.bukkit.plugin.java.JavaPlugin;
import me.jasperjh.animatedscoreboard.AnimatedScoreboard;
import me.jasperjh.animatedscoreboard.enums.LineType;
import java.util.TreeMap;
import me.jasperjh.animatedscoreboard.display.attribute.TagAttributes;
import org.bukkit.entity.Player;
import me.jasperjh.animatedscoreboard.objects.PlayerScoreboardDisplayLine;

public class ScrollLine extends PlayerScoreboardDisplayLine
{
    private Player player;
    private TagAttributes attributes;
    private String[] lines;
    private int max;
    private int currentTime;
    private int currentFrame;
    private TreeMap<Integer, String> colorMap;
    
    public ScrollLine(final Player player, final TagAttributes attributes, String scrollText, final boolean placeholders) {
        super(placeholders, LineType.SCROLL);
        this.colorMap = new TreeMap<Integer, String>();
        this.player = player;
        this.attributes = attributes;
        final int width = attributes.getParsedValue(player, "width");
        final int space = attributes.getParsedValue(player, "space");
        scrollText = ((AnimatedScoreboard)JavaPlugin.getPlugin((Class)AnimatedScoreboard.class)).getPlaceholderHandler().replacePlaceholders(player, scrollText);
        scrollText = this.scanColors(scrollText);
        this.max = scrollText.length() + space;
        this.lines = new String[this.max];
        for (int createFrame = 0; createFrame < this.max; ++createFrame) {
            boolean importColors = true;
            String text = scrollText;
            int firstCut = 0;
            int lastCut = 0;
            if (createFrame <= text.length() - width) {
                firstCut = createFrame;
                lastCut = createFrame + width;
                text = text.substring(firstCut, lastCut);
            }
            else if (createFrame - (text.length() - width) < space) {
                firstCut = createFrame;
                lastCut = text.length();
                final int spaces = createFrame - (text.length() - width);
                text = text.substring(firstCut, lastCut) + Strings.spaces((spaces < 0) ? 0 : spaces);
            }
            else if (createFrame < text.length()) {
                firstCut = createFrame;
                lastCut = text.length();
                text = text.substring(firstCut, lastCut) + Strings.spaces(space);
            }
            else {
                if (createFrame >= text.length() + space) {
                    break;
                }
                int spaceWidth = text.length() + space - createFrame;
                spaceWidth = (firstCut = ((spaceWidth > space) ? space : spaceWidth));
                text = Strings.spaces(spaceWidth);
                importColors = false;
            }
            final int length = text.length();
            if (importColors) {
                text = this.importColors(text, firstCut);
            }
            if (length < width) {
                text += this.getCopy(scrollText, width, space, length);
            }
            final StringBuilder sb = new StringBuilder(text);
            final char lastChar = text.charAt((firstCut - 1 >= 1 && firstCut < text.length() - 1) ? (firstCut - 1) : 0);
            if (lastChar == '§') {
                sb.deleteCharAt(text.length() - 1);
            }
            final int lastIndexOf = sb.lastIndexOf("§");
            if (lastIndexOf != -1) {
                if (lastIndexOf == text.length() - 1) {
                    sb.deleteCharAt(text.length() - 1);
                }
                else if (lastIndexOf == text.length() - 2) {
                    sb.delete(text.length() - 2, text.length());
                }
            }
            this.lines[createFrame] = sb.toString();
        }
        this.colorMap.clear();
        this.colorMap = null;
    }
    
    @Override
    public boolean shouldStay() {
        return true;
    }
    
    @Override
    public boolean shouldUpdate() {
        ++this.currentTime;
        if (this.currentTime == this.attributes.getParsedValue(this.player, "update")) {
            this.currentTime = 0;
            if (++this.currentFrame >= this.max) {
                this.currentFrame = 0;
            }
            return true;
        }
        return false;
    }
    
    @Override
    public String update() {
        return this.lines[this.currentFrame];
    }
    
    @Override
    public Player getPlayer() {
        return this.player;
    }
    
    public String importColors(final String text, final int firstCut) {
        final StringBuilder colors = new StringBuilder(text);
        try {
            this.colorMap.descendingKeySet().forEach(index -> {
                int cut = 0;
                if (index > 0) {
                    cut = index - firstCut;
                }
                if (cut > text.length()) {
                    return;
                }
                else {
                    if (index < firstCut && colors.charAt() == '§') {
                        final Map.Entry<Integer, String> next = this.colorMap.tailMap(index, false).firstEntry();
                        if (next == null) {
                            return;
                        }
                        else {
                            final String colorCodes = next.getValue();
                            final ChatColor colorCheck = ChatColor.getByChar(colorCodes.substring(1, 2));
                            final boolean nextKey = next.getKey() <= firstCut;
                            final boolean colorCorrect = colorCheck.isColor() || colorCheck.equals((Object)ChatColor.RESET);
                            if (nextKey && colorCorrect) {
                                throw new RuntimeException();
                            }
                        }
                    }
                    if (cut < 0) {
                        cut = 0;
                    }
                    final String color = this.colorMap.get(index);
                    colors.insert(cut, color);
                    return;
                }
            });
        }
        catch (final RuntimeException ex) {}
        return colors.toString();
    }
    
    public String scanColors(final String text) {
        if (text.indexOf(167) == -1) {
            return text;
        }
        final StringBuilder scanner = new StringBuilder(text);
        int current = 0;
        while (current < scanner.length()) {
            final int index = scanner.indexOf("§", current);
            if (index == -1) {
                break;
            }
            if (index >= scanner.length() - 1) {
                break;
            }
            final char colorCode = scanner.charAt();
            if (colorCode == 'x') {
                this.colorMap.merge(index, "§x", String::concat);
            }
            else {
                final ChatColor color = ChatColor.getByChar(colorCode);
                if (color == null) {
                    current = index + 1;
                    continue;
                }
                this.colorMap.merge(index, color.toString(), String::concat);
            }
            scanner.delete(index, index + 2);
            current = index;
        }
        return scanner.toString();
    }
    
    public String getCopy(final String msg, final int width, final int space, final int currentLength) {
        String text = msg;
        int firstCut = 0;
        int lastCut = 0;
        if (text.length() + currentLength >= width) {
            firstCut = 0;
            lastCut = width - currentLength;
            lastCut = ((lastCut >= text.length()) ? text.length() : lastCut);
            text = text.substring(firstCut, lastCut);
        }
        else {
            firstCut = 0;
            lastCut = width - currentLength;
            lastCut = ((lastCut >= text.length()) ? text.length() : lastCut);
            int spaceWidth = (currentLength + lastCut < width) ? (width - (currentLength + lastCut)) : 0;
            spaceWidth = ((spaceWidth > space) ? space : spaceWidth);
            text = text.substring(firstCut, lastCut) + Strings.spaces(spaceWidth);
        }
        final int length = text.length() + currentLength;
        text = this.importColors(text, firstCut);
        if (length < width) {
            text += this.getCopy(msg, width, space, length);
        }
        return text;
    }
    
    @Override
    public void removeAll() {
        this.player = null;
        this.attributes = null;
        this.lines = null;
    }
}
