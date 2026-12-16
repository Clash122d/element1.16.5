// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Chat;

import net.Zrips.CMILib.Container.CMIText;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.Zrips.CMILib.Locale.LC;
import net.Zrips.CMILib.RawMessages.RawMessageCommand;
import net.Zrips.CMILib.CMILib;
import org.bukkit.entity.Player;
import java.util.UUID;
import java.util.ArrayList;
import net.Zrips.CMILib.Container.PageInfo;
import net.Zrips.CMILib.RawMessages.RawMessage;
import java.util.List;
import org.bukkit.command.CommandSender;

public class ChatMessageObjectEdit
{
    private CommandSender sender;
    Long time;
    private List<ChatEditorObject> lines;
    private List<String> modifyInfo;
    private boolean delRequiresConfirmation;
    private RawMessage topLine;
    private boolean basicNew;
    private boolean addNew;
    private int maxSize;
    private PageInfo pi;
    
    public ChatMessageObjectEdit(final CommandSender sender, final PageInfo pi) {
        this(sender, 0, pi);
    }
    
    public ChatMessageObjectEdit(final CommandSender sender, final int maxSize, final PageInfo pi) {
        this.sender = null;
        this.time = 0L;
        this.lines = new ArrayList<ChatEditorObject>();
        this.modifyInfo = new ArrayList<String>();
        this.delRequiresConfirmation = true;
        this.basicNew = false;
        this.addNew = true;
        this.maxSize = 0;
        this.sender = sender;
        this.maxSize = maxSize;
        this.pi = pi;
        this.time = System.currentTimeMillis();
    }
    
    public void addline(final ChatEditorObject CEO) {
        this.lines.add(CEO);
    }
    
    public void onUpdate() {
    }
    
    public void beforePrint() {
    }
    
    public void clicked(final int place) {
    }
    
    public void newAdd(final String message) {
    }
    
    public UUID getUuid() {
        return (this.sender instanceof Player) ? ((Player)this.sender).getUniqueId() : CMILib.getInstance().getServerUUID();
    }
    
    public void print() {
        this.beforePrint();
        if (this.topLine != null) {
            this.topLine.show(this.sender);
        }
        for (int i = 0; i < this.lines.size(); ++i) {
            final RawMessage rm = new RawMessage();
            final ChatEditorObject line = this.lines.get(i);
            RawMessageCommand rmc = new RawMessageCommand() {
                @Override
                public void run(final CommandSender sender) {
                    if (ChatMessageObjectEdit.this.delRequiresConfirmation) {
                        final RawMessage confirmationRm = new RawMessage();
                        final RawMessageCommand confirmationRmc = new RawMessageCommand() {
                            @Override
                            public void run(final CommandSender sender) {
                                line.onDelete();
                            }
                        };
                        confirmationRm.addText(LC.info_ClickToConfirmDelete.getLocale("[name]", line.getText()));
                        confirmationRm.addHover(LC.info_Click.getLocale(new Object[0]));
                        confirmationRm.addCommand(confirmationRmc);
                        confirmationRm.show(sender);
                        return;
                    }
                    line.onDelete();
                }
            };
            rmc.setKeep(true);
            rm.addText(LC.modify_deleteSymbol.getLocale(new Object[0]) + " ").addHover(LC.modify_deleteSymbolHover.getLocale("[text]", i + this.pi.getStart() + 1)).addCommand(rmc.getCommand());
            String number = String.valueOf(i + this.pi.getStart() + 1);
            if ((this.pi.getStart() < 99 && this.pi.getEnd() > 98 && i + this.pi.getStart() + 1 < 100) || i + this.pi.getStart() < 9) {
                number = LC.modify_listAlign.getLocale(new Object[0]) + CMIChatColor.getLastColors(LC.modify_listNumbering.getLocale(new Object[0])) + number;
            }
            rm.addText(LC.modify_listNumbering.getLocale("[number]", number));
            rmc = new RawMessageCommand() {
                @Override
                public void run(final CommandSender sender) {
                    line.onClick();
                }
            };
            rmc.setKeep(true);
            if (line.getLine() != null) {
                rm.addRM(line.getLine(), true);
            }
            else {
                rm.addText(LC.modify_editLineColor.getLocale(new Object[0]) + line.getText()).addHover(line.getHover());
                if (line.getSuggestion() == null) {
                    rm.addCommand(rmc.getCommand());
                }
                else {
                    rm.addSuggestion(line.getSuggestion());
                }
            }
            rm.show(this.sender);
        }
        if (this.isAddNew()) {
            final RawMessage rm2 = new RawMessage();
            if (this.maxSize <= 0 || this.lines.size() < this.maxSize) {
                final RawMessageCommand rmc2 = new RawMessageCommand() {
                    @Override
                    public void run(final CommandSender sender) {
                        if (ChatMessageObjectEdit.this.maxSize > 0 && ChatMessageObjectEdit.this.lines.size() >= ChatMessageObjectEdit.this.maxSize) {
                            LC.modify_listLimit.sendMessage(sender, "[amount]", ChatMessageObjectEdit.this.maxSize);
                            return;
                        }
                        if (ChatMessageObjectEdit.this.isBasicNew()) {
                            ChatMessageObjectEdit.this.newAdd(null);
                        }
                        else {
                            final ChatMessageEdit chatEdit = new ChatMessageEdit(sender) {
                                @Override
                                public void run(final String message) {
                                    if (!CMIText.isValidString(CMIChatColor.deColorize(message))) {
                                        return;
                                    }
                                    ChatMessageObjectEdit.this.newAdd(message);
                                }
                                
                                @Override
                                public void onDisable() {
                                }
                            };
                            chatEdit.setCheckForCancel(true);
                            LC.modify_lineAddInfo.sendMessage(sender, new Object[0]);
                        }
                    }
                };
                rmc2.setKeep(true);
                rm2.addText(" " + LC.modify_addSymbol.getLocale(new Object[0]) + " ").addHover(LC.modify_addSymbolHover.getLocale(new Object[0])).addCommand(rmc2.getCommand());
                rm2.addText(LC.modify_listNumbering.getLocale("[number]", ((this.pi.getTotalEntries() < 9) ? (LC.modify_listAlign.getLocale(new Object[0]) + CMIChatColor.getLastColors(LC.modify_listNumbering.getLocale(new Object[0]))) : "") + (this.pi.getTotalEntries() + 1)));
            }
            rm2.show(this.sender);
        }
    }
    
    public List<ChatEditorObject> getLines() {
        return this.lines;
    }
    
    public void setLines(final List<ChatEditorObject> lines) {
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
    
    public PageInfo getPageInfo() {
        return this.pi;
    }
    
    public boolean isDelRequiresConfirmation() {
        return this.delRequiresConfirmation;
    }
    
    public void setDelRequiresConfirmation(final boolean delRequiresConfirmation) {
        this.delRequiresConfirmation = delRequiresConfirmation;
    }
    
    public boolean isAddNew() {
        return this.addNew;
    }
    
    public void setAddNew(final boolean addNew) {
        this.addNew = addNew;
    }
    
    public boolean isBasicNew() {
        return this.basicNew;
    }
    
    public void setBasicNew(final boolean basicNew) {
        this.basicNew = basicNew;
    }
}
