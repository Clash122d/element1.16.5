// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials;

import java.util.Date;
import java.util.ArrayList;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.essentialsx.api.v2.events.UserMailEvent;
import java.util.UUID;
import net.essentialsx.api.v2.services.mail.MailMessage;
import net.essentialsx.api.v2.services.mail.MailSender;
import net.ess3.api.IUser;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.ServicePriority;
import java.text.SimpleDateFormat;
import net.essentialsx.api.v2.services.mail.MailService;

public class MailServiceImpl implements MailService
{
    private final transient ThreadLocal<SimpleDateFormat> df;
    
    public MailServiceImpl(final IEssentials ess) {
        this.df = ThreadLocal.withInitial(() -> new SimpleDateFormat("yyyy/MM/dd HH:mm"));
        ess.getServer().getServicesManager().register((Class)MailService.class, (Object)this, (Plugin)ess, ServicePriority.Normal);
    }
    
    @Override
    public void sendMail(final IUser recipient, final MailSender sender, final String message) {
        this.sendMail(recipient, sender, message, 0L);
    }
    
    @Override
    public void sendMail(final IUser recipient, final MailSender sender, final String message, final long expireAt) {
        this.sendMail(recipient, new MailMessage(false, false, sender.getName(), sender.getUUID(), System.currentTimeMillis(), expireAt, message));
    }
    
    @Override
    public void sendLegacyMail(final IUser recipient, final String message) {
        this.sendMail(recipient, new MailMessage(false, true, null, null, 0L, 0L, message));
    }
    
    private void sendMail(final IUser recipient, final MailMessage message) {
        final UserMailEvent event = new UserMailEvent(recipient, message);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        final ArrayList<MailMessage> messages = recipient.getMailMessages();
        messages.add(0, message);
        recipient.setMailList(messages);
    }
    
    @Override
    public String getMailLine(final MailMessage mail) {
        final String message = mail.getMessage();
        if (mail.isLegacy()) {
            return I18n.tlLiteral("mailMessage", message);
        }
        final String expire = (mail.getTimeExpire() != 0L) ? "Timed" : "";
        return I18n.tlLiteral((mail.isRead() ? "mailFormatNewRead" : "mailFormatNew") + expire, this.df.get().format(new Date(mail.getTimeSent())), mail.getSenderUsername(), message);
    }
    
    @Override
    public String getMailTlKey(final MailMessage message) {
        if (message.isLegacy()) {
            return "mailMessage";
        }
        final String expire = (message.getTimeExpire() != 0L) ? "Timed" : "";
        return (message.isRead() ? "mailFormatNewRead" : "mailFormatNew") + expire;
    }
    
    @Override
    public Object[] getMailTlArgs(final MailMessage message) {
        if (message.isLegacy()) {
            return new Object[] { message.getMessage() };
        }
        return new Object[] { this.df.get().format(new Date(message.getTimeSent())), message.getSenderUsername(), message.getMessage() };
    }
}
