// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.cpu.TabFeature;
import java.util.ArrayList;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import me.neznamy.tab.shared.packets.UniversalPacketPlayOut;
import me.neznamy.tab.shared.packets.PacketPlayOutPlayerListHeaderFooter;
import java.util.Iterator;
import me.neznamy.tab.api.TabPlayer;
import java.util.Arrays;
import java.util.List;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.HeaderFooterPacketListener;
import me.neznamy.tab.shared.features.interfaces.Refreshable;
import me.neznamy.tab.shared.features.interfaces.WorldChangeListener;
import me.neznamy.tab.shared.features.interfaces.JoinEventListener;
import me.neznamy.tab.shared.features.interfaces.Loadable;

public class HeaderFooter implements Loadable, JoinEventListener, WorldChangeListener, Refreshable, HeaderFooterPacketListener
{
    private TAB tab;
    private List<String> usedPlaceholders;
    public List<String> disabledWorlds;
    
    public HeaderFooter(final TAB tab) {
        this.tab = tab;
        this.disabledWorlds = tab.getConfiguration().config.getStringList("disable-features-in-" + tab.getPlatform().getSeparatorType() + "s.header-footer", Arrays.asList("disabled" + tab.getPlatform().getSeparatorType()));
        this.refreshUsedPlaceholders();
    }
    
    @Override
    public void load() {
        for (final TabPlayer p : this.tab.getPlayers()) {
            this.refresh(p, true);
        }
    }
    
    @Override
    public void unload() {
        for (final TabPlayer p : this.tab.getPlayers()) {
            if (!this.isDisabledWorld(this.disabledWorlds, p.getWorldName())) {
                if (p.getVersion().getMinorVersion() < 8) {
                    continue;
                }
                p.sendCustomPacket(new PacketPlayOutPlayerListHeaderFooter("", ""), this.getFeatureType());
            }
        }
    }
    
    @Override
    public void onJoin(final TabPlayer connectedPlayer) {
        this.refresh(connectedPlayer, true);
    }
    
    @Override
    public void onWorldChange(final TabPlayer p, final String from, final String to) {
        if (p.getVersion().getMinorVersion() < 8) {
            return;
        }
        if (this.isDisabledWorld(this.disabledWorlds, p.getWorldName())) {
            if (!this.isDisabledWorld(this.disabledWorlds, from)) {
                p.sendCustomPacket(new PacketPlayOutPlayerListHeaderFooter("", ""), this.getFeatureType());
            }
        }
        else {
            this.refresh(p, true);
        }
    }
    
    @Override
    public void refresh(final TabPlayer p, final boolean force) {
        if (force) {
            String headerAppend = this.getValue(p, "headerappend");
            if (headerAppend.length() > 0) {
                headerAppend = "\n§r" + headerAppend;
            }
            p.setProperty("header", this.getValue(p, "header") + headerAppend);
            String footerAppend = this.getValue(p, "footerappend");
            if (footerAppend.length() > 0) {
                footerAppend = "\n§r" + footerAppend;
            }
            p.setProperty("footer", this.getValue(p, "footer") + footerAppend);
        }
        if (this.isDisabledWorld(this.disabledWorlds, p.getWorldName()) || p.getVersion().getMinorVersion() < 8) {
            return;
        }
        final IChatBaseComponent header = IChatBaseComponent.optimizedComponent(p.getProperty("header").updateAndGet());
        if (header.getText() != null) {
            header.setText("§0§1§2§r" + header.getText());
        }
        p.sendCustomPacket(new PacketPlayOutPlayerListHeaderFooter(header, IChatBaseComponent.optimizedComponent(p.getProperty("footer").updateAndGet())), this.getFeatureType());
    }
    
    @Override
    public List<String> getUsedPlaceholders() {
        return this.usedPlaceholders;
    }
    
    private String getValue(final TabPlayer p, final String name) {
        final String worldGroup = this.tab.getConfiguration().getWorldGroupOf(p.getWorldName());
        final StringBuilder rawValue = new StringBuilder();
        List<String> lines = this.tab.getConfiguration().config.getStringList("per-" + this.tab.getPlatform().getSeparatorType() + "-settings." + worldGroup + ".Users." + p.getName() + "." + name);
        if (lines == null) {
            lines = this.tab.getConfiguration().config.getStringList("per-" + this.tab.getPlatform().getSeparatorType() + "-settings." + worldGroup + ".Users." + p.getUniqueId().toString() + "." + name);
        }
        if (lines == null) {
            lines = this.tab.getConfiguration().config.getStringList("Users." + p.getName() + "." + name);
        }
        if (lines == null) {
            lines = this.tab.getConfiguration().config.getStringList("Users." + p.getUniqueId().toString() + "." + name);
        }
        if (lines == null) {
            lines = this.tab.getConfiguration().config.getStringList("per-" + this.tab.getPlatform().getSeparatorType() + "-settings." + worldGroup + ".Groups." + p.getGroup() + "." + name);
        }
        if (lines == null) {
            lines = this.tab.getConfiguration().config.getStringList("per-" + this.tab.getPlatform().getSeparatorType() + "-settings." + worldGroup + "." + name);
        }
        if (lines == null) {
            lines = this.tab.getConfiguration().config.getStringList("Groups." + p.getGroup() + "." + name);
        }
        if (lines == null) {
            lines = this.tab.getConfiguration().config.getStringList(name);
        }
        if (lines == null) {
            lines = new ArrayList<String>();
        }
        int i = 0;
        for (final String line : lines) {
            if (++i > 1) {
                rawValue.append("\n§r");
            }
            rawValue.append(line);
        }
        return rawValue.toString();
    }
    
    @Override
    public void refreshUsedPlaceholders() {
        this.usedPlaceholders = this.tab.getConfiguration().config.getUsedPlaceholderIdentifiersRecursive("header", "footer");
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.HEADER_FOOTER;
    }
    
    @Override
    public boolean onPacketSend(final TabPlayer packetReciver, final PacketPlayOutPlayerListHeaderFooter packet) {
        if (!this.isDisabledWorld(this.disabledWorlds, packetReciver.getWorldName()) && packet.header.getText() != null && !packet.header.getText().startsWith("§0§1§2§r")) {
            this.tab.getErrorManager().printError("Some plugin just tried to send header " + packet.header.toString() + " and footer " + packet.footer.toString(), null, false, this.tab.getErrorManager().antiOverrideLog);
            return true;
        }
        return false;
    }
}
