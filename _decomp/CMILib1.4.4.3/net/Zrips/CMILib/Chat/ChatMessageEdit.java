// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Chat;

import org.bukkit.Bukkit;
import net.Zrips.CMILib.Colors.CMIChatColor;
import net.Zrips.CMILib.Locale.LC;
import net.Zrips.CMILib.RawMessages.RawMessage;
import net.Zrips.CMILib.CMILib;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.UUID;

public class ChatMessageEdit
{
    private UUID uuid;
    Long time;
    private boolean keep;
    private String cancelVariable;
    private boolean checkForCancel;
    private String pasteInString;
    
    public ChatMessageEdit(final CommandSender sender) {
        this((sender instanceof Player) ? ((Player)sender).getUniqueId() : CMILib.getInstance().getServerUUID());
    }
    
    public ChatMessageEdit(final CommandSender sender, final String pasteInText) {
        this((sender instanceof Player) ? ((Player)sender).getUniqueId() : CMILib.getInstance().getServerUUID(), pasteInText);
    }
    
    public ChatMessageEdit(final UUID uuid) {
        this(uuid, null);
    }
    
    public ChatMessageEdit(final UUID uuid, final String pasteInText) {
        this.uuid = null;
        this.time = 0L;
        this.keep = false;
        this.cancelVariable = "cancel";
        this.checkForCancel = false;
        this.pasteInString = null;
        this.uuid = uuid;
        ChatEditorManager.add(this);
        this.time = System.currentTimeMillis();
        this.pasteInString = pasteInText;
    }
    
    public void printMessage() {
        this.printMessage(null);
    }
    
    public void printMessage(final String customText) {
        if (this.pasteInString != null) {
            final RawMessage rm = new RawMessage();
            rm.addText((customText == null) ? LC.modify_commandEditInfo.getLocale(new Object[0]) : CMIChatColor.translate(customText));
            rm.addHover(LC.info_Click.getLocale(new Object[0]));
            rm.addSuggestion(this.pasteInString);
            rm.show(Bukkit.getPlayer(this.uuid));
        }
    }
    
    public void run(final String message) {
    }
    
    public void onCancel() {
    }
    
    public void onDisable() {
    }
    
    public void delete() {
        ChatEditorManager.delete(this);
    }
    
    public UUID getUuid() {
        return this.uuid;
    }
    
    public void setUuid(final UUID uuid) {
        this.uuid = uuid;
    }
    
    public boolean isKeep() {
        return this.keep;
    }
    
    public void setKeep(final boolean keep) {
        this.keep = keep;
    }
    
    public String getCancelVariable() {
        return this.cancelVariable;
    }
    
    public void setCancelVariable(final String cancelVariable) {
        this.cancelVariable = cancelVariable;
    }
    
    public boolean isCheckForCancel() {
        return this.checkForCancel;
    }
    
    public void setCheckForCancel(final boolean checkForCancel) {
        this.checkForCancel = checkForCancel;
    }
    
    public String getPasteInString() {
        return this.pasteInString;
    }
}
