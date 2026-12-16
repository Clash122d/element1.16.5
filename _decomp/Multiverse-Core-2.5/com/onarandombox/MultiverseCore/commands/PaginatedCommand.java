// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.commands;

import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.List;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import com.pneumaticraft.commandhandler.multiverse.Command;

public abstract class PaginatedCommand<T> extends Command
{
    private static final int DEFAULT_ITEMS_PER_PAGE = 9;
    protected int itemsPerPage;
    
    public PaginatedCommand(final JavaPlugin plugin) {
        super((Plugin)plugin);
        this.itemsPerPage = 9;
    }
    
    protected void setItemsPerPage(final int items) {
        this.itemsPerPage = items;
    }
    
    protected abstract List<T> getFilteredItems(final List<T> p0, final String p1);
    
    protected String stitchThisString(final List<String> list) {
        final StringBuilder builder = new StringBuilder();
        for (final String s : list) {
            builder.append(s);
            builder.append(' ');
        }
        return builder.toString();
    }
    
    protected void showPage(int page, final CommandSender sender, final List<T> cmds) {
        page = ((page <= 0) ? 1 : page);
        final int start = (page - 1) * this.itemsPerPage;
        for (int end = start + this.itemsPerPage, i = start; i < end; ++i) {
            if (i < cmds.size()) {
                sender.sendMessage(this.getItemText(cmds.get(i)));
            }
            else if (sender instanceof Player) {
                sender.sendMessage(" ");
            }
        }
    }
    
    protected abstract String getItemText(final T p0);
    
    protected FilterObject getPageAndFilter(final List<String> args) {
        int page = 1;
        String filter = "";
        if (args.size() == 0) {
            filter = "";
            page = 1;
        }
        else if (args.size() == 1) {
            try {
                page = Integer.parseInt(args.get(0));
            }
            catch (final NumberFormatException ex) {
                filter = args.get(0);
                page = 1;
            }
        }
        else if (args.size() == 2) {
            filter = args.get(0);
            try {
                page = Integer.parseInt(args.get(1));
            }
            catch (final NumberFormatException ex) {
                page = 1;
            }
        }
        return new FilterObject(page, filter);
    }
    
    protected class FilterObject
    {
        private Integer page;
        private String filter;
        
        public FilterObject(final Integer page, final String filter) {
            this.page = page;
            this.filter = filter;
        }
        
        public Integer getPage() {
            return this.page;
        }
        
        public void setPage(final int page) {
            this.page = page;
        }
        
        public String getFilter() {
            return this.filter;
        }
    }
}
