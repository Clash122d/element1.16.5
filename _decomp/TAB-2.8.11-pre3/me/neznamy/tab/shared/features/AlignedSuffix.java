// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.cpu.UsageType;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import java.io.InputStream;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashSet;
import java.util.HashMap;
import java.util.Map;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.WorldChangeListener;
import me.neznamy.tab.shared.features.interfaces.QuitEventListener;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;
import me.neznamy.tab.shared.features.interfaces.Loadable;

public class AlignedSuffix implements Loadable, JoinEventListener, QuitEventListener, WorldChangeListener
{
    private TAB tab;
    private int maxWidth;
    private TabPlayer maxPlayer;
    private Map<Character, Byte> widths;
    private Playerlist playerlist;
    
    public AlignedSuffix(final Playerlist playerlist, final TAB tab) {
        this.widths = new HashMap<Character, Byte>();
        this.tab = tab;
        this.playerlist = playerlist;
        this.loadWidthsFromFile();
        boolean save = false;
        final Map<Integer, Integer> extraWidths = tab.getConfiguration().premiumconfig.getConfigurationSection("extra-character-widths");
        for (final Integer entry : new HashSet(extraWidths.keySet())) {
            final char c = (char)(int)entry;
            final int width = extraWidths.get(entry);
            if (this.widths.containsKey(c)) {
                extraWidths.remove((int)c);
                tab.print('2', "Deleting character width of " + (int)c + " from extra-character-widths because it already exists inside the plugin.");
                save = true;
            }
            else {
                this.widths.put(c, (byte)width);
            }
        }
        if (save) {
            tab.getConfiguration().premiumconfig.save();
        }
        tab.debug("Loaded " + this.widths.size() + " character widths.");
    }
    
    private void loadWidthsFromFile() {
        try {
            final InputStream input = this.getClass().getClassLoader().getResourceAsStream("widths.txt");
            final BufferedReader br = new BufferedReader(new InputStreamReader(input));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isEmpty()) {
                    continue;
                }
                final String[] arr = line.split(":");
                this.widths.put((char)Integer.parseInt(arr[0]), (byte)Integer.parseInt(arr[1]));
            }
            br.close();
        }
        catch (final Exception ex) {
            this.tab.getErrorManager().criticalError("Failed to read character widths from file", ex);
        }
    }
    
    public String fixTextWidth(final TabPlayer player, final String prefixAndName, final String suffix) {
        final int playerNameWidth = this.getTextWidth(IChatBaseComponent.fromColoredText(prefixAndName + suffix));
        if (player == this.maxPlayer && playerNameWidth < this.maxWidth) {
            this.maxWidth = playerNameWidth;
            for (final TabPlayer all : this.tab.getPlayers()) {
                final int localWidth = this.getPlayerNameWidth(all);
                if (localWidth > this.maxWidth) {
                    this.maxWidth = localWidth;
                    this.maxPlayer = all;
                }
            }
            this.updateAllNames(null, UsageType.PACKET_READING);
        }
        else if (playerNameWidth > this.maxWidth) {
            this.maxWidth = playerNameWidth;
            this.updateAllNames(this.maxPlayer = player, UsageType.PACKET_READING);
        }
        String newFormat = prefixAndName + "§r";
        try {
            newFormat += this.buildSpaces(this.maxWidth + 12 - playerNameWidth);
        }
        catch (final IllegalArgumentException e) {
            newFormat += this.buildSpaces(12);
        }
        newFormat = newFormat + this.tab.getPlaceholderManager().getLastColors(prefixAndName) + suffix;
        return newFormat;
    }
    
    private int getTextWidth(final IChatBaseComponent component) {
        int width = 0;
        if (component.getText() != null) {
            for (final Character c : component.getText().toCharArray()) {
                if (this.widths.containsKey(c)) {
                    final int localWidth = this.widths.get(c);
                    if (component.isBold()) {
                        width += localWidth + 1;
                    }
                    else {
                        width += localWidth;
                    }
                }
                else {
                    this.tab.getErrorManager().oneTimeConsoleError("Unknown character " + c + " (" + (int)c + ") found when aligning tabsuffix. Configure it using /tab width <character|ID>.");
                }
            }
            width += component.getText().length() - 1;
        }
        if (component.getExtra() != null) {
            for (final IChatBaseComponent extra : component.getExtra()) {
                final int extraWidth = this.getTextWidth(extra);
                if (extraWidth > 0) {
                    width += extraWidth + 1;
                }
            }
        }
        return width;
    }
    
    private int getPlayerNameWidth(final TabPlayer p) {
        final String format = p.getProperty("tabprefix").get() + p.getProperty("customtabname").get() + p.getProperty("tabsuffix").get();
        return this.getTextWidth(IChatBaseComponent.fromColoredText(format));
    }
    
    private String buildSpaces(final int pixelWidth) {
        if (pixelWidth < 12) {
            throw new IllegalArgumentException("Cannot build space lower than 12 pixels wide");
        }
        int pixelsLeft = pixelWidth;
        int boldSpaces = 0;
        int normalSpaces = 0;
        while (pixelsLeft % 4 != 0) {
            pixelsLeft -= 5;
            ++boldSpaces;
        }
        while (pixelsLeft > 0) {
            pixelsLeft -= 4;
            ++normalSpaces;
        }
        String output = "";
        for (int i = 0; i < normalSpaces; ++i) {
            output += " ";
        }
        if (boldSpaces > 0) {
            output += "&l";
            for (int i = 0; i < boldSpaces; ++i) {
                output += " ";
            }
            output += "&r";
        }
        return this.tab.getPlaceholderManager().color(output);
    }
    
    @Override
    public void load() {
        this.recalculateMaxWidth(null);
    }
    
    @Override
    public void unload() {
    }
    
    @Override
    public void onJoin(final TabPlayer p) {
        final int width = this.getPlayerNameWidth(p);
        if (width > this.maxWidth) {
            this.maxWidth = width;
            this.maxPlayer = p;
            this.updateAllNames(null, UsageType.PLAYER_JOIN_EVENT);
        }
    }
    
    @Override
    public void onQuit(final TabPlayer p) {
        if (this.maxPlayer == p && this.recalculateMaxWidth(p)) {
            this.updateAllNames(null, UsageType.PLAYER_QUIT_EVENT);
        }
    }
    
    @Override
    public void onWorldChange(final TabPlayer p, final String from, final String to) {
        if (this.maxPlayer == p && this.recalculateMaxWidth(null)) {
            this.updateAllNames(null, UsageType.WORLD_SWITCH_EVENT);
        }
    }
    
    private void updateAllNames(final TabPlayer exception, final UsageType usage) {
        this.tab.getCPUManager().runMeasuredTask("aligning tabsuffix", TabFeature.ALIGNED_TABSUFFIX, usage, new Runnable() {
            @Override
            public void run() {
                for (final TabPlayer all : AlignedSuffix.this.tab.getPlayers()) {
                    if (all == exception) {
                        continue;
                    }
                    AlignedSuffix.this.playerlist.refresh(all, true);
                }
            }
        });
    }
    
    private boolean recalculateMaxWidth(final TabPlayer ignoredPlayer) {
        final int oldMaxWidth = this.maxWidth;
        this.maxWidth = 0;
        this.maxPlayer = null;
        for (final TabPlayer all : this.tab.getPlayers()) {
            if (all == ignoredPlayer) {
                continue;
            }
            final int localWidth = this.getPlayerNameWidth(all);
            if (localWidth <= this.maxWidth) {
                continue;
            }
            this.maxWidth = localWidth;
            this.maxPlayer = all;
        }
        return oldMaxWidth != this.maxWidth;
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.ALIGNED_TABSUFFIX;
    }
}
