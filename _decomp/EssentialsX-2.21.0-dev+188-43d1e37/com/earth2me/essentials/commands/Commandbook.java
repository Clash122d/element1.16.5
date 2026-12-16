// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.commands;

import com.earth2me.essentials.utils.EnumUtil;
import java.util.Collections;
import com.google.common.collect.Lists;
import java.util.List;
import org.bukkit.inventory.meta.WritableBookMeta;
import com.earth2me.essentials.utils.VersionUtil;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import net.ess3.api.IUser;
import com.earth2me.essentials.utils.FormatUtil;
import net.ess3.api.TranslatableException;
import org.bukkit.inventory.meta.BookMeta;
import com.earth2me.essentials.craftbukkit.Inventories;
import com.earth2me.essentials.User;
import org.bukkit.Server;
import org.bukkit.Material;

public class Commandbook extends EssentialsCommand
{
    private static final Material WRITABLE_BOOK;
    
    public Commandbook() {
        super("book");
    }
    
    public void run(final Server server, final User user, final String commandLabel, final String[] args) throws Exception {
        final ItemStack item = Inventories.getItemInMainHand(user.getBase());
        final String player = user.getName();
        if (item.getType() == Material.WRITTEN_BOOK) {
            final BookMeta bmeta = (BookMeta)item.getItemMeta();
            if (args.length > 1 && args[0].equalsIgnoreCase("author")) {
                if (!user.isAuthorized("essentials.book.author") || (!this.isAuthor(bmeta, player) && !user.isAuthorized("essentials.book.others"))) {
                    throw new TranslatableException("denyChangeAuthor", new Object[0]);
                }
                final String newAuthor = FormatUtil.formatString(user, "essentials.book.author", EssentialsCommand.getFinalArg(args, 1)).trim();
                bmeta.setAuthor(newAuthor);
                item.setItemMeta((ItemMeta)bmeta);
                user.sendTl("bookAuthorSet", newAuthor);
            }
            else if (args.length > 1 && args[0].equalsIgnoreCase("title")) {
                if (!user.isAuthorized("essentials.book.title") || (!this.isAuthor(bmeta, player) && !user.isAuthorized("essentials.book.others"))) {
                    throw new TranslatableException("denyChangeTitle", new Object[0]);
                }
                final String newTitle = FormatUtil.formatString(user, "essentials.book.title", EssentialsCommand.getFinalArg(args, 1)).trim();
                bmeta.setTitle(newTitle);
                item.setItemMeta((ItemMeta)bmeta);
                user.sendTl("bookTitleSet", newTitle);
            }
            else {
                if (!this.isAuthor(bmeta, player) && !user.isAuthorized("essentials.book.others")) {
                    throw new TranslatableException("denyBookEdit", new Object[0]);
                }
                final ItemStack newItem = new ItemStack(Commandbook.WRITABLE_BOOK, item.getAmount());
                if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_20_6_R01)) {
                    final WritableBookMeta wbmeta = (WritableBookMeta)newItem.getItemMeta();
                    wbmeta.setPages(bmeta.getPages());
                    newItem.setItemMeta((ItemMeta)wbmeta);
                }
                else {
                    newItem.setItemMeta((ItemMeta)bmeta);
                }
                Inventories.setItemInMainHand(user.getBase(), newItem);
                user.sendTl("editBookContents", new Object[0]);
            }
        }
        else {
            if (item.getType() != Commandbook.WRITABLE_BOOK) {
                throw new TranslatableException("holdBook", new Object[0]);
            }
            final BookMeta bmeta = (BookMeta)item.getItemMeta();
            if (!user.isAuthorized("essentials.book.author")) {
                bmeta.setAuthor(player);
            }
            final ItemStack newItem = new ItemStack(Material.WRITTEN_BOOK, item.getAmount());
            if (VersionUtil.getServerBukkitVersion().isHigherThanOrEqualTo(VersionUtil.v1_20_6_R01)) {
                final BookMeta real = (BookMeta)newItem.getItemMeta();
                real.setAuthor(bmeta.getAuthor());
                real.setTitle(bmeta.getTitle());
                real.setPages(bmeta.getPages());
                newItem.setItemMeta((ItemMeta)real);
            }
            else {
                newItem.setItemMeta((ItemMeta)bmeta);
            }
            Inventories.setItemInMainHand(user.getBase(), newItem);
            user.sendTl("bookLocked", new Object[0]);
        }
    }
    
    private boolean isAuthor(final BookMeta bmeta, final String player) {
        final String author = bmeta.getAuthor();
        return author != null && author.equalsIgnoreCase(player);
    }
    
    @Override
    protected List<String> getTabCompleteOptions(final Server server, final User user, final String commandLabel, final String[] args) {
        if (args.length == 1) {
            final List<String> options = Lists.newArrayList((Object[])new String[] { "sign", "unsign" });
            if (user.isAuthorized("essentials.book.author")) {
                options.add("author");
            }
            if (user.isAuthorized("essentials.book.title")) {
                options.add("title");
            }
            return options;
        }
        if (args.length == 2 && args[0].equalsIgnoreCase("author") && user.isAuthorized("essentials.book.author")) {
            final List<String> options = this.getPlayers(server, user);
            options.add("Herobrine");
            return options;
        }
        return Collections.emptyList();
    }
    
    static {
        WRITABLE_BOOK = EnumUtil.getMaterial("WRITABLE_BOOK", "BOOK_AND_QUILL");
    }
}
