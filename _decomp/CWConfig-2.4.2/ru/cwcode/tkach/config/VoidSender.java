// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config;

import net.kyori.adventure.audience.Audience;
import ru.cwcode.cwutils.messages.TargetableMessageReturn;
import net.kyori.adventure.text.Component;
import ru.cwcode.commands.api.Sender;

public class VoidSender implements Sender
{
    public static final VoidSender INSTANCE;
    
    public boolean hasPermission(final String str) {
        return false;
    }
    
    public String getName() {
        return "";
    }
    
    public void sendMessage(final Component line) {
    }
    
    public boolean isPlayer() {
        return false;
    }
    
    public void sendMessage(final TargetableMessageReturn targetable) {
    }
    
    public void sendMessage(final String message) {
    }
    
    public Audience getAudience() {
        return null;
    }
    
    public void confirm(final String confirmableString, final long timeToConfirm, final Runnable onConfirm, final Runnable onExpired) {
    }
    
    static {
        INSTANCE = new VoidSender();
    }
}
