// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Chat;

import org.bukkit.Location;
import net.Zrips.CMILib.Container.CMILocation;
import java.util.Iterator;
import net.Zrips.CMILib.Container.CMIText;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.Zrips.CMILib.Locale.LC;
import net.Zrips.CMILib.RawMessages.RawMessageCommand;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import net.Zrips.CMILib.CMILib;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import net.Zrips.CMILib.Container.PageInfo;
import net.Zrips.CMILib.RawMessages.RawMessage;
import java.util.List;
import java.util.UUID;

public class ChatMessageListEdit
{
    private UUID uuid;
    Long time;
    private boolean delRequiresConfirmation;
    private boolean flatenLines;
    private boolean identifyEmptylines;
    private boolean fillWithEmpty;
    private List<Object> lines;
    private List<String> modifyInfo;
    private RawMessage topLine;
    private RawMessage bottomLine;
    private ChatEditType type;
    private int maxSize;
    private boolean addNew;
    private PageInfo pi;
    private int shortenLines;
    
    public ChatMessageListEdit(final CommandSender sender, final Object lines, final ChatEditType type, final int maxSize) {
        this((sender instanceof Player) ? ((Player)sender).getUniqueId() : CMILib.getInstance().getServerUUID(), lines, type, maxSize);
    }
    
    public ChatMessageListEdit(final CommandSender sender, final Object lines, final ChatEditType type) {
        this((sender instanceof Player) ? ((Player)sender).getUniqueId() : CMILib.getInstance().getServerUUID(), lines, type, 0);
    }
    
    public ChatMessageListEdit(final UUID uuid, final Object lines, final ChatEditType type) {
        this(uuid, lines, type, 0);
    }
    
    public ChatMessageListEdit(final UUID uuid, final Object lines, ChatEditType type, final int maxSize) {
        this.uuid = null;
        this.time = 0L;
        this.delRequiresConfirmation = true;
        this.flatenLines = false;
        this.identifyEmptylines = false;
        this.fillWithEmpty = false;
        this.lines = new ArrayList<Object>();
        this.modifyInfo = new ArrayList<String>();
        this.type = ChatEditType.String;
        this.maxSize = 0;
        this.addNew = true;
        this.pi = null;
        this.shortenLines = 0;
        this.uuid = uuid;
        this.lines = (List)lines;
        this.type = type;
        this.maxSize = maxSize;
        if (type == null && !this.lines.isEmpty()) {
            type = ((this.lines.get(0) instanceof String) ? ChatEditType.String : ChatEditType.Location);
        }
        this.time = System.currentTimeMillis();
    }
    
    public void onUpdate() {
    }
    
    public void beforePrint() {
    }
    
    public void clicked(final int place) {
    }
    
    public UUID getUuid() {
        return this.uuid;
    }
    
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
    }
    
    public void print() {
        this.beforePrint();
        CommandSender sender = (CommandSender)Bukkit.getPlayer(this.uuid);
        if (this.uuid == CMILib.getInstance().getServerUUID()) {
            sender = (CommandSender)Bukkit.getConsoleSender();
        }
        if (this.topLine != null) {
            this.topLine.show(sender);
        }
        for (int i = 0; i < this.lines.size(); ++i) {
            if (this.pi == null || this.pi.isEntryOk()) {
                if (this.pi != null && this.pi.isBreak()) {
                    break;
                }
                final RawMessage rm = new RawMessage();
                final int fxedI = i;
                RawMessageCommand rmc = new RawMessageCommand() {
                    @Override
                    public void run(final CommandSender sender) {
                        if (ChatMessageListEdit.this.delRequiresConfirmation) {
                            final RawMessage confirmationRm = new RawMessage();
                            final RawMessageCommand confirmationRmc = new RawMessageCommand() {
                                @Override
                                public void run(final CommandSender sender) {
                                    ChatMessageListEdit.this.remove(fxedI);
                                    ChatMessageListEdit.this.print();
                                }
                            };
                            confirmationRm.addText(LC.info_ClickToConfirmDelete.getLocale("[name]", fxedI + 1));
                            confirmationRm.addHover(LC.info_Click.getLocale(new Object[0]));
                            confirmationRm.addCommand(confirmationRmc);
                            confirmationRm.show(sender);
                            return;
                        }
                        ChatMessageListEdit.this.remove(fxedI);
                        ChatMessageListEdit.this.print();
                    }
                };
                rm.addText(LC.modify_deleteSymbol.getLocale(new Object[0]) + " ").addHover(LC.modify_deleteSymbolHover.getLocale("[text]", i + 1)).addCommand(rmc.getCommand());
                rm.addText(LC.modify_listNumbering.getLocale("[number]", ((i < 9) ? (LC.modify_listAlign.getLocale(new Object[0]) + CMIChatColor.getLastColors(LC.modify_listNumbering.getLocale(new Object[0]))) : "") + (i + 1)));
                rmc = new RawMessageCommand() {
                    @Override
                    public void run(final CommandSender sender) {
                        ChatMessageListEdit.this.move(fxedI, dir.up);
                        ChatMessageListEdit.this.print();
                    }
                };
                rm.addText(LC.modify_listUpSymbol.getLocale(new Object[0])).addHover(LC.modify_listUpSymbolHover.getLocale(new Object[0])).addCommand(rmc.getCommand());
                rmc = new RawMessageCommand() {
                    @Override
                    public void run(final CommandSender sender) {
                        ChatMessageListEdit.this.move(fxedI, dir.down);
                        ChatMessageListEdit.this.print();
                    }
                };
                rm.addText(LC.modify_listDownSymbol.getLocale(new Object[0])).addHover(LC.modify_listDownSymbolHover.getLocale(new Object[0])).addCommand(rmc.getCommand());
                rm.addText(" ");
                final int ii = i;
                if (this.type.equals(ChatEditType.String)) {
                    rmc = new RawMessageCommand() {
                        @Override
                        public void run(final CommandSender sender) {
                            final ChatMessageEdit chatEdit = new ChatMessageEdit(sender) {
                                @Override
                                public void run(final String message) {
                                    if (!CMIText.isValidString(CMIChatColor.deColorize(message))) {
                                        return;
                                    }
                                    if (ChatMessageListEdit.this.maxSize > 0 && ChatMessageListEdit.this.lines.size() >= ChatMessageListEdit.this.maxSize && ii + 1 > ChatMessageListEdit.this.maxSize) {
                                        LC.modify_listLimit.sendMessage(sender, "[amount]", ChatMessageListEdit.this.maxSize);
                                        return;
                                    }
                                    while (ChatMessageListEdit.this.lines.size() <= ii) {
                                        ChatMessageListEdit.this.lines.add("");
                                    }
                                    ChatMessageListEdit.this.lines.set(ii, message);
                                    ChatMessageListEdit.this.onUpdate();
                                }
                                
                                @Override
                                public void onDisable() {
                                    ChatMessageListEdit.this.print();
                                }
                            };
                            chatEdit.setCheckForCancel(true);
                            final RawMessage rm = new RawMessage();
                            String hover = LC.info_ClickToPaste.getLocale(new Object[0]);
                            for (final String one : ChatMessageListEdit.this.modifyInfo) {
                                hover = hover + "\n" + one;
                            }
                            rm.addText(LC.modify_commandEditInfo.getLocale(new Object[0])).addHover(hover);
                            if (ChatMessageListEdit.this.lines.size() > ii) {
                                rm.addSuggestion(CMIChatColor.deColorize(ChatMessageListEdit.this.lines.get(ii), false));
                            }
                            rm.show(sender);
                        }
                    };
                    String text = this.lines.get(i);
                    if (this.isFlatenLines()) {
                        text = CMIChatColor.flaten(text);
                    }
                    if (this.getShortenLines() > 0) {
                        text = CMIText.truncate(text, this.getShortenLines(), "...");
                    }
                    if (this.isIdentifyEmptylines() && (text.isEmpty() || text.equalsIgnoreCase(" "))) {
                        rm.addText(LC.modify_emptyLine.getLocale(new Object[0]));
                    }
                    else {
                        rm.addText(LC.modify_editLineColor.getLocale(new Object[0]) + text);
                    }
                    rm.addHover(LC.modify_editSymbolHover.getLocale("[text]", i + 1)).addCommand(rmc.getCommand());
                }
                else if (this.type.equals(ChatEditType.Location)) {
                    rm.addText(LC.modify_editLineColor.getLocale(new Object[0]) + CMILocation.toString(this.lines.get(i)));
                    rm.addHover(LC.info_ClickToPaste.getLocale(new Object[0]));
                    rm.addSuggestion(CMILocation.toString(this.lines.get(i)));
                }
                rm.show(sender);
            }
        }
        if (this.isAddNew()) {
            final RawMessage rm2 = new RawMessage();
            if (this.maxSize <= 0 || this.lines.size() < this.maxSize) {
                final RawMessageCommand rmc2 = new RawMessageCommand() {
                    @Override
                    public void run(final CommandSender sender) {
                        if (ChatMessageListEdit.this.maxSize > 0 && ChatMessageListEdit.this.lines.size() >= ChatMessageListEdit.this.maxSize) {
                            LC.modify_listLimit.sendMessage(sender, "[amount]", ChatMessageListEdit.this.maxSize);
                            return;
                        }
                        switch (ChatMessageListEdit.this.type) {
                            case Location: {
                                final Player player = Bukkit.getPlayer(ChatMessageListEdit.this.uuid);
                                ChatMessageListEdit.this.lines.add(new CMILocation(player.getLocation()));
                                ChatMessageListEdit.this.onUpdate();
                                ChatMessageListEdit.this.print();
                                break;
                            }
                            case String: {
                                final ChatMessageEdit chatEdit = new ChatMessageEdit(sender) {
                                    @Override
                                    public void run(final String message) {
                                        if (!CMIText.isValidString(CMIChatColor.deColorize(message))) {
                                            return;
                                        }
                                        ChatMessageListEdit.this.lines.add(message);
                                        ChatMessageListEdit.this.onUpdate();
                                    }
                                    
                                    @Override
                                    public void onDisable() {
                                        ChatMessageListEdit.this.print();
                                    }
                                };
                                chatEdit.setCheckForCancel(true);
                                LC.modify_lineAddInfo.sendMessage(sender, new Object[0]);
                                break;
                            }
                        }
                    }
                };
                rm2.addText(" " + LC.modify_addSymbol.getLocale(new Object[0]) + " ").addHover(LC.modify_addSymbolHover.getLocale(new Object[0])).addCommand(rmc2.getCommand());
                rm2.addText(LC.modify_listNumbering.getLocale("[number]", ((this.lines.size() < 9) ? (LC.modify_listAlign.getLocale(new Object[0]) + CMIChatColor.getLastColors(LC.modify_listNumbering.getLocale(new Object[0]))) : "") + (this.lines.size() + 1)));
            }
            rm2.show(sender);
        }
        if (this.bottomLine != null) {
            this.bottomLine.show(sender);
        }
        if (this.pi != null) {
            this.pi.autoPagination(sender);
        }
    }
    
    private void remove(final int place) {
        if (this.lines.size() >= place) {
            if (this.isFillWithEmpty()) {
                this.lines.set(place, "");
            }
            else {
                this.lines.remove(place);
            }
            this.onUpdate();
        }
    }
    
    private void move(final int from, final dir direction) {
        final int to = from + direction.getValue();
        Object tocmd = null;
        Object fromcmd = null;
        if (this.lines.size() >= to + 1 && to >= 0) {
            tocmd = this.lines.get(to);
        }
        if (this.lines.size() >= from + 1 && from >= 0) {
            fromcmd = this.lines.get(from);
        }
        if (tocmd != null && fromcmd != null) {
            this.lines.set(to, fromcmd);
            this.lines.set(from, tocmd);
        }
        this.onUpdate();
    }
    
    public List<Object> getLines() {
        return this.lines;
    }
    
    public void setLines(final List<Object> lines) {
        this.lines = lines;
    }
    
    public RawMessage getTopLine() {
        return this.topLine;
    }
    
    public void setTopLine(final RawMessage topLine) {
        this.topLine = topLine;
    }
    
    public List<String> getModifyInfo() {
        return this.modifyInfo;
    }
    
    public void setModifyInfo(final List<String> modifyInfo) {
        this.modifyInfo = modifyInfo;
    }
    
    public boolean isFlatenLines() {
        return this.flatenLines;
    }
    
    public void setFlatenLines(final boolean flatenLines) {
        this.flatenLines = flatenLines;
    }
    
    public boolean isAddNew() {
        return this.addNew;
    }
    
    public void setAddNew(final boolean addNew) {
        this.addNew = addNew;
    }
    
    public RawMessage getBottomLine() {
        return this.bottomLine;
    }
    
    public void setBottomLine(final RawMessage bottomLine) {
        this.bottomLine = bottomLine;
    }
    
    public boolean isIdentifyEmptylines() {
        return this.identifyEmptylines;
    }
    
    public void setIdentifyEmptylines(final boolean identifyEmptylines) {
        this.identifyEmptylines = identifyEmptylines;
    }
    
    public boolean isFillWithEmpty() {
        return this.fillWithEmpty;
    }
    
    public void setFillWithEmpty(final boolean fillWithEmpty) {
        this.fillWithEmpty = fillWithEmpty;
    }
    
    public PageInfo getPageInfo() {
        return this.pi;
    }
    
    public void setPageInfo(final PageInfo pi) {
        this.pi = pi;
    }
    
    public int getShortenLines() {
        return this.shortenLines;
    }
    
    public void setShortenLines(final int shortenLines) {
        this.shortenLines = shortenLines;
    }
    
    public enum ChatEditType
    {
        String, 
        Location;
    }
    
    private enum dir
    {
        up(-1), 
        down(1);
        
        private int val;
        
        private dir(final int val) {
            this.val = val;
        }
        
        public int getValue() {
            return this.val;
        }
    }
}
