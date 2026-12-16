// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.rwd;

import org.black_ixx.playerpoints.libs.rosegarden.command.framework.annotation.RoseExecutable;
import java.util.Iterator;
import java.util.List;
import net.md_5.bungee.api.chat.BaseComponent;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.hover.content.Content;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.hover.content.Text;
import java.util.ArrayList;
import org.black_ixx.playerpoints.libs.rosegarden.objects.RosePluginData;
import net.md_5.bungee.api.chat.TextComponent;
import org.black_ixx.playerpoints.libs.rosegarden.utils.HexUtils;
import net.md_5.bungee.api.chat.ComponentBuilder;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandInfo;
import org.black_ixx.playerpoints.libs.rosegarden.RosePlugin;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.BaseRoseCommand;

public class RwdCommand extends BaseRoseCommand
{
    public RwdCommand(final RosePlugin rosePlugin) {
        super(rosePlugin);
    }
    
    @Override
    protected CommandInfo createCommandInfo() {
        return CommandInfo.builder("rwd").permission("rosegarden.rwd").build();
    }
    
    @RoseExecutable
    public void execute(final CommandContext context) {
        final List<RosePluginData> pluginData = this.rosePlugin.getLoadedRosePluginsData();
        final ComponentBuilder builder = new ComponentBuilder();
        builder.append(TextComponent.fromLegacyText(HexUtils.colorify("&7[<g:#8A2387:#E94057:#F27121>RoseGarden&7] &ePlugins installed using <g:#8A2387:#E94057:#F27121>RoseGarden &eby <g:#8A2387:#E94057:#F27121>Rosewood Development&e. Hover over to view info: ")));
        boolean first = true;
        for (final RosePluginData data : pluginData) {
            if (!first) {
                builder.append(TextComponent.fromLegacyText(HexUtils.colorify("&e, ")), ComponentBuilder.FormatRetention.NONE);
            }
            first = false;
            final String updateVersion = data.updateVersion();
            final String website = data.website();
            final List<Text> content = new ArrayList<Text>();
            content.add(new Text(TextComponent.fromLegacyText(HexUtils.colorify("&eVersion: &b" + data.version()))));
            content.add(new Text(TextComponent.fromLegacyText(HexUtils.colorify("\n&eRoseGarden Version: &b" + data.roseGardenVersion()))));
            if (updateVersion != null) {
                content.add(new Text(TextComponent.fromLegacyText(HexUtils.colorify("\n&eAn update (&b" + updateVersion + "&e) is available! Click to open the Spigot page."))));
            }
            final TextComponent pluginName = new TextComponent(TextComponent.fromLegacyText(HexUtils.colorify("<g:#8A2387:#E94057:#F27121>" + data.name())));
            pluginName.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, (Content[])content.toArray(new Text[0])));
            if (website != null) {
                pluginName.setClickEvent(new ClickEvent(ClickEvent.Action.OPEN_URL, data.website()));
            }
            builder.append((BaseComponent)pluginName);
        }
        context.getSender().spigot().sendMessage(builder.create());
    }
}
