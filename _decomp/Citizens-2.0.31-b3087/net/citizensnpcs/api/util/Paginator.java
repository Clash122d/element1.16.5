// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.util;

import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;

public class Paginator
{
    private boolean console;
    private String header;
    private final List<String> lines;
    private String pageCommand;
    private boolean pageSwitcher;
    private static final int LINES_PER_PAGE = 9;
    
    public Paginator() {
        this.lines = new ArrayList<String>();
    }
    
    public Paginator(final Collection<String> lines) {
        (this.lines = new ArrayList<String>()).addAll(lines);
    }
    
    public Paginator(final int initialLinesOfText) {
        this.lines = new ArrayList<String>();
        for (int i = 0; i < initialLinesOfText; ++i) {
            this.lines.add("");
        }
    }
    
    public void addLine(final String line) {
        this.lines.add(line);
    }
    
    public Paginator console(final boolean console) {
        this.console = console;
        return this;
    }
    
    public Paginator enablePageSwitcher() {
        this.pageSwitcher = true;
        this.pageCommand = "page $page";
        return this;
    }
    
    public Paginator enablePageSwitcher(final String command) {
        this.pageSwitcher = true;
        this.pageCommand = command;
        return this;
    }
    
    public String getPageText(final int page) {
        final int linesPerPage = this.console ? 200 : 9;
        final int pages = (int)((Math.ceil(this.lines.size() / (double)linesPerPage) == 0.0) ? 1.0 : Math.ceil(this.lines.size() / (double)linesPerPage));
        if (page <= 0 || page > pages) {
            return null;
        }
        final int startIndex = linesPerPage * page - linesPerPage;
        int endIndex = page * linesPerPage;
        String pageDisplay = page + "/" + pages;
        if (this.pageSwitcher) {
            if (page > 1) {
                pageDisplay = "<click:run_command:" + this.pageCommand.replace("$page", "" + (page - 1)) + "><hover:show_text:Previous page><</hover></click> <white>" + pageDisplay;
            }
            if (pages > 1 && page != pages) {
                pageDisplay = pageDisplay + " <click:run_command:" + this.pageCommand.replace("$page", "" + (page + 1)) + "><hover:show_text:Next page>></hover></click><white>";
            }
        }
        String text = (this.header == null) ? "" : wrapHeader("[[" + this.header + " <white>" + pageDisplay);
        if (this.lines.size() < endIndex) {
            endIndex = this.lines.size();
        }
        for (final String line : this.lines.subList(startIndex, endIndex)) {
            text = text + "\n" + line;
        }
        return text;
    }
    
    public boolean hasPage(final int page) {
        final int linesPerPage = this.console ? 200 : 9;
        final int pages = (int)((Math.ceil(this.lines.size() / (double)linesPerPage) == 0.0) ? 1.0 : Math.ceil(this.lines.size() / (double)linesPerPage));
        return page > 0 && page <= pages;
    }
    
    public Paginator header(final String header) {
        this.header = header;
        return this;
    }
    
    public boolean sendPage(final CommandSender sender, final int page) {
        final String text = this.getPageText(page);
        if (text != null) {
            Messaging.send(sender, text);
            return true;
        }
        return false;
    }
    
    public static String wrapHeader(final Object string) {
        return "[[=====[ " + string.toString() + " [[]=====";
    }
}
