// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.commands.list.inventory;

import com.google.common.collect.Iterables;
import io.github.gonalez.znpcs.npc.NPCAction;
import java.util.List;
import java.util.Collections;
import java.util.Collection;
import org.bukkit.event.inventory.InventoryClickEvent;
import io.github.gonalez.znpcs.npc.conversation.ConversationKey;
import com.google.common.primitives.Ints;
import org.bukkit.command.CommandSender;
import io.github.gonalez.znpcs.configuration.ConfigurationValue;
import io.github.gonalez.znpcs.configuration.Configuration;
import io.github.gonalez.znpcs.user.EventService;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import io.github.gonalez.znpcs.user.ZUser;
import io.github.gonalez.znpcs.utility.Utils;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.ChatColor;
import io.github.gonalez.znpcs.utility.itemstack.ItemStackBuilder;
import org.bukkit.Material;
import io.github.gonalez.znpcs.npc.conversation.Conversation;
import io.github.gonalez.znpcs.configuration.ConfigurationConstants;
import io.github.gonalez.znpcs.utility.inventory.ZInventoryPage;
import org.bukkit.entity.Player;
import com.google.common.base.Joiner;
import com.google.common.base.Splitter;
import io.github.gonalez.znpcs.utility.inventory.ZInventory;

public class ConversationGUI extends ZInventory
{
    private static final String WHITESPACE = " ";
    private static final Splitter SPACE_SPLITTER;
    private static final Joiner SPACE_JOINER;
    
    public ConversationGUI(final Player player) {
        super(player);
        this.setCurrentPage(new MainPage(this));
    }
    
    static {
        SPACE_SPLITTER = Splitter.on(" ");
        SPACE_JOINER = Joiner.on(" ");
    }
    
    static class MainPage extends ZInventoryPage
    {
        public MainPage(final ZInventory inventory) {
            super(inventory, "Conversations", 5);
        }
        
        @Override
        public void update() {
            for (int i = 0; i < ConfigurationConstants.NPC_CONVERSATIONS.size(); ++i) {
                final Conversation conversation = ConfigurationConstants.NPC_CONVERSATIONS.get(i);
                this.addItem(ItemStackBuilder.forMaterial(Material.PAPER).setName(ChatColor.GREEN + conversation.getName()).setLore("&7this conversation has &b" + conversation.getTexts().size() + " &7texts,", "&7it will activate when a player is on a &b" + conversation.getRadius() + "x" + conversation.getRadius() + " &7radius,", "&7or when a player interacts with an npc.", "&7when the conversation is finish, there is a &b" + conversation.getDelay() + "s &7delay to start again.", "&f&lUSES", " &bLeft-click &7to manage texts.", " &bRight-click &7to add a new text.", " &bQ &7to change the radius.", " &bMiddle-click &7to change the cooldown.").build(), i, clickEvent -> {
                    if (clickEvent.getClick() == ClickType.DROP) {
                        Utils.sendTitle(this.getPlayer(), "&b&lCHANGE RADIUS", "&7Type the new radius...");
                        EventService.addService(ZUser.find(this.getPlayer()), AsyncPlayerChatEvent.class).addConsumer(event -> {
                            if (!ConfigurationConstants.NPC_CONVERSATIONS.contains(conversation)) {
                                Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.NO_CONVERSATION_FOUND, new Object[0]);
                            }
                            else {
                                final Integer radius = Ints.tryParse(event.getMessage());
                                if (radius == null) {
                                    Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.INVALID_NUMBER, new Object[0]);
                                }
                                else if (radius < 0) {
                                    Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.INVALID_NUMBER, new Object[0]);
                                }
                                else {
                                    conversation.setRadius(radius);
                                    Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.SUCCESS, new Object[0]);
                                }
                            }
                        }).addConsumer(event -> this.openInventory());
                    }
                    else if (clickEvent.isRightClick()) {
                        Utils.sendTitle(this.getPlayer(), "&e&lADD LINE", "&7Type the new line...");
                        EventService.addService(ZUser.find(this.getPlayer()), AsyncPlayerChatEvent.class).addConsumer(event -> {
                            if (!ConfigurationConstants.NPC_CONVERSATIONS.contains(conversation)) {
                                Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.NO_CONVERSATION_FOUND, new Object[0]);
                            }
                            else {
                                conversation.getTexts().add(new ConversationKey(event.getMessage()));
                                Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.SUCCESS, new Object[0]);
                            }
                        }).addConsumer(event -> this.openInventory());
                    }
                    else if (clickEvent.isLeftClick()) {
                        new EditConversationPage(this.getInventory(), conversation).openInventory();
                    }
                    else if (clickEvent.getClick() == ClickType.MIDDLE) {
                        Utils.sendTitle(this.getPlayer(), "&6&lCHANGE COOLDOWN", "&7Type the new cooldown...");
                        EventService.addService(ZUser.find(this.getPlayer()), AsyncPlayerChatEvent.class).addConsumer(event -> {
                            if (!ConfigurationConstants.NPC_CONVERSATIONS.contains(conversation)) {
                                Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.NO_CONVERSATION_FOUND, new Object[0]);
                            }
                            else {
                                final Integer cooldown = Ints.tryParse(event.getMessage());
                                if (cooldown == null) {
                                    Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.INVALID_NUMBER, new Object[0]);
                                }
                                else if (cooldown < 0) {
                                    Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.INVALID_NUMBER, new Object[0]);
                                }
                                else {
                                    conversation.setDelay(cooldown);
                                    Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.SUCCESS, new Object[0]);
                                }
                            }
                        }).addConsumer(event -> this.openInventory());
                    }
                    return;
                });
            }
        }
        
        static class EditConversationPage extends ZInventoryPage
        {
            private final Conversation conversation;
            
            public EditConversationPage(final ZInventory inventory, final Conversation conversation) {
                super(inventory, "Editing conversation " + conversation.getName(), 5);
                this.conversation = conversation;
            }
            
            @Override
            public void update() {
                for (int i = 0; i < this.conversation.getTexts().size(); ++i) {
                    final ConversationKey conversationKey = this.conversation.getTexts().get(i);
                    this.addItem(ItemStackBuilder.forMaterial(Material.NAME_TAG).setName(ChatColor.AQUA + conversationKey.getTextFormatted() + "....").setLore("&7this conversation text has a delay of &b" + conversationKey.getDelay() + "s &7to be executed,", "&7the sound for the text is &b" + ((conversationKey.getSoundName() == null) ? "NONE" : conversationKey.getSoundName()) + "&7,", "&7before sending the text there is a delay of &b" + conversationKey.getDelay(), "&7the index for the text is &b" + i + "&7,", "&7and the conversation has currently &b" + conversationKey.getActions().size() + " actions&7.", "&f&lUSES", " &bLeft-click &7to change the position.", " &bRight-click &7to remove text.", " &bLeft-Shift-click &7to change the sound.", " &bMiddle-click &7to change the delay.", " &bRight-Shift-click &7to edit the text.", " &bQ &7to manage actions.").build(), i, clickEvent -> {
                        if (clickEvent.getClick() == ClickType.SHIFT_LEFT) {
                            Utils.sendTitle(this.getPlayer(), "&c&lCHANGE SOUND", "&7Type the new sound...");
                            EventService.addService(ZUser.find(this.getPlayer()), AsyncPlayerChatEvent.class).addConsumer(event -> {
                                if (ConfigurationConstants.NPC_CONVERSATIONS.contains(this.conversation) && this.conversation.getTexts().contains(conversationKey)) {
                                    final String sound = event.getMessage().trim();
                                    conversationKey.setSoundName(sound);
                                    Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.SUCCESS, new Object[0]);
                                }
                                else {
                                    Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.NO_CONVERSATION_FOUND, new Object[0]);
                                }
                            }).addConsumer(event -> this.openInventory());
                        }
                        else if (clickEvent.getClick() == ClickType.SHIFT_RIGHT) {
                            Utils.sendTitle(this.getPlayer(), "&a&lEDIT TEXT", "&7Type the new text...");
                            EventService.addService(ZUser.find(this.getPlayer()), AsyncPlayerChatEvent.class).addConsumer(event -> {
                                if (ConfigurationConstants.NPC_CONVERSATIONS.contains(this.conversation) && this.conversation.getTexts().contains(conversationKey)) {
                                    conversationKey.getLines().clear();
                                    conversationKey.getLines().addAll(ConversationGUI.SPACE_SPLITTER.splitToList((CharSequence)event.getMessage()));
                                    Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.SUCCESS, new Object[0]);
                                }
                                else {
                                    Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.NO_CONVERSATION_FOUND, new Object[0]);
                                }
                            }).addConsumer(event -> this.openInventory());
                        }
                        else if (clickEvent.isLeftClick()) {
                            Utils.sendTitle(this.getPlayer(), "&e&lCHANGE POSITION &a>=0&c<=" + this.conversation.getTexts().size(), "&7Type the new position...");
                            EventService.addService(ZUser.find(this.getPlayer()), AsyncPlayerChatEvent.class).addConsumer(event -> {
                                if (ConfigurationConstants.NPC_CONVERSATIONS.contains(this.conversation) && this.conversation.getTexts().contains(conversationKey)) {
                                    final Integer position = Ints.tryParse(event.getMessage());
                                    if (position == null) {
                                        Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.INVALID_NUMBER, new Object[0]);
                                    }
                                    else if (position >= 0 && position <= this.conversation.getTexts().size() - 1) {
                                        Collections.swap(this.conversation.getTexts(), this.conversation.getTexts().indexOf(conversationKey), position);
                                        Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.SUCCESS, new Object[0]);
                                    }
                                    else {
                                        Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.INVALID_SIZE, new Object[0]);
                                    }
                                }
                                else {
                                    Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.NO_CONVERSATION_FOUND, new Object[0]);
                                }
                            }).addConsumer(event -> this.openInventory());
                        }
                        else if (clickEvent.isRightClick()) {
                            this.conversation.getTexts().remove(conversationKey);
                            Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.SUCCESS, new Object[0]);
                            this.openInventory();
                        }
                        else if (clickEvent.getClick() == ClickType.MIDDLE) {
                            Utils.sendTitle(this.getPlayer(), "&d&lCHANGE DELAY", "&7Type the new delay...");
                            EventService.addService(ZUser.find(this.getPlayer()), AsyncPlayerChatEvent.class).addConsumer(event -> {
                                if (ConfigurationConstants.NPC_CONVERSATIONS.contains(this.conversation) && this.conversation.getTexts().contains(conversationKey)) {
                                    final Integer delay = Ints.tryParse(event.getMessage());
                                    if (delay == null) {
                                        Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.INVALID_NUMBER, new Object[0]);
                                    }
                                    else if (delay < 0) {
                                        Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.INVALID_NUMBER, new Object[0]);
                                    }
                                    else {
                                        conversationKey.setDelay(delay);
                                        Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.SUCCESS, new Object[0]);
                                    }
                                }
                                else {
                                    Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.NO_CONVERSATION_FOUND, new Object[0]);
                                }
                            }).addConsumer(event -> this.openInventory());
                        }
                        else if (clickEvent.getClick() == ClickType.DROP) {
                            new ActionManagementPage(this.getInventory(), this.conversation, conversationKey).openInventory();
                        }
                        return;
                    });
                }
            }
        }
        
        static class ActionManagementPage extends ZInventoryPage
        {
            private final Conversation conversation;
            private final ConversationKey conversationKey;
            
            public ActionManagementPage(final ZInventory inventory, final Conversation conversation, final ConversationKey conversationKey) {
                super(inventory, "Editing " + conversationKey.getTextFormatted(), 5);
                this.conversation = conversation;
                this.conversationKey = conversationKey;
            }
            
            @Override
            public void update() {
                for (int i = 0; i < this.conversationKey.getActions().size(); ++i) {
                    final NPCAction znpcAction = this.conversationKey.getActions().get(i);
                    this.addItem(ItemStackBuilder.forMaterial(Material.ANVIL).setName(ChatColor.AQUA + znpcAction.getAction().substring(0, Math.min(znpcAction.getAction().length(), 24)) + "....").setLore("&7this action type is &b" + znpcAction.getActionType(), "&f&lUSES", " &bRight-click &7to remove text.").build(), i, clickEvent -> {
                        if (clickEvent.isRightClick()) {
                            this.conversationKey.getActions().remove(znpcAction);
                            Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.SUCCESS, new Object[0]);
                            this.openInventory();
                        }
                        return;
                    });
                }
                this.addItem(ItemStackBuilder.forMaterial(Material.EMERALD).setName(ChatColor.AQUA + "ADD A NEW ACTION").setLore("&7click here...").build(), this.getRows() - 5, clickEvent -> {
                    Utils.sendTitle(this.getPlayer(), "&d&lADD ACTION", "&7Type the action...");
                    EventService.addService(ZUser.find(this.getPlayer()), AsyncPlayerChatEvent.class).addConsumer(event -> {
                        if (ConfigurationConstants.NPC_CONVERSATIONS.contains(this.conversation) && this.conversation.getTexts().contains(this.conversationKey)) {
                            final List stringList = ConversationGUI.SPACE_SPLITTER.splitToList((CharSequence)event.getMessage());
                            if (stringList.size() < 2) {
                                Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.INCORRECT_USAGE, new Object[0]);
                            }
                            else {
                                this.conversationKey.getActions().add(new NPCAction(((String)stringList.get(0)).toUpperCase(), ConversationGUI.SPACE_JOINER.join(Iterables.skip((Iterable)stringList, 1))));
                                Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.SUCCESS, new Object[0]);
                            }
                        }
                        else {
                            Configuration.MESSAGES.sendMessage((CommandSender)this.getPlayer(), ConfigurationValue.NO_CONVERSATION_FOUND, new Object[0]);
                        }
                    }).addConsumer(event -> this.openInventory());
                });
            }
        }
    }
}
