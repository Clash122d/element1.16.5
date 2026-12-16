// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.commands.list;

import io.github.gonalez.znpcs.npc.NPCSkin;
import javax.annotation.Nullable;
import io.github.gonalez.znpcs.npc.conversation.ConversationModel;
import io.github.gonalez.znpcs.commands.list.inventory.ConversationGUI;
import io.github.gonalez.znpcs.npc.conversation.Conversation;
import com.google.common.primitives.Doubles;
import java.io.File;
import io.github.gonalez.znpcs.npc.NPCPath;
import java.util.Map;
import java.lang.reflect.Method;
import io.github.gonalez.znpcs.npc.NPCFunction;
import io.github.gonalez.znpcs.npc.FunctionContext;
import io.github.gonalez.znpcs.npc.FunctionFactory;
import io.github.gonalez.znpcs.npc.NPCAction;
import com.google.common.collect.Iterables;
import io.github.gonalez.znpcs.utility.location.ZLocation;
import java.util.Collections;
import java.util.Collection;
import io.github.gonalez.znpcs.user.ZUser;
import java.util.Set;
import java.util.function.Consumer;
import io.github.gonalez.znpcs.npc.ItemSlot;
import io.github.gonalez.znpcs.utility.PlaceholderUtils;
import java.util.List;
import java.util.Iterator;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.BaseComponent;
import java.util.ArrayList;
import io.github.gonalez.znpcs.npc.NPCModel;
import org.bukkit.ChatColor;
import io.github.gonalez.znpcs.npc.NPC;
import io.github.gonalez.znpcs.skin.SkinFetcherResult;
import io.github.gonalez.znpcs.ServersNPC;
import org.bukkit.entity.Player;
import io.github.gonalez.znpcs.npc.NPCType;
import io.github.gonalez.znpcs.configuration.ConfigurationConstants;
import com.google.common.primitives.Ints;
import io.github.gonalez.znpcs.configuration.ConfigurationValue;
import io.github.gonalez.znpcs.configuration.Configuration;
import io.github.gonalez.znpcs.commands.CommandInformation;
import io.github.gonalez.znpcs.commands.CommandSenderUtil;
import java.util.Objects;
import io.github.gonalez.znpcs.utility.Utils;
import com.google.common.collect.ImmutableList;
import org.bukkit.command.CommandSender;
import java.nio.file.Path;
import com.google.common.base.Joiner;
import io.github.gonalez.znpcs.commands.Command;

public class DefaultCommand extends Command
{
    private static final Joiner SPACE_JOINER;
    private static final SkinFunction DO_APPLY_SKIN;
    private final Path path;
    
    public DefaultCommand(final Path path) {
        super("znpcs");
        this.path = path;
    }
    
    @CommandInformation(arguments = {}, name = "", permission = "")
    public void defaultCommand(final CommandSender sender, final ImmutableList<String> args) {
        sender.sendMessage(Utils.toColor("&6&m------------------------------------------"));
        sender.sendMessage(Utils.toColor("&b&lZNPCS &8» &7ZNetwork"));
        sender.sendMessage(Utils.toColor("&6https://www.spigotmc.org/resources/znpcs.80940"));
        Objects.requireNonNull(sender);
        this.getCommands().forEach(commandInformation -> CommandSenderUtil.sendMessage(sender, commandInformation));
        sender.sendMessage(Utils.toColor("&7Explore commands by hovering over them for helpful tips. Require further assistance? Join our Discord community: &bhttps://discord.com/invite/RhNMH4T"));
        sender.sendMessage(Utils.toColor("&6&m------------------------------------------"));
    }
    
    @CommandInformation(arguments = { "id", "type", "name" }, name = "create", permission = "znpcs.cmd.create", help = { " &f&l* &e/znpcs create <npc_id> PLAYER Qentin" })
    public void createNPC(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 3) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final Integer id = Ints.tryParse((String)args.get(0));
        if (id == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
            return;
        }
        final NPC npc;
        final boolean foundNPC = ConfigurationConstants.NPC_LIST.stream().anyMatch(npc -> npc.getId() == id);
        if (foundNPC) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_FOUND, new Object[0]);
            return;
        }
        final NPCType npcType = NPCType.valueOf(((String)args.get(1)).toUpperCase());
        final String name = ((String)args.get(2)).trim();
        if (name.length() < 3 || name.length() > 16) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NAME_LENGTH, new Object[0]);
            return;
        }
        npc = ServersNPC.createNPC(id, npcType, ((Player)sender).getLocation(), name);
        Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
        if (npcType == NPCType.PLAYER) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.FETCHING_SKIN, name);
            DefaultCommand.DO_APPLY_SKIN.apply(sender, npc, name, null);
            if (args.size() >= 3) {
                sender.sendMessage("");
            }
        }
    }
    
    @CommandInformation(arguments = { "id" }, name = "delete", permission = "znpcs.cmd.delete", help = { " &f&l* &e/znpcs delete <npc_id>" })
    public void deleteNPC(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 1) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final Integer id = Ints.tryParse((String)args.get(0));
        if (id == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
            return;
        }
        final NPC foundNPC = NPC.find(id);
        if (foundNPC == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_NOT_FOUND, new Object[0]);
            return;
        }
        ServersNPC.deleteNPC(id);
        Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
    }
    
    @CommandInformation(arguments = {}, name = "list", permission = "znpcs.cmd.list")
    public void list(final CommandSender sender, final ImmutableList<String> args) {
        if (ConfigurationConstants.NPC_LIST.isEmpty()) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NO_NPC_FOUND, new Object[0]);
        }
        else {
            sender.sendMessage(ChatColor.DARK_GREEN + "NPC list:");
            for (NPCModel npcModel : ConfigurationConstants.NPC_LIST) {
                final List<BaseComponent> parts = new ArrayList<BaseComponent>();
                final String message = "- " + npcModel.getId() + " " + npcModel.getHologramLines().toString() + " (" + npcModel.getLocation().getWorldName() + " " + (int)npcModel.getLocation().getX() + " " + (int)npcModel.getLocation().getY() + " " + (int)npcModel.getLocation().getZ() + ") ";
                final TextComponent textComponent = new TextComponent(message);
                textComponent.setColor(net.md_5.bungee.api.ChatColor.GREEN);
                parts.add((BaseComponent)textComponent);
                final TextComponent textComponent2 = new TextComponent("[TELEPORT]");
                textComponent2.setBold(Boolean.valueOf(true));
                textComponent2.setColor(net.md_5.bungee.api.ChatColor.DARK_GREEN);
                textComponent2.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("Click to teleport this npc!").color(net.md_5.bungee.api.ChatColor.GREEN).create()));
                textComponent2.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/znpcs teleport " + npcModel.getId()));
                parts.add((BaseComponent)textComponent2);
                parts.add((BaseComponent)new TextComponent(" "));
                final TextComponent textComponent3 = new TextComponent("[DELETE]");
                textComponent3.setBold(Boolean.valueOf(true));
                textComponent3.setColor(net.md_5.bungee.api.ChatColor.DARK_RED);
                textComponent3.setHoverEvent(new HoverEvent(HoverEvent.Action.SHOW_TEXT, new ComponentBuilder("Click to delete this npc!").color(net.md_5.bungee.api.ChatColor.RED).create()));
                textComponent3.setClickEvent(new ClickEvent(ClickEvent.Action.RUN_COMMAND, "/znpcs delete " + npcModel.getId()));
                parts.add((BaseComponent)textComponent3);
                ((Player)sender).spigot().sendMessage((BaseComponent[])parts.toArray(new BaseComponent[0]));
            }
        }
    }
    
    @CommandInformation(arguments = { "id", "skin" }, name = "skin", permission = "znpcs.cmd.skin", help = { " &f&l* &e/znpcs skin <npc_id> Notch", " &f&l* &e/znpcs skin <npc_id> %someplugin_balance_top_1% 60", "", "&7If &erefreshSkinDuration &7is present in the command arguments", "&7the skin will be 'refreshed' periodically every that duration, ", "&7in seconds. The skin will be refreshed using the skin name, ", "&7placeholders are supported, example: &e%someplugin_balance_top_1%" })
    public void setSkin(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 1) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final Integer id = Ints.tryParse((String)args.get(0));
        if (id == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
            return;
        }
        final NPC foundNPC = NPC.find(id);
        if (foundNPC == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_NOT_FOUND, new Object[0]);
            return;
        }
        final String skin = ((String)args.get(1)).trim();
        foundNPC.getNpcPojo().setSkinName(skin);
        Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.FETCHING_SKIN, skin);
        if (!Utils.PLACEHOLDER_SUPPORT) {
            sender.sendMessage(ChatColor.RED + "You need PlaceholderAPI to run this command.");
            return;
        }
        DefaultCommand.DO_APPLY_SKIN.apply(sender, foundNPC, PlaceholderUtils.formatPlaceholders(skin), new SkinFetcherResult() {
            @Override
            public void onDone(final String[] paramArrayOfString, final Throwable paramThrowable) {
                if (args.size() == 3) {
                    final Integer refreshSkinDuration = Ints.tryParse((String)args.get(2));
                    if (refreshSkinDuration != null) {
                        foundNPC.getNpcPojo().setRefreshSkinDuration(refreshSkinDuration);
                        sender.sendMessage(ChatColor.GREEN + "The skin will refresh every: " + ChatColor.YELLOW + refreshSkinDuration + ChatColor.GREEN + " seconds.");
                    }
                }
                else {
                    foundNPC.getNpcPojo().setRefreshSkinDuration(0);
                }
            }
        });
    }
    
    @CommandInformation(arguments = { "id", "slot" }, name = "equip", permission = "znpcs.cmd.equip", help = { " &f&l* &e/znpcs equip <npc_id> [HAND,OFFHAND,HELMET,CHESTPLATE,LEGGINGS,BOOTS]", "&8(You need to have the item in your hand.)" })
    public void equip(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 2) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final Integer id = Ints.tryParse((String)args.get(0));
        if (id == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
            return;
        }
        final NPC foundNPC = NPC.find(id);
        if (foundNPC == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_NOT_FOUND, new Object[0]);
            return;
        }
        foundNPC.getNpcPojo().getNpcEquip().put(ItemSlot.valueOf(((String)args.get(1)).toUpperCase()), ((Player)sender).getInventory().getItemInHand());
        foundNPC.getPackets().flushCache("equipPackets");
        Objects.requireNonNull(foundNPC);
        final Set<ZUser> viewers = foundNPC.getViewers();
        final NPC obj = foundNPC;
        Objects.requireNonNull(obj);
        viewers.forEach(obj::sendEquipPackets);
        Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
    }
    
    @CommandInformation(arguments = { "id", "set", "add", "list", "remove" }, name = "lines", permission = "znpcs.cmd.lines", help = { "&f&l* &e/znpcs lines <npc_id> add Example Line", "&f&l* &e/znpcs lines <npc_id> remove 0", "&f&l* &e/znpcs lines <npc_id> set First Second Third-Space" })
    public void changeLines(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 3) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final Integer id = Ints.tryParse((String)args.get(0));
        if (id == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
            return;
        }
        final NPC foundNPC = NPC.find(id);
        if (foundNPC == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_NOT_FOUND, new Object[0]);
            return;
        }
        if (((String)args.get(1)).equals("clear")) {
            foundNPC.getNpcPojo().getHologramLines().clear();
        }
        else {
            final List<String> toAdd = new ArrayList<String>((Collection<? extends String>)args.subList(2, args.size()));
            final String s;
            final boolean hasPlaceHolders = toAdd.stream().anyMatch(s -> s.contains("%"));
            final String placeHolderReminderMessage = "Tip: It seems like you want to include placeholders in this NPC's lines, but you are missing the PlaceholderAPI plugin.";
            s = (String)args.get(1);
            switch (s) {
                case "set": {
                    Collections.reverse(toAdd);
                    foundNPC.getNpcPojo().setHologramLines(toAdd);
                    break;
                }
                case "add": {
                    foundNPC.getNpcPojo().getHologramLines().add(DefaultCommand.SPACE_JOINER.join((Iterable)toAdd));
                    break;
                }
                case "list": {
                    sender.sendMessage(ChatColor.YELLOW + "NPC Lines:");
                    for (int i = 0; i < foundNPC.getNpcPojo().getHologramLines().size(); ++i) {
                        sender.sendMessage(ChatColor.translateAlternateColorCodes('&', String.format("&a%d &7- " + (String)foundNPC.getNpcPojo().getHologramLines().get(i), i)));
                    }
                    break;
                }
                case "remove": {
                    final Integer num = Ints.tryParse((String)args.get(2));
                    if (num == null) {
                        Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
                        return;
                    }
                    if (num >= foundNPC.getNpcPojo().getHologramLines().size()) {
                        Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NO_LINE_FOUND, new Object[0]);
                        return;
                    }
                    foundNPC.getNpcPojo().getHologramLines().remove(foundNPC.getNpcPojo().getHologramLines().get(num));
                    break;
                }
            }
            if (hasPlaceHolders && !Utils.PLACEHOLDER_SUPPORT) {
                sender.sendMessage(ChatColor.RED + placeHolderReminderMessage);
            }
        }
        foundNPC.getHologram().createHologram();
        Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
    }
    
    @CommandInformation(arguments = { "id" }, name = "move", permission = "znpcs.cmd.move", help = { " &f&l* &e/znpcs move <npc_id>" })
    public void move(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 1) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final Integer id = Ints.tryParse((String)args.get(0));
        if (id == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
            return;
        }
        final NPC foundNPC = NPC.find(id);
        if (foundNPC == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_NOT_FOUND, new Object[0]);
            return;
        }
        foundNPC.getNpcPojo().setLocation(new ZLocation(((Player)sender).getLocation()));
        foundNPC.changeType(foundNPC.getNpcPojo().getNpcType());
        Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
    }
    
    @CommandInformation(arguments = { "id", "type" }, name = "type", permission = "znpcs.cmd.type", help = { " &f&l* &e/znpcs type <npc_id> ZOMBIE" })
    public void changeType(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 2) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final Integer id = Ints.tryParse((String)args.get(0));
        if (id == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
            return;
        }
        final NPC foundNPC = NPC.find(id);
        if (foundNPC == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_NOT_FOUND, new Object[0]);
            return;
        }
        final NPCType npcType = NPCType.valueOf(((String)args.get(1)).toUpperCase());
        if (npcType != NPCType.PLAYER && npcType.getConstructor() == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.UNSUPPORTED_ENTITY, new Object[0]);
            return;
        }
        foundNPC.changeType(npcType);
        Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
    }
    
    @CommandInformation(arguments = { "add", "remove", "cooldown", "list" }, name = "action", isMultiple = true, permission = "znpcs.cmd.action", help = { " &f&l* &e/znpcs action <npc_id> add SERVER skywars", " &f&l* &e/znpcs action <npc_id> add CMD spawn", " &f&l* &e/znpcs action <npc_id> remove <action_id>", " &f&l* &e/znpcs action <npc_id> cooldown <action_id> <delay_in_seconds>", " &f&l* &e/znpcs action list <npc_id>" })
    public void action(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 1) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final Integer id = Ints.tryParse((String)args.get(0));
        if (id == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
            return;
        }
        final NPC foundNPC = NPC.find(id);
        if (foundNPC == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_NOT_FOUND, new Object[0]);
            return;
        }
        final List<String> split = (List<String>)args.subList(1, args.size());
        final String s = (String)args.get(1);
        switch (s) {
            case "add": {
                if (split.isEmpty()) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.ACTION_ADD_INCORRECT_USAGE, new Object[0]);
                    return;
                }
                foundNPC.getNpcPojo().getClickActions().add(new NPCAction(split.get(1).toUpperCase(), DefaultCommand.SPACE_JOINER.join(Iterables.skip((Iterable)split, 2))));
                Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
                break;
            }
            case "remove": {
                final Integer actionId = Ints.tryParse((String)split.get(1));
                if (actionId == null) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
                    break;
                }
                if (actionId >= foundNPC.getNpcPojo().getClickActions().size()) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NO_ACTION_FOUND, new Object[0]);
                    return;
                }
                foundNPC.getNpcPojo().getClickActions().remove((int)actionId);
                Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
                break;
            }
            case "cooldown": {
                final Integer actionDelay = Ints.tryParse((String)split.get(2));
                final Integer actionId = Ints.tryParse((String)split.get(1));
                if (actionId == null || id == null || actionDelay == null) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
                    break;
                }
                if (actionId >= foundNPC.getNpcPojo().getClickActions().size()) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NO_ACTION_FOUND, new Object[0]);
                    return;
                }
                foundNPC.getNpcPojo().getClickActions().get(actionId).setDelay(actionDelay);
                Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
                break;
            }
            case "list": {
                if (foundNPC.getNpcPojo().getClickActions().isEmpty()) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NO_ACTION_FOUND, new Object[0]);
                    break;
                }
                foundNPC.getNpcPojo().getClickActions().forEach(s -> sender.sendMessage("&8(&a" + foundNPC.getNpcPojo().getClickActions().indexOf(s) + "&8) &6" + s.toString()));
                break;
            }
        }
    }
    
    @CommandInformation(arguments = { "id", "type", "valueOptional" }, name = "toggle", permission = "znpcs.cmd.toggle", help = { " &f&l* &e/znpcs toggle <npc_id> look" })
    public void toggle(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 2) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final Integer id = Ints.tryParse((String)args.get(0));
        if (id == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
            return;
        }
        final NPC foundNPC = NPC.find(id);
        if (foundNPC == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_NOT_FOUND, new Object[0]);
            return;
        }
        final NPCFunction npcFunction = FunctionFactory.findFunctionForName((String)args.get(1));
        if (npcFunction.getName().equalsIgnoreCase("glow")) {
            npcFunction.doRunFunction(foundNPC, new FunctionContext.ContextWithValue(foundNPC, (String)args.get(2)));
        }
        else {
            npcFunction.doRunFunction(foundNPC, new FunctionContext.DefaultContext(foundNPC));
        }
        Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
    }
    
    @CommandInformation(arguments = { "id", "customizeValues" }, name = "customize", permission = "znpcs.cmd.customize", help = { " &f&l* &e/znpcs customize <npc_id> <customization>" })
    public void customize(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 2) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final Integer id = Ints.tryParse((String)args.get(0));
        if (id == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
            return;
        }
        final NPC foundNPC = NPC.find(id);
        if (foundNPC == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_NOT_FOUND, new Object[0]);
            return;
        }
        final NPCType npcType = foundNPC.getNpcPojo().getNpcType();
        final List<String> customizeOptions = (List<String>)args.subList(1, args.size());
        final String methodName = customizeOptions.get(0);
        if (npcType.getCustomizationLoader().contains(methodName)) {
            final Method method = npcType.getCustomizationLoader().getMethods().get(methodName);
            final Iterable<String> split = Iterables.skip((Iterable)customizeOptions, 1);
            if (Iterables.size((Iterable)split) < method.getParameterTypes().length) {
                Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.TOO_FEW_ARGUMENTS, new Object[0]);
                return;
            }
            final String[] values = (String[])Iterables.toArray((Iterable)split, (Class)String.class);
            npcType.updateCustomization(foundNPC, methodName, values);
            foundNPC.getNpcPojo().getCustomizationMap().put(methodName, values);
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
        }
        else {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.METHOD_NOT_FOUND, new Object[0]);
            for (Map.Entry<String, Method> method2 : npcType.getCustomizationLoader().getMethods().entrySet()) {
                sender.sendMessage(ChatColor.YELLOW + (String)method2.getKey() + " " + DefaultCommand.SPACE_JOINER.join((Object[])method2.getValue().getParameterTypes()));
            }
        }
    }
    
    @CommandInformation(arguments = { "set", "create", "exit", "path", "list" }, name = "path", isMultiple = true, permission = "znpcs.cmd.path", help = { " &f&l* &e/znpcs path create name", " &f&l* &e/znpcs path set <npc_id> name" })
    public void path(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 1) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final ZUser znpcUser = ZUser.find(((Player)sender).getPlayer());
        if (znpcUser == null) {
            return;
        }
        final String s = (String)args.get(0);
        switch (s) {
            case "set": {
                final Integer id = Ints.tryParse((String)args.get(1));
                if (id == null) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
                    return;
                }
                final NPC foundNPC = NPC.find(id);
                if (foundNPC == null) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_NOT_FOUND, new Object[0]);
                    return;
                }
                foundNPC.setPath(NPCPath.AbstractTypeWriter.find((String)args.get(2)));
                Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
                break;
            }
            case "create": {
                final String pathName = (String)args.get(1);
                if (pathName.length() < 3 || pathName.length() > 16) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NAME_LENGTH, new Object[0]);
                    return;
                }
                if (NPCPath.AbstractTypeWriter.find(pathName) != null) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.PATH_FOUND, new Object[0]);
                    return;
                }
                if (znpcUser.isHasPath()) {
                    sender.sendMessage(ChatColor.RED + "You already have a path creator active, to remove it use /znpcs path exit.");
                    return;
                }
                final File file = this.path.resolve(pathName + ".path").toFile();
                NPCPath.AbstractTypeWriter.forCreation(file, znpcUser, NPCPath.AbstractTypeWriter.TypeWriter.MOVEMENT);
                Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.PATH_START, new Object[0]);
                break;
            }
            case "exit": {
                znpcUser.setHasPath(false);
                Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.EXIT_PATH, new Object[0]);
                break;
            }
            case "list": {
                if (NPCPath.AbstractTypeWriter.getPaths().isEmpty()) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NO_PATH_FOUND, new Object[0]);
                    break;
                }
                NPCPath.AbstractTypeWriter.getPaths().forEach(path -> sender.sendMessage(ChatColor.GREEN + path.getName()));
                break;
            }
        }
    }
    
    @CommandInformation(arguments = { "id" }, name = "teleport", permission = "znpcs.cmd.teleport", help = { " &f&l* &e/znpcs teleport <npc_id>" })
    public void teleport(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 1) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final Integer id = Ints.tryParse((String)args.get(0));
        if (id == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
            return;
        }
        final NPC foundNPC = NPC.find(id);
        if (foundNPC == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_NOT_FOUND, new Object[0]);
            return;
        }
        ((Player)sender).teleport(foundNPC.getLocation());
    }
    
    @CommandInformation(arguments = { "id", "height" }, name = "height", permission = "znpcs.cmd.height", help = { " &f&l* &e/znpcs height <npc_id> 2", "&8Add more height to the hologram of the npc" })
    public void changeHologramHeight(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 2) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final Integer id = Ints.tryParse((String)args.get(0));
        if (id == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
            return;
        }
        final NPC foundNPC = NPC.find(id);
        if (foundNPC == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_NOT_FOUND, new Object[0]);
            return;
        }
        final Double givenHeight = Doubles.tryParse((String)args.get(1));
        if (givenHeight == null) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
            return;
        }
        foundNPC.getNpcPojo().setHologramHeight(givenHeight);
        foundNPC.getHologram().createHologram();
        Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
    }
    
    @CommandInformation(arguments = { "create", "remove", "gui", "set" }, name = "conversation", isMultiple = true, permission = "znpcs.cmd.conversation", help = { " &f&l* &e/znpcs conversation create first", " &f&l* &e/znpcs conversation remove first", " &f&l* &e/znpcs conversation set <npc_id> first [CLICK:RADIUS]", " &f&l* &e/znpcs conversation gui &8(&7Open a gui to manage the conversations&8)", "&8RADIUS: &7it is activated when the player is near the npc", "&8CLICK: &7it is activated when the player interacts with the npc" })
    public void conversations(final CommandSender sender, final ImmutableList<String> args) {
        if (args.size() < 1) {
            Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INCORRECT_USAGE, new Object[0]);
            return;
        }
        final String s = (String)args.get(0);
        switch (s) {
            case "create": {
                final String conversationName = (String)args.get(1);
                if (Conversation.exists(conversationName)) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.CONVERSATION_FOUND, new Object[0]);
                    return;
                }
                if (conversationName.length() < 3 || conversationName.length() > 16) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NAME_LENGTH, new Object[0]);
                    return;
                }
                ConfigurationConstants.NPC_CONVERSATIONS.add(new Conversation(conversationName));
                Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
                break;
            }
            case "remove": {
                final String conversationName = (String)args.get(1);
                if (!Conversation.exists(conversationName)) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NO_CONVERSATION_FOUND, new Object[0]);
                    return;
                }
                ConfigurationConstants.NPC_CONVERSATIONS.remove(Conversation.forName(conversationName));
                Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
                break;
            }
            case "gui": {
                ((Player)sender).openInventory(new ConversationGUI((Player)sender).build());
                break;
            }
            case "set": {
                final List<String> split = (List<String>)args.subList(1, args.size());
                if (split.size() < 2) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.CONVERSATION_SET_INCORRECT_USAGE, new Object[0]);
                    return;
                }
                final Integer id = Ints.tryParse((String)split.get(0));
                if (id == null) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.INVALID_NUMBER, new Object[0]);
                    return;
                }
                final NPC foundNPC = NPC.find(id);
                if (foundNPC == null) {
                    Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.NPC_NOT_FOUND, new Object[0]);
                    return;
                }
                final String conversationName = split.get(1);
                if (Conversation.exists(conversationName)) {
                    foundNPC.getNpcPojo().setConversation(new ConversationModel(conversationName, (split.size() > 1) ? split.get(2) : "CLICK"));
                }
                else {
                    foundNPC.getNpcPojo().setConversation(null);
                }
                Configuration.MESSAGES.sendMessage(sender, ConfigurationValue.SUCCESS, new Object[0]);
                break;
            }
        }
    }
    
    static {
        SPACE_JOINER = Joiner.on(" ");
        DO_APPLY_SKIN = new SkinFunction() {
            @Override
            public void apply(final CommandSender commandSender, final NPC npc, final String skinName, @Nullable final SkinFetcherResult result) {
                NPCSkin.forName(skinName, (paramArrayOfString, throwable) -> {
                    if (throwable != null) {
                        Configuration.MESSAGES.sendMessage(commandSender, ConfigurationValue.CANT_GET_SKIN, skinName);
                    }
                    else {
                        npc.changeSkin(NPCSkin.forValues(paramArrayOfString));
                        Configuration.MESSAGES.sendMessage(commandSender, ConfigurationValue.GET_SKIN, new Object[0]);
                    }
                    if (result != null) {
                        result.onDone(paramArrayOfString, throwable);
                    }
                });
            }
        };
    }
    
    interface SkinFunction
    {
        void apply(final CommandSender p0, final NPC p1, final String p2, final SkinFetcherResult p3);
    }
}
