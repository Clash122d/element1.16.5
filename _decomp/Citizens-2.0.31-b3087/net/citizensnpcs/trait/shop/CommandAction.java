// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.shop;

import org.bukkit.entity.HumanEntity;
import net.citizensnpcs.api.gui.CitizensInventoryClickEvent;
import org.bukkit.ChatColor;
import net.citizensnpcs.api.gui.InputMenus;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import net.citizensnpcs.api.gui.MenuContext;
import java.util.function.Consumer;
import net.citizensnpcs.api.gui.Menu;
import net.citizensnpcs.api.gui.InventoryMenuPage;
import java.util.Iterator;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.util.Util;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.persistence.Persist;
import java.util.List;

public class CommandAction extends NPCShopAction
{
    @Persist
    public List<String> commands;
    @Persist
    public boolean op;
    @Persist
    public boolean server;
    
    public CommandAction() {
        this.commands = Lists.newArrayList();
        this.op = false;
        this.server = false;
    }
    
    public CommandAction(final List<String> commands) {
        this.commands = Lists.newArrayList();
        this.op = false;
        this.server = false;
        this.commands = commands;
    }
    
    @Override
    public String describe() {
        String description = this.commands.size() + " command";
        for (int i = 0; i < this.commands.size(); ++i) {
            description = description + "\n" + this.commands.get(i);
            if (i == 3) {
                description += "...";
                break;
            }
        }
        return description;
    }
    
    @Override
    public int getMaxRepeats(final Entity entity) {
        return -1;
    }
    
    @Override
    public Transaction grant(final Entity entity, final int repeats) {
        if (!(entity instanceof Player)) {
            return Transaction.fail();
        }
        final Player player = (Player)entity;
        return Transaction.create(() -> true, () -> {
            for (int i = 0; i < repeats; ++i) {
                this.commands.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final String command = iterator.next();
                    Util.runCommand(null, player, command, this.op, !this.server);
                }
            }
        }, () -> {});
    }
    
    @Override
    public Transaction take(final Entity entity, final int repeats) {
        if (!(entity instanceof Player)) {
            return Transaction.fail();
        }
        final Player player = (Player)entity;
        return Transaction.create(() -> true, () -> {
            for (int i = 0; i < repeats; ++i) {
                this.commands.iterator();
                final Iterator iterator;
                while (iterator.hasNext()) {
                    final String command = iterator.next();
                    Util.runCommand(null, player, command, this.op, !this.server);
                }
            }
        }, () -> {});
    }
    
    @Menu(title = "Command editor", dimensions = { 4, 9 })
    public static class CommandActionEditor extends InventoryMenuPage
    {
        private CommandAction base;
        private Consumer<NPCShopAction> callback;
        
        public CommandActionEditor() {
        }
        
        public CommandActionEditor(final CommandAction base, final Consumer<NPCShopAction> callback) {
            this.base = base;
            this.callback = callback;
        }
        
        @Override
        public void initialise(final MenuContext ctx) {
            for (int i = 0; i < 27; ++i) {
                final int idx = i;
                ctx.getSlot(i).clear();
                if (i < this.base.commands.size()) {
                    ctx.getSlot(i).setItemStack(new ItemStack(Material.FEATHER), "<f>Set command", "Right click to remove\nCurrently: " + this.base.commands.get(i));
                }
                ctx.getSlot(i).setClickHandler(event -> {
                    if (event.isRightClick()) {
                        event.setCancelled(true);
                        if (idx < this.base.commands.size()) {
                            this.base.commands.remove(idx);
                            ctx.getSlot(idx).setItemStack(null);
                        }
                        return;
                    }
                    else {
                        ctx.getMenu().transition(InputMenus.stringSetter(() -> (idx < this.base.commands.size()) ? this.base.commands.get(idx) : "", res -> {
                            if (res == null) {
                                if (idx < this.base.commands.size()) {
                                    this.base.commands.remove(idx);
                                }
                            }
                            else if (idx < this.base.commands.size()) {
                                this.base.commands.set(idx, res);
                            }
                            else {
                                this.base.commands.add(res);
                            }
                        }));
                        return;
                    }
                });
            }
            ctx.getSlot(30).setItemStack(new ItemStack(Util.getFallbackMaterial("COMMAND_BLOCK", "COMMAND")), "Run commands as server", this.base.server ? (ChatColor.GREEN + "On") : (ChatColor.RED + "OFF"));
            ctx.getSlot(30).addClickHandler(InputMenus.toggler(res -> this.base.server = res, this.base.server));
            ctx.getSlot(31).setItemStack(new ItemStack(Util.getFallbackMaterial("COMPARATOR", "REDSTONE_COMPARATOR")), "Run commands as op", this.base.op ? (ChatColor.GREEN + "On") : (ChatColor.RED + "OFF"));
            ctx.getSlot(31).addClickHandler(InputMenus.clickToggle(res -> {
                this.base.op = res;
                String s;
                if (res) {
                    s = ChatColor.GREEN + "On";
                }
                else {
                    s = ChatColor.RED + "Off";
                }
                return s;
            }, this.base.server));
        }
        
        @Override
        public void onClose(final HumanEntity player) {
            this.callback.accept(this.base.commands.isEmpty() ? null : this.base);
        }
    }
    
    public static class CommandActionGUI implements GUI
    {
        @Override
        public InventoryMenuPage createEditor(final NPCShopAction previous, final Consumer<NPCShopAction> callback) {
            return new CommandActionEditor((previous == null) ? new CommandAction() : ((CommandAction)previous), callback);
        }
        
        @Override
        public ItemStack createMenuItem(final NPCShopAction previous) {
            String description = null;
            if (previous != null) {
                final CommandAction old = (CommandAction)previous;
                description = old.describe();
            }
            return Util.createItem(Util.getFallbackMaterial("COMMAND_BLOCK", "COMMAND"), "Command", description);
        }
        
        @Override
        public boolean manages(final NPCShopAction action) {
            return action instanceof CommandAction;
        }
    }
}
