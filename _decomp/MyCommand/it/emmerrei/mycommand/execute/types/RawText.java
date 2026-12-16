// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import net.md_5.bungee.api.ChatMessageType;
import it.emmerrei.mycommand.utilities.Language;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.chat.ComponentSerializer;
import net.md_5.bungee.api.ChatColor;
import it.emmerrei.mycommand.Main;
import java.util.ArrayList;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.BaseComponent;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.entity.Player;
import java.util.logging.Logger;

public class RawText
{
    static Logger log;
    public static String RAW_TEXT_SPLIT;
    
    static {
        RawText.log = Logger.getLogger("Minecraft");
        RawText.RAW_TEXT_SPLIT = ";";
    }
    
    public static BaseComponent[] sendRaw(final Player player, String OriginalMessage, final ReplaceVariables.ReplaceExceptions ReplaceMode, final boolean replacevariables, final boolean showtext) {
        if (replacevariables) {
            OriginalMessage = ReplaceVariables.Replace(player, OriginalMessage, "", ReplaceMode, 0, false);
        }
        final BaseComponent[] components = TextComponent.fromLegacyText("");
        String[] split;
        for (int length = (split = OriginalMessage.split("<and>")).length, k = 0; k < length; ++k) {
            String Message = split[k];
            String ClickMode = "";
            if (Message.startsWith("$OPEN_URL$")) {
                Message = Message.replace("$OPEN_URL$", "");
                ClickMode = "OPEN_URL";
            }
            else if (Message.startsWith("$RUN_COMMAND$")) {
                Message = Message.replace("$RUN_COMMAND$", "");
                ClickMode = "RUN_COMMAND";
            }
            else if (Message.startsWith("$COPY_TO_CLIPBOARD$")) {
                Message = Message.replace("$COPY_TO_CLIPBOARD$", "");
                ClickMode = "COPY_TO_CLIPBOARD";
            }
            else if (Message.startsWith("$CHANGE_PAGE$")) {
                Message = Message.replace("$CHANGE_PAGE$", "");
                ClickMode = "CHANGE_PAGE";
            }
            final ArrayList<String> SplittedMessage = new ArrayList<String>();
            String[] split2;
            for (int length2 = (split2 = Message.split(RawText.RAW_TEXT_SPLIT)).length, l = 0; l < length2; ++l) {
                final String s = split2[l];
                SplittedMessage.add(s);
            }
            BaseComponent component = (BaseComponent)new TextComponent((String)SplittedMessage.get(0));
            if (Main.SUPPORTS_HEX_COLORS) {
                final TextComponent tc = new TextComponent();
                String[] split3;
                for (int length3 = (split3 = SplittedMessage.get(0).split(" ")).length, n = 0; n < length3; ++n) {
                    final String spaced_message = split3[n];
                    if (spaced_message.contains("$hex%#")) {
                        for (int i = 0; i < spaced_message.length(); ++i) {
                            if (i < spaced_message.length() - 13) {
                                final String temp = spaced_message.substring(i, i + 13);
                                if (temp.startsWith("$hex%#") && temp.endsWith("%")) {
                                    final ChatColor color = ChatColor.of(temp.substring(5, 12));
                                    final String text = spaced_message.replace("$hex%" + temp.substring(5, 12) + "%", "");
                                    if (tc.getText() == "") {
                                        tc.setColor(color);
                                        tc.setText(text);
                                    }
                                    else {
                                        final TextComponent to_add = new TextComponent();
                                        to_add.setText(" " + text);
                                        to_add.setColor(color);
                                        tc.addExtra((BaseComponent)to_add);
                                    }
                                    i += 12;
                                }
                            }
                        }
                    }
                    else if (tc.getText() == "") {
                        tc.setText(spaced_message);
                    }
                    else {
                        String text2 = tc.getText();
                        text2 = String.valueOf(text2) + " " + spaced_message;
                        tc.setText(text2);
                    }
                }
                component = (BaseComponent)tc;
            }
            if (SplittedMessage.size() > 1) {
                if (!SplittedMessage.get(1).equalsIgnoreCase("%skip%")) {
                    String HoverMessage = SplittedMessage.get(1);
                    String HoverMode = "";
                    if (HoverMessage.startsWith("$SHOW_ITEM$")) {
                        HoverMessage = HoverMessage.replace("$SHOW_ITEM$", "");
                        HoverMode = "SHOW_ITEM";
                    }
                    else if (HoverMessage.startsWith("$SHOW_ENTITY$")) {
                        HoverMessage = HoverMessage.replace("$SHOW_ENTITY$", "");
                        HoverMode = "SHOW_ENTITY";
                    }
                    final TextComponent hoverMessage = new TextComponent("");
                    if (HoverMessage.split("<newline>").length > 0) {
                        final TextComponent newLine = new TextComponent(ComponentSerializer.parse("{text: \"\n\"}"));
                        int j = 1;
                        String[] split4;
                        for (int length4 = (split4 = HoverMessage.split("<newline>")).length, n2 = 0; n2 < length4; ++n2) {
                            final String s2 = split4[n2];
                            hoverMessage.addExtra((BaseComponent)new TextComponent(s2));
                            if (j < HoverMessage.split("<newline>").length) {
                                hoverMessage.addExtra((BaseComponent)newLine);
                            }
                            ++j;
                        }
                    }
                    else {
                        hoverMessage.addExtra((BaseComponent)new TextComponent(HoverMessage));
                    }
                    HoverEvent hoverEvent = new HoverEvent(HoverEvent.Action.SHOW_TEXT, new BaseComponent[] { (BaseComponent)hoverMessage });
                    if (HoverMode.equalsIgnoreCase("SHOW_ITEM")) {
                        hoverEvent = new HoverEvent(HoverEvent.Action.SHOW_ITEM, new BaseComponent[] { (BaseComponent)new TextComponent("{id:minecraft:" + HoverMessage.toLowerCase() + "}") });
                    }
                    else if (HoverMode.equalsIgnoreCase("SHOW_ENTITY")) {
                        hoverEvent = new HoverEvent(HoverEvent.Action.SHOW_ENTITY, new BaseComponent[] { (BaseComponent)new TextComponent("value:\"{type:'" + HoverMessage.toLowerCase() + "'}\"") });
                    }
                    component.setHoverEvent(hoverEvent);
                }
                if (SplittedMessage.size() > 2) {
                    String event_command = SplittedMessage.get(2);
                    if (event_command.startsWith(" ")) {
                        event_command = event_command.replaceFirst(" ", "");
                    }
                    ClickEvent clickEvent = new ClickEvent(ClickEvent.Action.SUGGEST_COMMAND, event_command);
                    if (ClickMode.equalsIgnoreCase("OPEN_URL")) {
                        clickEvent = new ClickEvent(ClickEvent.Action.OPEN_URL, event_command);
                    }
                    else if (ClickMode.equalsIgnoreCase("RUN_COMMAND")) {
                        clickEvent = new ClickEvent(ClickEvent.Action.RUN_COMMAND, event_command);
                    }
                    else if (ClickMode.equalsIgnoreCase("COPY_TO_CLIPBOARD")) {
                        clickEvent = new ClickEvent(ClickEvent.Action.COPY_TO_CLIPBOARD, event_command);
                    }
                    else if (ClickMode.equalsIgnoreCase("CHANGE_PAGE")) {
                        clickEvent = new ClickEvent(ClickEvent.Action.CHANGE_PAGE, event_command);
                    }
                    component.setClickEvent(clickEvent);
                }
            }
            BaseComponent[] array;
            for (int length5 = (array = components).length, n3 = 0; n3 < length5; ++n3) {
                final BaseComponent c = array[n3];
                c.addExtra(component);
            }
        }
        if (showtext) {
            player.spigot().sendMessage(components);
            return null;
        }
        return components;
    }
    
    public static void sendActionBar(final Player player, String Message) {
        if (Main.FIX_FOR_VERY_OLDS_VERSION) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cYou can't run this command type on 1.8 servers and below.");
            return;
        }
        Message = ReplaceVariables.Replace(player, Message, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
        final BaseComponent[] components = TextComponent.fromLegacyText(Message);
        player.spigot().sendMessage(ChatMessageType.ACTION_BAR, (BaseComponent)new TextComponent(BaseComponent.toLegacyText(components)));
    }
}
