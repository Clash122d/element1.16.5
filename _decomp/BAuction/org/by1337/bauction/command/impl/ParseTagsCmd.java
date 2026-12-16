// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.impl;

import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.by1337.bauction.Main;
import org.by1337.blib.chat.ClickEvent;
import org.by1337.blib.chat.ClickEventType;
import org.by1337.blib.chat.hover.HoverEventContents;
import org.by1337.blib.chat.hover.HoverEvent;
import org.by1337.blib.chat.hover.HoverEventContentsString;
import org.by1337.blib.chat.Component;
import java.util.Collection;
import java.util.ArrayList;
import org.by1337.bauction.util.auction.TagUtil;
import org.by1337.blib.chat.ComponentBuilder;
import org.by1337.blib.command.CommandException;
import org.by1337.bauction.lang.Lang;
import org.bukkit.entity.Player;
import org.by1337.blib.command.argument.ArgumentMap;
import org.by1337.blib.command.requires.Requires;
import org.by1337.blib.command.requires.RequiresPermission;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.Command;

public class ParseTagsCmd extends Command<CommandSender>
{
    public ParseTagsCmd(final String command) {
        super(command);
        this.requires((Requires)new RequiresPermission("bauc.parse.tags"));
        this.requires(sender -> sender instanceof Player);
        this.executor(this::execute);
    }
    
    private void execute(final CommandSender sender, final ArgumentMap<String, Object> args) throws CommandException {
        final Player player = (Player)sender;
        final ItemStack itemStack = player.getInventory().getItemInMainHand();
        if (itemStack.getType().isAir()) {
            throw new CommandException(Lang.getMessage("item_in_hand_required"));
        }
        final ComponentBuilder builder = new ComponentBuilder();
        final List<String> list = new ArrayList<String>(TagUtil.getTags(itemStack));
        for (int i = 0; i < list.size(); ++i) {
            final String tag = list.get(i);
            builder.component(new Component(tag).hoverEvent(new HoverEvent((HoverEventContents)new HoverEventContentsString("click to copy"))).clickEvent(new ClickEvent(ClickEventType.COPY_TO_CLIPBOARD, tag)));
            if (i != list.size() - 1) {
                builder.component(new Component(", "));
            }
        }
        Main.getMessage().sendRawMsg(sender, builder);
    }
}
