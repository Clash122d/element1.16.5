// 
// Decompiled by Procyon v0.6.0
// 

package me.neznamy.tab.shared.features;

import me.neznamy.tab.shared.cpu.TabFeature;
import me.neznamy.tab.shared.rgb.TextColor;
import me.neznamy.tab.shared.packets.EnumChatFormat;
import me.neznamy.tab.shared.packets.IChatBaseComponent;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.shared.TAB;
import me.neznamy.tab.shared.features.interfaces.CommandListener;

public class PluginInfo implements CommandListener
{
    private TAB tab;
    
    public PluginInfo(final TAB tab) {
        this.tab = tab;
    }
    
    @Override
    public boolean onCommand(final TabPlayer sender, final String message) {
        final String command = this.tab.getPlatform().getSeparatorType().equals("server") ? "/btab" : "/tab";
        if (message.equalsIgnoreCase(command) && (!this.tab.isPremium() || sender.hasPermission("tab.admin"))) {
            final IChatBaseComponent component = new IChatBaseComponent("TAB v" + this.tab.getPluginVersion()).setColor(new TextColor(EnumChatFormat.DARK_AQUA)).onHoverShowText("§aClick to visit plugin's spigot page").onClickOpenUrl("https://www.spigotmc.org/resources/57806/");
            component.addExtra(new IChatBaseComponent(" by _NEZNAMY_").setColor(new TextColor(EnumChatFormat.BLACK)));
            sender.sendMessage(component);
        }
        return false;
    }
    
    @Override
    public TabFeature getFeatureType() {
        return TabFeature.OTHER;
    }
}
