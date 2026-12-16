// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features.scoreboard.lines;

import me.neznamy.tab.shared.Property;
import java.util.Arrays;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import me.neznamy.tab.shared.ProtocolVersion;
import java.util.List;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.packets.PacketPlayOutScoreboardTeam;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.scoreboard.Scoreboard;

public abstract class StableDynamicLine extends ScoreboardLine
{
    protected Scoreboard parent;
    protected int lineNumber;
    protected String text;
    
    public StableDynamicLine(final Scoreboard parent, final int lineNumber, final String text) {
        super(lineNumber);
        this.parent = parent;
        this.lineNumber = lineNumber;
        this.text = text;
        this.refreshUsedPlaceholders();
    }
    
    @Override
    public void refreshUsedPlaceholders() {
        this.usedPlaceholders = TAB.getInstance().getPlaceholderManager().getUsedPlaceholderIdentifiersRecursive(this.text);
    }
    
    @Override
    public void refresh(final TabPlayer refreshed, final boolean force) {
        if (!this.parent.players.contains(refreshed)) {
            return;
        }
        final List<String> prefixsuffix = this.replaceText(refreshed, force, false);
        if (prefixsuffix == null) {
            return;
        }
        refreshed.sendCustomPacket(new PacketPlayOutScoreboardTeam(this.teamName, prefixsuffix.get(0), prefixsuffix.get(1), "always", "always", 69), TabFeature.SCOREBOARD);
    }
    
    @Override
    public void register(final TabPlayer p) {
        p.setProperty(this.teamName, this.text);
        final List<String> prefixsuffix = this.replaceText(p, true, true);
        if (prefixsuffix == null) {
            return;
        }
        this.addLine(p, this.teamName, this.getPlayerName(), prefixsuffix.get(0), prefixsuffix.get(1), this.getScoreFor(p));
    }
    
    @Override
    public void unregister(final TabPlayer p) {
        if (this.parent.players.contains(p) && p.getProperty(this.teamName).get().length() > 0) {
            this.removeLine(p, this.getPlayerName(), this.teamName);
        }
    }
    
    protected List<String> replaceText(final TabPlayer p, final boolean force, final boolean suppressToggle) {
        final Property scoreproperty = p.getProperty(this.teamName);
        final boolean emptyBefore = scoreproperty.get().length() == 0;
        if (!scoreproperty.update() && !force) {
            return null;
        }
        String replaced = scoreproperty.get();
        final int charLimit = (TAB.getInstance().getPlatform().getSeparatorType().equals("world") && ProtocolVersion.SERVER_VERSION.getMinorVersion() >= 13 && p.getVersion().getMinorVersion() < 13) ? 14 : 16;
        if (p.getVersion().getMinorVersion() < 16) {
            replaced = IChatBaseComponent.fromColoredText(replaced).toLegacyText();
        }
        String prefix;
        String suffix;
        if (replaced.length() > charLimit && p.getVersion().getMinorVersion() < 13) {
            prefix = replaced.substring(0, charLimit);
            suffix = replaced.substring(charLimit, replaced.length());
            if (prefix.charAt(charLimit - 1) == '§') {
                prefix = prefix.substring(0, charLimit - 1);
                suffix = '§' + suffix;
            }
            final String last = TAB.getInstance().getPlaceholderManager().getLastColors(IChatBaseComponent.fromColoredText(prefix).toLegacyText());
            suffix = last + suffix;
        }
        else {
            prefix = replaced;
            suffix = "";
        }
        if (replaced.length() <= 0) {
            if (!suppressToggle) {
                this.removeLine(p, this.getPlayerName(), this.teamName);
            }
            return null;
        }
        if (emptyBefore) {
            this.addLine(p, this.teamName, this.getPlayerName(), prefix, suffix, this.getScoreFor(p));
            return null;
        }
        return Arrays.asList(prefix, suffix);
    }
    
    public abstract int getScoreFor(final TabPlayer p0);
}
