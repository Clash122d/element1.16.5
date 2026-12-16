// 
// Decompiled by Procyon v0.6.0
// 

package net.axay.antidisconnectspam.config;

import org.bukkit.entity.Player;
import net.axay.antidisconnectspam.functionality.SettingsGUI;
import java.util.ArrayList;
import java.util.List;
import com.google.gson.annotations.SerializedName;

public class MainConfig
{
    @SerializedName("if_disable_kick")
    private boolean disableKick;
    @SerializedName("disabled_reasons")
    private List<String> disabledKicks;
    @SerializedName("if_send_warn_message")
    private boolean sendWarnMessage;
    @SerializedName("warn_message")
    private String warnMessage;
    @SerializedName("if_change_kick_reason")
    private boolean changeKickReason;
    @SerializedName("changed_kick_reason")
    private String changedKickReason;
    
    public MainConfig() {
        this.disableKick = true;
        (this.disabledKicks = new ArrayList<String>()).add("disconnect.spam");
        this.disabledKicks.add("disconnect spam");
        this.disabledKicks.add("Kicked for spamming");
        this.sendWarnMessage = false;
        this.warnMessage = "&cHey, &7stop spamming!";
        this.changeKickReason = true;
        this.changedKickReason = "&cHey, &7stop spamming!";
    }
    
    public void applyToSettingsGUI(final SettingsGUI settingsGUI) {
        int location = 0;
        final ArrayList<String> disableKickLore = new ArrayList<String>();
        disableKickLore.add("§7This toggles if the kick types");
        disableKickLore.add("§7as defined in the config");
        disableKickLore.add("§7(probably §fdisconnect.spam§7)");
        disableKickLore.add("§7should be disabled or not.");
        final SettingsGUI.SettingCallback disableKickCallback = new SettingsGUI.SettingCallback() {
            @Override
            public boolean runToggle(final Player p, final boolean newstate) {
                MainConfig.this.setDisableKick(newstate);
                MainConfig.this.sendEditNotification(p);
                return true;
            }
        };
        settingsGUI.setSetting(location, this.isDisableKick() ? SettingsGUI.SettingType.BOOLEAN_ACTIVE : SettingsGUI.SettingType.BOOLEAN_INACTIVE, "§eIF §6DISABLE KICK", disableKickLore, disableKickCallback);
        ++location;
        final ArrayList<String> sendWarnMessageLore = new ArrayList<String>();
        sendWarnMessageLore.add("§7This sets whether the player");
        sendWarnMessageLore.add("§7receives a warning if he");
        sendWarnMessageLore.add("§7should have been kicked for spam.");
        sendWarnMessageLore.add("§cThis feature only applies if");
        sendWarnMessageLore.add("§cthe §fDISABLE KICK §cfeature §a§lis");
        sendWarnMessageLore.add("§a§lenabled too§c.");
        final SettingsGUI.SettingCallback sendWarnMessageCallback = new SettingsGUI.SettingCallback() {
            @Override
            public boolean runToggle(final Player p, final boolean newstate) {
                MainConfig.this.setSendWarnMessage(newstate);
                MainConfig.this.sendEditNotification(p);
                return true;
            }
        };
        settingsGUI.setSetting(location, this.isSendWarnMessage() ? SettingsGUI.SettingType.BOOLEAN_ACTIVE : SettingsGUI.SettingType.BOOLEAN_INACTIVE, "§eIF §6SEND WARN MESSAGE", sendWarnMessageLore, sendWarnMessageCallback);
        ++location;
        final ArrayList<String> changeKickReasonLore = new ArrayList<String>();
        changeKickReasonLore.add("§7This sets whether the player");
        changeKickReasonLore.add("§7should receive a different");
        changeKickReasonLore.add("§7kickmessage when he gets kicked");
        changeKickReasonLore.add("§7because of spam.");
        changeKickReasonLore.add("§cThis feature only applies if");
        changeKickReasonLore.add("§cthe §fDISABLE KICK §cfeature is");
        changeKickReasonLore.add("§c§lnot enabled.");
        final SettingsGUI.SettingCallback changeKickReasonCallback = new SettingsGUI.SettingCallback() {
            @Override
            public boolean runToggle(final Player p, final boolean newstate) {
                MainConfig.this.setChangeKickReason(newstate);
                MainConfig.this.sendEditNotification(p);
                return true;
            }
        };
        settingsGUI.setSetting(location, this.isChangeKickReason() ? SettingsGUI.SettingType.BOOLEAN_ACTIVE : SettingsGUI.SettingType.BOOLEAN_INACTIVE, "§eIF §6CHANGE KICK REASON", changeKickReasonLore, changeKickReasonCallback);
        final ArrayList<String> otherSettingsLore = new ArrayList<String>();
        otherSettingsLore.add("§c§lTo edit all other text");
        otherSettingsLore.add("§c§lrelated settings, please visit");
        otherSettingsLore.add("§c§lthe §econfig.json §c§lfile!");
        settingsGUI.setSetting(8, SettingsGUI.SettingType.NEUTRAL, "§6§lOTHER SETTINGS", otherSettingsLore, new SettingsGUI.SettingCallback() {});
    }
    
    public void sendEditNotification(final Player p) {
        p.sendMessage("§eYou have edited a config file! Run §c/antids saveconfig §ein order to save the changes you made ingame! §cOtherwise they will be lost!");
    }
    
    public boolean isDisableKick() {
        return this.disableKick;
    }
    
    public void setDisableKick(final boolean disableKick) {
        this.disableKick = disableKick;
    }
    
    public List<String> getDisabledKicks() {
        return this.disabledKicks;
    }
    
    public void setDisabledKicks(final List<String> disabledKicks) {
        this.disabledKicks = disabledKicks;
    }
    
    public boolean isSendWarnMessage() {
        return this.sendWarnMessage;
    }
    
    public void setSendWarnMessage(final boolean sendWarnMessage) {
        this.sendWarnMessage = sendWarnMessage;
    }
    
    public String getWarnMessage() {
        return this.warnMessage;
    }
    
    public void setWarnMessage(final String warnMessage) {
        this.warnMessage = warnMessage;
    }
    
    public boolean isChangeKickReason() {
        return this.changeKickReason;
    }
    
    public void setChangeKickReason(final boolean changeKickReason) {
        this.changeKickReason = changeKickReason;
    }
    
    public String getChangedKickReason() {
        return this.changedKickReason;
    }
    
    public void setChangedKickReason(final String changedKickReason) {
        this.changedKickReason = changedKickReason;
    }
}
