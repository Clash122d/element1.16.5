// 
// Decompiled by Procyon v0.6.0
// 

package net.essentialsx.api.v2.services.mail;

import net.ess3.api.IUser;

public interface MailService
{
    void sendMail(final IUser recipient, final MailSender sender, final String message);
    
    void sendMail(final IUser recipient, final MailSender sender, final String message, final long expireAt);
    
    @Deprecated
    void sendLegacyMail(final IUser recipient, final String message);
    
    String getMailLine(final MailMessage message);
    
    String getMailTlKey(final MailMessage message);
    
    Object[] getMailTlArgs(final MailMessage message);
}
