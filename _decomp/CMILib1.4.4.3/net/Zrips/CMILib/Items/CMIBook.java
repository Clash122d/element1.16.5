// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Items;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import org.bukkit.inventory.meta.ItemMeta;
import net.Zrips.CMILib.Colors.CMIChatColor;
import java.util.Map;
import org.bukkit.inventory.meta.BookMeta;
import org.bukkit.Material;
import java.util.List;
import java.util.HashMap;
import org.bukkit.inventory.ItemStack;

public class CMIBook
{
    ItemStack item;
    HashMap<Integer, List<String>> content;
    
    public CMIBook() {
        this.content = new HashMap<Integer, List<String>>();
        this.item = new ItemStack(Material.WRITTEN_BOOK);
    }
    
    public ItemStack getItemStack() {
        if (!this.hasAuthor()) {
            this.setAuthor("None");
        }
        if (!this.hasTitle()) {
            this.setTitle("None");
        }
        final BookMeta bm = (BookMeta)this.item.getItemMeta();
        for (final Map.Entry<Integer, List<String>> oneP : this.content.entrySet()) {
            final StringBuilder page = new StringBuilder();
            for (final String one : oneP.getValue()) {
                page.append(CMIChatColor.translate(one) + " \n");
            }
            bm.addPage(new String[] { page.toString() });
        }
        this.item.setItemMeta((ItemMeta)bm);
        return this.item;
    }
    
    public boolean hasAuthor() {
        final BookMeta bm = (BookMeta)this.item.getItemMeta();
        return bm.hasAuthor();
    }
    
    public boolean hasTitle() {
        final BookMeta bm = (BookMeta)this.item.getItemMeta();
        return bm.hasTitle();
    }
    
    public CMIBook setTitle(final String text) {
        final BookMeta bm = (BookMeta)this.item.getItemMeta();
        bm.setTitle(text);
        this.item.setItemMeta((ItemMeta)bm);
        return this;
    }
    
    public CMIBook setAuthor(final String text) {
        final BookMeta bm = (BookMeta)this.item.getItemMeta();
        bm.setAuthor(text);
        this.item.setItemMeta((ItemMeta)bm);
        return this;
    }
    
    public CMIBook addNewPage() {
        final int page = this.content.size() + 1;
        final List<String> lines = new ArrayList<String>();
        this.content.put(page, lines);
        return this;
    }
    
    public CMIBook addLine(final String text) {
        int page = 1;
        List<String> lines = new ArrayList<String>();
        if (!this.content.isEmpty()) {
            page = this.content.size();
            lines = this.content.get(this.content.size());
        }
        if (lines.size() >= 14) {
            this.addNewPage();
            this.addLine(text);
            return this;
        }
        final ArrayList<String> t = new ArrayList<String>(lines);
        t.add(text);
        if (linesToString(t, true).length() > 300) {
            this.addNewPage();
            this.addLine(text);
            return this;
        }
        lines.add(text);
        this.content.put(page, lines);
        return this;
    }
    
    private static String linesToString(final List<String> lines, final boolean clean) {
        String page = "";
        for (final String one : lines) {
            if (clean) {
                page += one;
            }
            else {
                page = page + one + " \n";
            }
        }
        return page;
    }
}
