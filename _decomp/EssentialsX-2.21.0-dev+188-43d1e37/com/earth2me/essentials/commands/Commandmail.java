// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import java.util.Iterator;
import java.util.UUID;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import com.earth2me.essentials.Console;
import com.earth2me.essentials.CommandSource;
import java.util.ListIterator;
import java.util.ArrayList;
import com.earth2me.essentials.utils.NumberUtil;
import com.earth2me.essentials.messaging.IMessageRecipient;
import net.essentialsx.api.v2.services.mail.MailSender;
import net.ess3.api.IUser;
import com.earth2me.essentials.utils.StringUtil;
import com.earth2me.essentials.utils.FormatUtil;
import com.earth2me.essentials.utils.DateUtil;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.textreader.IResolvable;
import com.earth2me.essentials.textreader.SimpleTextPager;
import net.essentialsx.api.v2.services.mail.MailMessage;
import com.earth2me.essentials.textreader.SimpleTranslatableText;
import com.earth2me.essentials.User;
import org.bukkit.Server;

public class Commandmail extends EssentialsCommand
{
    private static int mailsPerMinute;
    private static long timestamp;
    
    public Commandmail() {
        super("mail");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        if (args.length >= 1 && "read".equalsIgnoreCase(args[0])) {
            final ArrayList<MailMessage> mail = user.getMailMessages();
            if (mail == null || mail.size() == 0) {
                user.sendTl("noMail", new Object[0]);
                throw new NoChargeException();
            }
            final SimpleTranslatableText input = new SimpleTranslatableText();
            final ListIterator<MailMessage> iterator = mail.listIterator();
            while (iterator.hasNext()) {
                final MailMessage mailObj = iterator.next();
                if (mailObj.isExpired()) {
                    iterator.remove();
                }
                else {
                    input.addLine(this.ess.getMail().getMailTlKey(mailObj), this.ess.getMail().getMailTlArgs(mailObj));
                    iterator.set(new MailMessage(true, mailObj.isLegacy(), mailObj.getSenderUsername(), mailObj.getSenderUUID(), mailObj.getTimeSent(), mailObj.getTimeExpire(), mailObj.getMessage()));
                }
            }
            if (input.getLines().isEmpty()) {
                user.sendTl("noMail", new Object[0]);
                throw new NoChargeException();
            }
            final SimpleTextPager pager = new SimpleTextPager(input);
            pager.showPage(user.getSource(), (args.length > 1) ? args[1] : null, commandLabel + " " + args[0]);
            user.sendTl("mailClear", new Object[0]);
            user.setMailList(mail);
        }
        else if (args.length >= 3 && "send".equalsIgnoreCase(args[0])) {
            if (!user.isAuthorized("essentials.mail.send")) {
                throw new TranslatableException("noPerm", new Object[] { "essentials.mail.send" });
            }
            if (user.isMuted()) {
                final String dateDiff = (user.getMuteTimeout() > 0L) ? DateUtil.formatDateDiff(user.getMuteTimeout()) : null;
                if (dateDiff == null) {
                    throw new TranslatableException(user.hasMuteReason() ? "voiceSilencedReason" : "voiceSilenced", new Object[] { user.getMuteReason() });
                }
                throw new TranslatableException(user.hasMuteReason() ? "voiceSilencedReasonTime" : "voiceSilencedTime", new Object[] { dateDiff, user.getMuteReason() });
            }
            else {
                User u;
                try {
                    u = this.getPlayer(server, args[1], true, true);
                }
                catch (final PlayerNotFoundException e) {
                    throw new TranslatableException("playerNeverOnServer", new Object[] { args[1] });
                }
                final String msg = FormatUtil.formatMessage(user, "essentials.mail", StringUtil.sanitizeString(FormatUtil.stripFormat(EssentialsCommand.getFinalArg(args, 2))));
                if (msg.length() > 1000) {
                    throw new TranslatableException("mailTooLong", new Object[0]);
                }
                if (!u.isIgnoredPlayer(user)) {
                    if (Math.abs(System.currentTimeMillis() - Commandmail.timestamp) > 60000L) {
                        Commandmail.timestamp = System.currentTimeMillis();
                        Commandmail.mailsPerMinute = 0;
                    }
                    ++Commandmail.mailsPerMinute;
                    if (Commandmail.mailsPerMinute > this.ess.getSettings().getMailsPerMinute()) {
                        throw new TranslatableException("mailDelay", new Object[] { this.ess.getSettings().getMailsPerMinute() });
                    }
                    u.sendMail(user, msg);
                }
                user.sendTl("mailSentTo", u.getDisplayName(), u.getName());
                user.sendMessage(msg);
            }
        }
        else if (args.length >= 4 && "sendtemp".equalsIgnoreCase(args[0])) {
            if (!user.isAuthorized("essentials.mail.sendtemp")) {
                throw new TranslatableException("noPerm", new Object[] { "essentials.mail.sendtemp" });
            }
            if (user.isMuted()) {
                final String dateDiff = (user.getMuteTimeout() > 0L) ? DateUtil.formatDateDiff(user.getMuteTimeout()) : null;
                if (dateDiff == null) {
                    throw new TranslatableException(user.hasMuteReason() ? "voiceSilencedReason" : "voiceSilenced", new Object[] { user.getMuteReason() });
                }
                throw new TranslatableException(user.hasMuteReason() ? "voiceSilencedReasonTime" : "voiceSilencedTime", new Object[] { dateDiff, user.getMuteReason() });
            }
            else {
                User u;
                try {
                    u = this.getPlayer(server, args[1], true, true);
                }
                catch (final PlayerNotFoundException e) {
                    throw new TranslatableException("playerNeverOnServer", new Object[] { args[1] });
                }
                final long dateDiff2 = DateUtil.parseDateDiff(args[2], true);
                final String msg2 = FormatUtil.formatMessage(user, "essentials.mail", StringUtil.sanitizeString(FormatUtil.stripFormat(EssentialsCommand.getFinalArg(args, 3))));
                if (msg2.length() > 1000) {
                    throw new TranslatableException("mailTooLong", new Object[0]);
                }
                if (!u.isIgnoredPlayer(user)) {
                    if (Math.abs(System.currentTimeMillis() - Commandmail.timestamp) > 60000L) {
                        Commandmail.timestamp = System.currentTimeMillis();
                        Commandmail.mailsPerMinute = 0;
                    }
                    ++Commandmail.mailsPerMinute;
                    if (Commandmail.mailsPerMinute > this.ess.getSettings().getMailsPerMinute()) {
                        throw new TranslatableException("mailDelay", new Object[] { this.ess.getSettings().getMailsPerMinute() });
                    }
                    u.sendMail(user, msg2, dateDiff2);
                }
                user.sendTl("mailSentToExpire", u.getDisplayName(), DateUtil.formatDateDiff(dateDiff2), u.getName());
                user.sendMessage(msg2);
            }
        }
        else if (args.length > 1 && "sendall".equalsIgnoreCase(args[0])) {
            if (!user.isAuthorized("essentials.mail.sendall")) {
                throw new TranslatableException("noPerm", new Object[] { "essentials.mail.sendall" });
            }
            this.ess.runTaskAsynchronously(new SendAll(user, FormatUtil.formatMessage(user, "essentials.mail", StringUtil.sanitizeString(FormatUtil.stripFormat(EssentialsCommand.getFinalArg(args, 1)))), 0L));
            user.sendTl("mailSent", new Object[0]);
        }
        else if (args.length >= 3 && "sendtempall".equalsIgnoreCase(args[0])) {
            if (!user.isAuthorized("essentials.mail.sendtempall")) {
                throw new TranslatableException("noPerm", new Object[] { "essentials.mail.sendtempall" });
            }
            this.ess.runTaskAsynchronously(new SendAll(user, FormatUtil.formatMessage(user, "essentials.mail", StringUtil.sanitizeString(FormatUtil.stripFormat(EssentialsCommand.getFinalArg(args, 2)))), DateUtil.parseDateDiff(args[1], true)));
            user.sendTl("mailSent", new Object[0]);
        }
        else if (args.length >= 1 && "clear".equalsIgnoreCase(args[0])) {
            User mailUser = user;
            int toRemove = -1;
            if (args.length > 1) {
                if (NumberUtil.isPositiveInt(args[1])) {
                    toRemove = Integer.parseInt(args[1]);
                }
                else {
                    if (!user.isAuthorized("essentials.mail.clear.others")) {
                        throw new TranslatableException("noPerm", new Object[] { "essentials.mail.clear.others" });
                    }
                    mailUser = this.getPlayer(this.ess.getServer(), user, args, 1, true);
                    if (args.length > 2 && NumberUtil.isPositiveInt(args[2])) {
                        toRemove = Integer.parseInt(args[2]);
                    }
                }
            }
            final ArrayList<MailMessage> mails = mailUser.getMailMessages();
            if (mails == null || mails.isEmpty()) {
                user.sendTl((mailUser == user) ? "noMail" : "noMailOther", mailUser.getDisplayName());
                throw new NoChargeException();
            }
            if (toRemove > 0) {
                if (toRemove > mails.size()) {
                    user.sendTl("mailClearIndex", mails.size());
                    throw new NoChargeException();
                }
                mails.remove(toRemove - 1);
                mailUser.setMailList(mails);
            }
            else {
                mailUser.setMailList(null);
            }
            user.sendTl("mailCleared", new Object[0]);
        }
        else {
            if (args.length < 1 || !"clearall".equalsIgnoreCase(args[0])) {
                throw new NotEnoughArgumentsException();
            }
            if (!user.isAuthorized("essentials.mail.clearall")) {
                throw new TranslatableException("noPerm", new Object[] { "essentials.mail.clearall" });
            }
            this.ess.runTaskAsynchronously(new ClearAll());
            user.sendTl("mailClearedAll", new Object[0]);
        }
    }
    
    @Override
    protected void run(final Server server, final CommandSource sender, final String commandLabel, final String[] args) throws Exception {
        if (args.length >= 1 && "read".equalsIgnoreCase(args[0])) {
            throw new TranslatableException("onlyPlayers", new Object[] { commandLabel + " read" });
        }
        if (args.length > 1 && "clear".equalsIgnoreCase(args[0])) {
            final User mailUser = this.getPlayer(server, args[1], true, true);
            final int toRemove = (args.length > 2) ? (NumberUtil.isPositiveInt(args[2]) ? Integer.parseInt(args[2]) : -1) : -1;
            final ArrayList<MailMessage> mails = mailUser.getMailMessages();
            if (mails == null || mails.isEmpty()) {
                sender.sendTl("noMailOther", mailUser.getDisplayName());
                throw new NoChargeException();
            }
            if (toRemove > 0) {
                if (toRemove > mails.size()) {
                    sender.sendTl("mailClearIndex", mails.size());
                    throw new NoChargeException();
                }
                mails.remove(toRemove - 1);
                mailUser.setMailList(mails);
            }
            else {
                mailUser.setMailList(null);
            }
            sender.sendTl("mailCleared", new Object[0]);
        }
        else {
            if (args.length >= 1 && "clearall".equalsIgnoreCase(args[0])) {
                this.ess.runTaskAsynchronously(new ClearAll());
                sender.sendTl("mailClearedAll", new Object[0]);
                return;
            }
            if (args.length >= 3 && "send".equalsIgnoreCase(args[0])) {
                User u;
                try {
                    u = this.getPlayer(server, args[1], true, true);
                }
                catch (final PlayerNotFoundException e) {
                    throw new TranslatableException("playerNeverOnServer", new Object[] { args[1] });
                }
                u.sendMail(Console.getInstance(), FormatUtil.replaceFormat(EssentialsCommand.getFinalArg(args, 2)));
                sender.sendTl("mailSent", new Object[0]);
                return;
            }
            if (args.length >= 4 && "sendtemp".equalsIgnoreCase(args[0])) {
                User u;
                try {
                    u = this.getPlayer(server, args[1], true, true);
                }
                catch (final PlayerNotFoundException e) {
                    throw new TranslatableException("playerNeverOnServer", new Object[] { args[1] });
                }
                final long dateDiff = DateUtil.parseDateDiff(args[2], true);
                u.sendMail(Console.getInstance(), FormatUtil.replaceFormat(EssentialsCommand.getFinalArg(args, 3)), dateDiff);
                sender.sendTl("mailSent", new Object[0]);
                return;
            }
            if (args.length >= 2 && "sendall".equalsIgnoreCase(args[0])) {
                this.ess.runTaskAsynchronously(new SendAll(Console.getInstance(), FormatUtil.replaceFormat(EssentialsCommand.getFinalArg(args, 1)), 0L));
                sender.sendTl("mailSent", new Object[0]);
                return;
            }
            if (args.length >= 3 && "sendtempall".equalsIgnoreCase(args[0])) {
                final long dateDiff2 = DateUtil.parseDateDiff(args[1], true);
                this.ess.runTaskAsynchronously(new SendAll(Console.getInstance(), FormatUtil.replaceFormat(EssentialsCommand.getFinalArg(args, 2)), dateDiff2));
                sender.sendTl("mailSent", new Object[0]);
                return;
            }
            if (args.length >= 2) {
                User u;
                try {
                    u = this.getPlayer(server, args[0], true, true);
                }
                catch (final PlayerNotFoundException e) {
                    throw new TranslatableException("playerNeverOnServer", new Object[] { args[0] });
                }
                u.sendMail(Console.getInstance(), FormatUtil.replaceFormat(EssentialsCommand.getFinalArg(args, 1)));
                sender.sendTl("mailSent", new Object[0]);
                return;
            }
            throw new NotEnoughArgumentsException();
        }
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = Lists.newArrayList((Object[])new String[] { "read", "clear" });
            if (user.isAuthorized("essentials.mail.send")) {
                options.add("send");
            }
            if (user.isAuthorized("essentials.mail.sendtemp")) {
                options.add("sendtemp");
            }
            if (user.isAuthorized("essentials.mail.sendall")) {
                options.add("sendall");
            }
            if (user.isAuthorized("essentials.mail.sendtempall")) {
                options.add("sendtempall");
            }
            if (user.isAuthorized("essentials.mail.clearall")) {
                options.add("clearall");
            }
            return options;
        }
        if (args.length == 2) {
            if ((args[0].equalsIgnoreCase("send") && user.isAuthorized("essentials.mail.send")) || (args[0].equalsIgnoreCase("sendtemp") && user.isAuthorized("essentials.mail.sendtemp")) || (args[0].equalsIgnoreCase("clear") && user.isAuthorized("essentials.mail.clear.others"))) {
                return this.getPlayers(server, user);
            }
            if (args[0].equalsIgnoreCase("sendtempall") && user.isAuthorized("essentials.mail.sendtempall")) {
                return Commandmail.COMMON_DATE_DIFFS;
            }
            if (args[0].equalsIgnoreCase("read")) {
                final ArrayList<MailMessage> mail = user.getMailMessages();
                final int pages = (mail != null) ? (mail.size() / 9 + ((mail.size() % 9 > 0) ? 1 : 0)) : 0;
                if (pages == 0) {
                    return Lists.newArrayList((Object[])new String[] { "0" });
                }
                final List<String> options2 = new ArrayList<String>();
                for (int i = 0; i < pages; ++i) {
                    options2.add(String.valueOf(i + 1));
                }
                return options2;
            }
            else if (args[0].equalsIgnoreCase("clear")) {
                final ArrayList<MailMessage> mail = user.getMailMessages();
                if (mail.size() >= 9) {
                    return Lists.newArrayList((Object[])new String[] { "1", "2", "3", "4", "5", "6", "7", "8", "9" });
                }
                final List<String> options3 = new ArrayList<String>();
                for (int j = 0; j < mail.size(); ++j) {
                    options3.add(String.valueOf(j + 1));
                }
                return options3;
            }
        }
        else if (args.length == 3 && args[0].equalsIgnoreCase("sendtemp") && user.isAuthorized("essentials.mail.sendtemp")) {
            return Commandmail.COMMON_DATE_DIFFS;
        }
        return Collections.emptyList();
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final CommandSource sender, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            return Lists.newArrayList((Object[])new String[] { "send", "sendall", "sendtemp", "sendtempall", "clearall", "clear" });
        }
        if (args.length == 2) {
            if (args[0].equalsIgnoreCase("send") || args[0].equalsIgnoreCase("sendtemp") || args[0].equalsIgnoreCase("clear")) {
                return this.getPlayers(server, sender);
            }
            if (args[0].equalsIgnoreCase("sendtempall")) {
                return Commandmail.COMMON_DATE_DIFFS;
            }
        }
        else if (args.length == 3 && args[0].equalsIgnoreCase("sendtemp")) {
            return Commandmail.COMMON_DATE_DIFFS;
        }
        return Collections.emptyList();
    }
    
    static {
        Commandmail.mailsPerMinute = 0;
        Commandmail.timestamp = 0L;
    }
    
    private class SendAll implements Runnable
    {
        private final IMessageRecipient messageRecipient;
        private final String message;
        private final long dateDiff;
        
        SendAll(final IMessageRecipient messageRecipient, final String message, final long dateDiff) {
            this.messageRecipient = messageRecipient;
            this.message = message;
            this.dateDiff = dateDiff;
        }
        
        @Override
        public void run() {
            for (final UUID u : Commandmail.this.ess.getUsers().getAllUserUUIDs()) {
                final User user = Commandmail.this.ess.getUsers().loadUncachedUser(u);
                if (user != null) {
                    user.sendMail(this.messageRecipient, this.message, this.dateDiff);
                }
            }
        }
    }
    
    private class ClearAll implements Runnable
    {
        @Override
        public void run() {
            for (final UUID u : Commandmail.this.ess.getUsers().getAllUserUUIDs()) {
                final User user = Commandmail.this.ess.getUsers().loadUncachedUser(u);
                if (user != null) {
                    user.setMailList(null);
                }
            }
        }
    }
}
