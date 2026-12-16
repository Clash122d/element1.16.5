// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra;

import org.bukkit.ChatColor;
import lombok.Generated;

public enum CanBendResultType implements CanBendResult
{
    ALLOWED(true, ""), 
    TOGGLED_ALL(false, String.valueOf(ChatColor.RED) + "\u0421\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0438 \u043e\u0442\u043a\u043b\u044e\u0447\u0435\u043d\u044b"), 
    TOGGLED_ELEMENT(false, String.valueOf(ChatColor.RED) + "\u042d\u043b\u0435\u043c\u0435\u043d\u0442 \u0434\u043b\u044f \u044d\u0442\u043e\u0439 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0438 \u043e\u0442\u043a\u043b\u044e\u0447\u0435\u043d"), 
    TOGGLED_BEND(false, String.valueOf(ChatColor.RED) + "Shift F: \u0412\u044b \u0432\u044b\u043a\u043b\u044e\u0447\u0438\u043b\u0438 \u043c\u0430\u0433\u0438\u044e. \u041d\u0430\u043f\u0438\u0448\u0438\u0442\u0435 /b t."), 
    GAME_MODE(false, String.valueOf(ChatColor.GOLD) + "\u0421\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c \u0440\u0430\u0431\u043e\u0442\u0430\u0435\u0442 \u0442\u043e\u043b\u044c\u043a\u043e \u0432 \u0440\u0435\u0436\u0438\u043c\u0435 \u0432\u044b\u0436\u0438\u0432\u0430\u043d\u0438\u044f"), 
    BIND(false, String.valueOf(ChatColor.RED) + "\u0421\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c \u043d\u0435\u043b\u044c\u0437\u044f \u0437\u0430\u0431\u0438\u043d\u0434\u0438\u0442\u044c \u0441\u0435\u0439\u0447\u0430\u0441"), 
    WORLD(false, String.valueOf(ChatColor.RED) + "\u0421\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c \u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d\u0430 \u0432 \u044d\u0442\u043e\u043c \u043c\u0438\u0440\u0435"), 
    PARALYZE(false, String.valueOf(ChatColor.DARK_PURPLE) + "\u041f\u0430\u0440\u0430\u043b\u0438\u0437\u0430\u0446\u0438\u044f"), 
    CHI_BLOCKED(false, String.valueOf(ChatColor.DARK_PURPLE) + "\u0411\u043b\u043e\u043a\u0438\u0440\u043e\u0432\u043a\u0430 \u0427\u0438"), 
    METAL_CLIPS(false, String.valueOf(ChatColor.GRAY) + "\u041a\u043e\u043d\u0442\u0440\u043e\u043b\u0438\u0440\u0443\u0435\u0442\u0441\u044f \u043c\u0435\u0442\u0430\u043b\u043b\u043e\u043c"), 
    BLOOD_BENT(false, String.valueOf(ChatColor.DARK_RED) + "\u041a\u043e\u043d\u0442\u0440\u043e\u043b\u0438\u0440\u0443\u0435\u0442\u0441\u044f \u043a\u0440\u043e\u0432\u044c\u044e"), 
    REGION(false, String.valueOf(ChatColor.RED) + "\u0421\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c \u043d\u0435\u043b\u044c\u0437\u044f \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0432 \u044d\u0442\u043e\u043c \u0440\u0435\u0433\u0438\u043e\u043d\u0435"), 
    SOLAR_ECLIPSE(false, String.valueOf(ChatColor.YELLOW) + "\u0421\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c \u043d\u0435 \u0440\u0430\u0431\u043e\u0442\u0430\u0435\u0442 \u0432 \u0441\u043e\u043b\u043d\u0435\u0447\u043d\u043e\u0435 \u0437\u0430\u0442\u043c\u0435\u043d\u0438\u0435"), 
    LUNAR_ECLIPSE(false, String.valueOf(ChatColor.AQUA) + "\u0421\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c \u043d\u0435 \u0440\u0430\u0431\u043e\u0442\u0430\u0435\u0442 \u0432 \u043b\u0443\u043d\u043d\u043e\u0435 \u0437\u0430\u0442\u043c\u0435\u043d\u0438\u0435"), 
    COOLDOWN(false, String.valueOf(ChatColor.RED) + "\u0421\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c \u043f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0436\u0430\u0435\u0442\u0441\u044f"), 
    OTHER(false, String.valueOf(ChatColor.RED) + "\u041d\u0435\u043b\u044c\u0437\u044f \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0441\u0435\u0439\u0447\u0430\u0441");
    
    private final boolean allowed;
    private String reason;
    
    @Generated
    private CanBendResultType(final boolean allowed, final String reason) {
        this.allowed = allowed;
        this.reason = reason;
    }
    
    @Generated
    @Override
    public boolean isAllowed() {
        return this.allowed;
    }
    
    @Generated
    @Override
    public String getReason() {
        return this.reason;
    }
    
    @Generated
    @Override
    public String toString() {
        return "CanBendResultType." + this.name() + "(allowed=" + this.isAllowed() + ", reason=" + this.getReason();
    }
    
    @Generated
    public void setReason(final String reason) {
        this.reason = reason;
    }
}
