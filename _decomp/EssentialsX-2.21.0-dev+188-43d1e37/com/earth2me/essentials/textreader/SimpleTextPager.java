// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.textreader;

import com.earth2me.essentials.I18n;
import java.util.Iterator;
import com.earth2me.essentials.CommandSource;

public class SimpleTextPager
{
    private final transient IResolvable resolvable;
    
    public SimpleTextPager(final IResolvable resolvable) {
        this.resolvable = resolvable;
    }
    
    public void showPage(final CommandSource sender) {
        if (this.resolvable instanceof ITranslatableText) {
            final ITranslatableText text = (ITranslatableText)this.resolvable;
            for (final ITranslatableText.TranslatableText line : text.getLines()) {
                sender.sendTl(line.getKey(), line.getArgs());
            }
        }
        else if (this.resolvable instanceof IText) {
            for (final String line2 : ((IText)this.resolvable).getLines()) {
                sender.sendMessage(line2);
            }
        }
    }
    
    public void showPage(final CommandSource sender, final String pageStr, final String commandName) {
        int page = 1;
        if (pageStr != null) {
            try {
                page = Integer.parseInt(pageStr);
            }
            catch (final NumberFormatException ex) {}
            if (page < 1) {
                page = 1;
            }
        }
        final int start = (page - 1) * 9;
        final int end = this.resolvable.getLineCount();
        final int pages = end / 9 + ((end % 9 > 0) ? 1 : 0);
        if (page > pages) {
            sender.sendTl("infoUnknownChapter", new Object[0]);
            return;
        }
        if (commandName != null) {
            final StringBuilder content = new StringBuilder();
            final String[] title = commandName.split(" ", 2);
            if (title.length > 1) {
                content.append(I18n.capitalCase(title[0])).append(": ");
                content.append(title[1]);
            }
            else {
                content.append(I18n.capitalCase(commandName));
            }
            sender.sendTl("infoPages", page, pages, content);
        }
        for (int i = start; i < end && i < start + 9; ++i) {
            if (this.resolvable instanceof ITranslatableText) {
                final ITranslatableText.TranslatableText text = ((ITranslatableText)this.resolvable).getLines().get(i);
                sender.sendTl(text.getKey(), text.getArgs());
            }
            else if (this.resolvable instanceof IText) {
                sender.sendMessage(((IText)this.resolvable).getLines().get(i));
            }
        }
        if (page < pages && commandName != null) {
            sender.sendTl("readNextPage", commandName, page + 1);
        }
    }
}
