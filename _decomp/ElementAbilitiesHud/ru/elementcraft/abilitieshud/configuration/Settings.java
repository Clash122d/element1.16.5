// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.configuration;

import lombok.Generated;
import java.util.Comparator;
import java.util.TreeMap;
import ru.elementcraft.abilitieshud.configuration.objects.BindingConfig;
import java.util.Map;
import ru.elementcraft.abilitieshud.configuration.objects.Messages;
import ru.elementcraft.abilitieshud.configuration.objects.InfoItem;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta.Setting;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
public class Settings
{
    @Setting("hud-send-period")
    private int hudSendPeriod;
    @Setting("cooldown-frames")
    private int cooldownFrames;
    @Setting("menu-hud-arrow")
    private String menuHudArrow;
    @Setting("info-item")
    private InfoItem infoItem;
    @Setting("messages")
    private Messages messages;
    @Setting("binding")
    private Map<String, BindingConfig> bindings;
    
    @Generated
    public Settings() {
        this.hudSendPeriod = 20;
        this.cooldownFrames = 4;
        this.menuHudArrow = "§f:offset_-79::train4::offset_29:";
        this.infoItem = new InfoItem();
        this.messages = new Messages();
        this.bindings = new TreeMap<String, BindingConfig>((Comparator)String.CASE_INSENSITIVE_ORDER) {};
    }
    
    @Generated
    public int getHudSendPeriod() {
        return this.hudSendPeriod;
    }
    
    @Generated
    public int getCooldownFrames() {
        return this.cooldownFrames;
    }
    
    @Generated
    public String getMenuHudArrow() {
        return this.menuHudArrow;
    }
    
    @Generated
    public InfoItem getInfoItem() {
        return this.infoItem;
    }
    
    @Generated
    public Messages getMessages() {
        return this.messages;
    }
    
    @Generated
    public Map<String, BindingConfig> getBindings() {
        return this.bindings;
    }
    
    @Generated
    public void setHudSendPeriod(final int hudSendPeriod) {
        this.hudSendPeriod = hudSendPeriod;
    }
    
    @Generated
    public void setCooldownFrames(final int cooldownFrames) {
        this.cooldownFrames = cooldownFrames;
    }
    
    @Generated
    public void setMenuHudArrow(final String menuHudArrow) {
        this.menuHudArrow = menuHudArrow;
    }
    
    @Generated
    public void setInfoItem(final InfoItem infoItem) {
        this.infoItem = infoItem;
    }
    
    @Generated
    public void setMessages(final Messages messages) {
        this.messages = messages;
    }
    
    @Generated
    public void setBindings(final Map<String, BindingConfig> bindings) {
        this.bindings = bindings;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Settings)) {
            return false;
        }
        final Settings other = (Settings)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getHudSendPeriod() != other.getHudSendPeriod()) {
            return false;
        }
        if (this.getCooldownFrames() != other.getCooldownFrames()) {
            return false;
        }
        final Object this$menuHudArrow = this.getMenuHudArrow();
        final Object other$menuHudArrow = other.getMenuHudArrow();
        Label_0091: {
            if (this$menuHudArrow == null) {
                if (other$menuHudArrow == null) {
                    break Label_0091;
                }
            }
            else if (this$menuHudArrow.equals(other$menuHudArrow)) {
                break Label_0091;
            }
            return false;
        }
        final Object this$infoItem = this.getInfoItem();
        final Object other$infoItem = other.getInfoItem();
        Label_0128: {
            if (this$infoItem == null) {
                if (other$infoItem == null) {
                    break Label_0128;
                }
            }
            else if (this$infoItem.equals(other$infoItem)) {
                break Label_0128;
            }
            return false;
        }
        final Object this$messages = this.getMessages();
        final Object other$messages = other.getMessages();
        Label_0165: {
            if (this$messages == null) {
                if (other$messages == null) {
                    break Label_0165;
                }
            }
            else if (this$messages.equals(other$messages)) {
                break Label_0165;
            }
            return false;
        }
        final Object this$bindings = this.getBindings();
        final Object other$bindings = other.getBindings();
        if (this$bindings == null) {
            if (other$bindings == null) {
                return true;
            }
        }
        else if (this$bindings.equals(other$bindings)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof Settings;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getHudSendPeriod();
        result = result * 59 + this.getCooldownFrames();
        final Object $menuHudArrow = this.getMenuHudArrow();
        result = result * 59 + (($menuHudArrow == null) ? 43 : $menuHudArrow.hashCode());
        final Object $infoItem = this.getInfoItem();
        result = result * 59 + (($infoItem == null) ? 43 : $infoItem.hashCode());
        final Object $messages = this.getMessages();
        result = result * 59 + (($messages == null) ? 43 : $messages.hashCode());
        final Object $bindings = this.getBindings();
        result = result * 59 + (($bindings == null) ? 43 : $bindings.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Settings(hudSendPeriod=" + this.getHudSendPeriod() + ", cooldownFrames=" + this.getCooldownFrames() + ", menuHudArrow=" + this.getMenuHudArrow() + ", infoItem=" + String.valueOf(this.getInfoItem()) + ", messages=" + String.valueOf(this.getMessages()) + ", bindings=" + String.valueOf(this.getBindings());
    }
}
