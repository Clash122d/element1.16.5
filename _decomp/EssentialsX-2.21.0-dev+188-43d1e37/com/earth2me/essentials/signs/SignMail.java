// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import java.util.ListIterator;
import java.util.ArrayList;
import net.essentialsx.api.v2.services.mail.MailMessage;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.User;

public class SignMail extends EssentialsSign
{
    public SignMail() {
        super("Mail");
    }
    
    @Override
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException {
        final ArrayList<MailMessage> mail = player.getMailMessages();
        final ListIterator<MailMessage> iterator = mail.listIterator();
        boolean hadMail = false;
        while (iterator.hasNext()) {
            final MailMessage mailObj = iterator.next();
            if (mailObj.isExpired()) {
                iterator.remove();
            }
            else {
                hadMail = true;
                player.sendMessage(ess.getMail().getMailLine(mailObj));
                iterator.set(new MailMessage(true, mailObj.isLegacy(), mailObj.getSenderUsername(), mailObj.getSenderUUID(), mailObj.getTimeSent(), mailObj.getTimeExpire(), mailObj.getMessage()));
            }
        }
        if (!hadMail) {
            player.sendTl("noNewMail", new Object[0]);
            return false;
        }
        player.setMailList(mail);
        player.sendTl("markMailAsRead", new Object[0]);
        return true;
    }
}
