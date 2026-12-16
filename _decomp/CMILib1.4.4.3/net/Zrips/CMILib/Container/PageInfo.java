// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import org.bukkit.Bukkit;
import net.Zrips.CMILib.RawMessages.RawMessageCommand;
import net.Zrips.CMILib.RawMessages.RawMessage;
import net.Zrips.CMILib.Messages.CMIMessages;
import net.Zrips.CMILib.Locale.LC;
import org.bukkit.entity.Player;
import net.Zrips.CMILib.commands.CommandsHandler;
import org.bukkit.command.CommandSender;

public class PageInfo
{
    private int totalEntries;
    private int totalPages;
    private int start;
    private int end;
    private int currentPage;
    private int currentEntry;
    private int perPage;
    private String customPrev;
    private String customNext;
    private String cmd;
    private String pagePref;
    
    public PageInfo(final int perPage, final int totalEntries, final int currentPage) {
        this.totalEntries = 0;
        this.totalPages = 0;
        this.start = 0;
        this.end = 0;
        this.currentPage = 0;
        this.currentEntry = 0;
        this.perPage = 6;
        this.customPrev = null;
        this.customNext = null;
        this.cmd = null;
        this.pagePref = null;
        this.perPage = perPage;
        this.totalEntries = totalEntries;
        this.currentPage = ((currentPage < 1) ? 1 : currentPage);
        this.calculate();
    }
    
    public int getPositionForOutput() {
        return this.currentEntry;
    }
    
    public int getPositionForOutput(final int place) {
        return this.start + place + 1;
    }
    
    private void calculate() {
        this.currentEntry = 0;
        this.start = (this.currentPage - 1) * this.perPage;
        this.end = this.start + this.perPage - 1;
        if (this.end + 1 > this.totalEntries) {
            this.end = this.totalEntries - 1;
        }
        this.totalPages = (int)Math.ceil(this.totalEntries / (double)this.perPage);
    }
    
    public boolean isInRange(final int place) {
        return place >= this.start && place <= this.end;
    }
    
    public boolean isEntryOk() {
        ++this.currentEntry;
        return this.currentEntry - 1 >= this.start && this.currentEntry - 1 <= this.end;
    }
    
    public boolean isContinue() {
        return !this.isEntryOk();
    }
    
    public boolean isContinueNoAdd() {
        return this.currentEntry - 1 >= this.start && this.currentEntry - 1 <= this.end;
    }
    
    public boolean isBreak() {
        return this.currentEntry - 1 > this.end;
    }
    
    public boolean isPageOk() {
        return this.isPageOk(this.currentPage);
    }
    
    public boolean isPageOk(final int page) {
        return this.totalPages >= page && page >= 1;
    }
    
    public int getStart() {
        return this.start;
    }
    
    public int getEnd() {
        return this.end;
    }
    
    public int getTotalPages() {
        return this.totalPages;
    }
    
    public void setTotalPages(final int totalPages) {
        this.totalPages = totalPages;
    }
    
    public int getCurrentPage() {
        return this.currentPage;
    }
    
    public int getTotalEntries() {
        return this.totalEntries;
    }
    
    public int getNextPageNumber() {
        return (this.getCurrentPage() + 1 > this.getTotalPages()) ? this.getTotalPages() : (this.getCurrentPage() + 1);
    }
    
    public int getPrevPageNumber() {
        return (this.getCurrentPage() - 1 < 1) ? 1 : (this.getCurrentPage() - 1);
    }
    
    public Boolean pageChange(final int page) {
        return null;
    }
    
    public PageInfo setCurrentPage(final int currentPage) {
        this.currentPage = currentPage;
        this.calculate();
        return this;
    }
    
    @Deprecated
    public void ShowPagination(final CommandSender sender, final String cmd) {
        this.ShowPagination(sender, cmd, null);
    }
    
    @Deprecated
    public void ShowPagination(final CMICommandSender sender, final String cmd) {
        this.ShowPagination(sender.getSender(), cmd, null);
    }
    
    @Deprecated
    public void ShowPagination(final CommandSender sender, final Object clas, final String pagePref) {
        this.ShowPagination(sender, CommandsHandler.getLabel() + " " + clas.getClass().getSimpleName(), pagePref);
    }
    
    @Deprecated
    public void ShowPagination(final CommandSender sender, final String cmd, final String pagePref) {
        this.autoPagination(sender, cmd, pagePref);
    }
    
    public void autoPagination(final CMICommandSender sender, final String cmd) {
        this.autoPagination(sender.getSender(), cmd, null);
    }
    
    public void autoPagination(final CMICommandSender sender, final String cmd, final String pagePref) {
        this.autoPagination(sender.getSender(), cmd, pagePref);
    }
    
    public void autoPagination(final CommandSender sender, final String cmd) {
        this.autoPagination(sender, cmd, null);
    }
    
    public void autoPagination(final CommandSender sender) {
        this.autoPagination(sender, null, null);
    }
    
    public void autoPagination(final CommandSender sender, String cmd, String pagePref) {
        if (cmd == null) {
            cmd = this.getPageChangeCommand();
        }
        if (cmd == null) {
            return;
        }
        if (this.getTotalPages() == 1) {
            return;
        }
        if (pagePref == null) {
            pagePref = this.getPageChangeCommandPref();
        }
        final String pagePrefix = (pagePref == null) ? "" : pagePref;
        final int nextPage = (this.getCurrentPage() < this.getTotalPages()) ? (this.getCurrentPage() + 1) : 1;
        final int prevpage = (this.getCurrentPage() > 1) ? (this.getCurrentPage() - 1) : this.getTotalPages();
        if (!(sender instanceof Player)) {
            CMIMessages.sendMessage(sender, LC.info_nextPageConsole, "[command]", cmd.replace("/", "") + " " + pagePrefix + nextPage);
            return;
        }
        final RawMessage rm = new RawMessage();
        final RawMessageCommand rmcb = new RawMessageCommand() {
            @Override
            public void run(final CommandSender sender) {
                if (PageInfo.this.pageChange(prevpage) != null) {
                    return;
                }
                final String originalCmd = this.getOriginalCommand();
                if (originalCmd != null) {
                    Bukkit.dispatchCommand(sender, originalCmd);
                }
            }
        };
        rmcb.setOriginalCommand(cmd.replace("/", "") + " " + pagePrefix + prevpage);
        final String prevText = (this.getCustomPrev() == null) ? ((this.getCurrentPage() > 1) ? LC.info_prevPage : LC.info_prevPageOff).getLocale(new Object[0]) : ((this.getCurrentPage() > 1) ? LC.info_prevCustomPage : LC.info_prevCustomPageOff).getLocale("[value]", this.getCustomPrev());
        rm.addText(prevText).addHover((this.getCurrentPage() > 1) ? LC.info_prevPageHover.getLocale(new Object[0]) : LC.info_lastPageHover.getLocale(new Object[0])).addCommand(rmcb.getCommand());
        rm.addText(LC.info_pageCount.getLocale("[current]", this.getCurrentPage(), "[total]", this.getTotalPages())).addHover(LC.info_pageCountHover.getLocale("[totalEntries]", this.getTotalEntries()));
        final RawMessageCommand rmcf = new RawMessageCommand() {
            @Override
            public void run(final CommandSender sender) {
                if (PageInfo.this.pageChange(nextPage) != null) {
                    return;
                }
                final String originalCmd = this.getOriginalCommand();
                if (originalCmd != null) {
                    Bukkit.dispatchCommand(sender, originalCmd);
                }
            }
        };
        rmcf.setOriginalCommand(cmd.replace("/", "") + " " + pagePrefix + nextPage);
        final String nextText = (this.getCustomNext() == null) ? ((this.getTotalPages() > this.getCurrentPage()) ? LC.info_nextPage : LC.info_nextPageOff).getLocale(new Object[0]) : ((this.getTotalPages() > this.getCurrentPage()) ? LC.info_nextCustomPage : LC.info_nextCustomPageOff).getLocale("[value]", this.getCustomNext());
        rm.addText(nextText).addHover((this.getTotalPages() > this.getCurrentPage()) ? LC.info_nextPageHover.getLocale(new Object[0]) : LC.info_firstPageHover.getLocale(new Object[0])).addCommand(rmcf.getCommand());
        if (this.getTotalPages() != 0) {
            rm.show(sender);
        }
    }
    
    public String getCustomPrev() {
        return this.customPrev;
    }
    
    public void setCustomPrev(final String CustomPrev) {
        this.customPrev = CustomPrev;
    }
    
    public String getCustomNext() {
        return this.customNext;
    }
    
    public void setCustomNext(final String CustomNext) {
        this.customNext = CustomNext;
    }
    
    public String getPageChangeCommand() {
        return this.cmd;
    }
    
    public void setPageChangeCommand(final String cmd) {
        this.cmd = cmd;
    }
    
    public String getPageChangeCommandPref() {
        return this.pagePref;
    }
    
    public void setPageChangeCommandPref(final String pagePref) {
        this.pagePref = pagePref;
    }
    
    public void setTotalEntries(final int totalEntries) {
        this.totalEntries = totalEntries;
        this.calculate();
    }
}
