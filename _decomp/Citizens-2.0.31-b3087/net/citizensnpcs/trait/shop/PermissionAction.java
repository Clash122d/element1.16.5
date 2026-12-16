// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.shop;

import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.gui.CitizensInventoryClickEvent;
import org.bukkit.entity.HumanEntity;
import net.citizensnpcs.api.gui.InputMenus;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import net.citizensnpcs.api.gui.MenuContext;
import java.util.function.Consumer;
import net.citizensnpcs.api.gui.Menu;
import net.citizensnpcs.api.gui.InventoryMenuPage;
import java.util.Iterator;
import org.bukkit.OfflinePlayer;
import net.citizensnpcs.api.util.Placeholders;
import org.bukkit.Bukkit;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.entity.Player;
import org.bukkit.entity.Entity;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.persistence.Persist;
import java.util.List;

public class PermissionAction extends NPCShopAction
{
    @Persist
    public List<String> permissions;
    
    public PermissionAction() {
        this.permissions = Lists.newArrayList();
    }
    
    public PermissionAction(final List<String> permissions) {
        this.permissions = Lists.newArrayList();
        this.permissions = permissions;
    }
    
    @Override
    public String describe() {
        String description = this.permissions.size() + " permissions";
        for (int i = 0; i < this.permissions.size(); ++i) {
            description = description + "\n" + this.permissions.get(i);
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
        final Permission perm = (Permission)Bukkit.getServicesManager().getRegistration((Class)Permission.class).getProvider();
        return Transaction.create(() -> true, () -> {
            this.permissions.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final String permission = iterator.next();
                perm.playerAdd((String)null, (OfflinePlayer)player, Placeholders.replace(permission, (OfflinePlayer)player));
            }
        }, () -> {
            this.permissions.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final String permission2 = iterator2.next();
                perm.playerRemove((String)null, (OfflinePlayer)player, Placeholders.replace(permission2, (OfflinePlayer)player));
            }
        });
    }
    
    @Override
    public Transaction take(final Entity entity, final int repeats) {
        if (!(entity instanceof Player)) {
            return Transaction.fail();
        }
        final Player player = (Player)entity;
        final Permission perm = (Permission)Bukkit.getServicesManager().getRegistration((Class)Permission.class).getProvider();
        return Transaction.create(() -> {
            this.permissions.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final String permission = iterator.next();
                if (!perm.playerHas(player, Placeholders.replace(permission, (OfflinePlayer)player))) {
                    return Boolean.valueOf(false);
                }
            }
            return Boolean.valueOf(true);
        }, () -> {
            this.permissions.iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final String permission2 = iterator2.next();
                perm.playerRemove((String)null, (OfflinePlayer)player, Placeholders.replace(permission2, (OfflinePlayer)player));
            }
        }, () -> {
            this.permissions.iterator();
            final Iterator iterator3;
            while (iterator3.hasNext()) {
                final String permission3 = iterator3.next();
                perm.playerAdd((String)null, (OfflinePlayer)player, Placeholders.replace(permission3, (OfflinePlayer)player));
            }
        });
    }
    
    @Menu(title = "Permissions editor", dimensions = { 3, 9 })
    public static class PermissionActionEditor extends InventoryMenuPage
    {
        private PermissionAction base;
        private Consumer<NPCShopAction> callback;
        
        public PermissionActionEditor() {
        }
        
        public PermissionActionEditor(final PermissionAction base, final Consumer<NPCShopAction> callback) {
            this.base = base;
            this.callback = callback;
        }
        
        @Override
        public void initialise(final MenuContext ctx) {
            for (int i = 0; i < 27; ++i) {
                final int idx = i;
                ctx.getSlot(i).clear();
                if (i < this.base.permissions.size()) {
                    ctx.getSlot(i).setItemStack(new ItemStack(Material.FEATHER), "<f>Set permission", "Right click to remove\nCurrently: " + this.base.permissions.get(i));
                }
                ctx.getSlot(i).setClickHandler(event -> {
                    if (event.isRightClick()) {
                        event.setCancelled(true);
                        if (idx < this.base.permissions.size()) {
                            this.base.permissions.remove(idx);
                            ctx.getSlot(idx).setItemStack(null);
                        }
                        return;
                    }
                    else {
                        ctx.getMenu().transition(InputMenus.stringSetter(() -> (idx < this.base.permissions.size()) ? this.base.permissions.get(idx) : "", res -> {
                            if (res == null) {
                                if (idx < this.base.permissions.size()) {
                                    this.base.permissions.remove(idx);
                                }
                            }
                            else if (idx < this.base.permissions.size()) {
                                this.base.permissions.set(idx, res);
                            }
                            else {
                                this.base.permissions.add(res);
                            }
                        }));
                        return;
                    }
                });
            }
        }
        
        @Override
        public void onClose(final HumanEntity player) {
            this.callback.accept(this.base.permissions.isEmpty() ? null : this.base);
        }
    }
    
    public static class PermissionActionGUI implements GUI
    {
        private Boolean supported;
        
        @Override
        public InventoryMenuPage createEditor(final NPCShopAction previous, final Consumer<NPCShopAction> callback) {
            return new PermissionActionEditor((previous == null) ? new PermissionAction() : ((PermissionAction)previous), callback);
        }
        
        @Override
        public ItemStack createMenuItem(final NPCShopAction previous) {
            if (this.supported == null) {
                try {
                    this.supported = (Bukkit.getServicesManager().getRegistration((Class)Permission.class).getProvider() != null);
                }
                catch (final Throwable t) {
                    this.supported = false;
                }
            }
            if (!this.supported) {
                return null;
            }
            String description = null;
            if (previous != null) {
                final PermissionAction old = (PermissionAction)previous;
                description = old.describe();
            }
            return Util.createItem(Material.PAPER, "Permission", description);
        }
        
        @Override
        public boolean manages(final NPCShopAction action) {
            return action instanceof PermissionAction;
        }
    }
}
