// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.textreader;

import java.util.Iterator;
import java.util.Map;
import java.util.List;
import java.util.Locale;
import com.earth2me.essentials.I18n;
import com.earth2me.essentials.CommandSource;

public class TextPager
{
    private final transient IText text;
    private final transient boolean onePage;
    
    public TextPager(final IText text) {
        this(text, false);
    }
    
    public TextPager(final IText text, final boolean onePage) {
        this.text = text;
        this.onePage = onePage;
    }
    
    public void showPage(final String pageStr, final String chapterPageStr, final String commandName, final CommandSource sender) {
        final List<String> lines = this.text.getLines();
        final List<String> chapters = this.text.getChapters();
        final Map<String, Integer> bookmarks = this.text.getBookmarks();
        if (pageStr == null || pageStr.isEmpty() || pageStr.matches("[0-9]+")) {
            if (!lines.isEmpty() && lines.get(0).startsWith("#")) {
                if (this.onePage) {
                    return;
                }
                sender.sendTl("infoChapter", new Object[0]);
                final StringBuilder sb = new StringBuilder();
                boolean first = true;
                for (final String string : chapters) {
                    if (!first) {
                        sb.append(", ");
                    }
                    first = false;
                    sb.append(string);
                }
                sender.sendMessage(sb.toString());
            }
            else {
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
                final int start = this.onePage ? 0 : ((page - 1) * 9);
                int end;
                for (end = 0; end < lines.size(); ++end) {
                    final String line = lines.get(end);
                    if (line.startsWith("#")) {
                        break;
                    }
                }
                final int pages = end / 9 + ((end % 9 > 0) ? 1 : 0);
                if (page > pages) {
                    sender.sendTl("infoUnknownChapter", new Object[0]);
                    return;
                }
                if (!this.onePage && commandName != null) {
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
                for (int i = start; i < end && i < start + (this.onePage ? 20 : 9); ++i) {
                    sender.sendMessage("§r" + lines.get(i));
                }
                if (!this.onePage && page < pages && commandName != null) {
                    sender.sendTl("readNextPage", commandName, page + 1);
                }
            }
        }
        else {
            int chapterpage = 0;
            if (chapterPageStr != null) {
                try {
                    chapterpage = Integer.parseInt(chapterPageStr) - 1;
                }
                catch (final NumberFormatException ex2) {}
                if (chapterpage < 0) {
                    chapterpage = 0;
                }
            }
            if (!bookmarks.containsKey(pageStr.toLowerCase(Locale.ENGLISH))) {
                sender.sendTl("infoUnknownChapter", new Object[0]);
                return;
            }
            int chapterend;
            int chapterstart;
            for (chapterstart = (chapterend = bookmarks.get(pageStr.toLowerCase(Locale.ENGLISH)) + 1); chapterend < lines.size(); ++chapterend) {
                final String line = lines.get(chapterend);
                if (line.length() > 0 && line.charAt(0) == '#') {
                    break;
                }
            }
            final int start2 = chapterstart + (this.onePage ? 0 : (chapterpage * 9));
            final int page2 = chapterpage + 1;
            final int pages2 = (chapterend - chapterstart) / 9 + (((chapterend - chapterstart) % 9 > 0) ? 1 : 0);
            if (!this.onePage && commandName != null) {
                final StringBuilder content2 = new StringBuilder();
                content2.append(I18n.capitalCase(commandName)).append(": ");
                content2.append(pageStr);
                sender.sendTl("infoChapterPages", content2, page2, pages2);
            }
            for (int j = start2; j < chapterend && j < start2 + (this.onePage ? 20 : 9); ++j) {
                sender.sendMessage("§r" + lines.get(j));
            }
            if (!this.onePage && page2 < pages2 && commandName != null) {
                sender.sendTl("readNextPage", commandName, pageStr + " " + (page2 + 1));
            }
        }
    }
}
