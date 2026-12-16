// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.menu;

import org.by1337.bmenu.menu.MenuItemBuilder;
import org.by1337.blib.command.argument.Argument;
import org.by1337.blib.command.argument.ArgumentInteger;
import org.by1337.blib.command.argument.ArgumentMap;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.by1337.blib.command.CommandException;
import org.by1337.bmenu.menu.MenuItem;
import org.by1337.blib.chat.Placeholderable;
import org.by1337.bauction.util.common.NumberUtil;
import org.by1337.blib.chat.placeholder.Placeholder;
import org.by1337.bauction.Main;
import org.by1337.bmenu.menu.MenuLoader;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.Player;
import org.by1337.bmenu.menu.MenuSetting;
import org.by1337.bauction.db.kernel.SellItem;
import org.by1337.blib.command.Command;
import org.by1337.bauction.api.auc.ItemHolder;
import org.by1337.bmenu.menu.Menu;

public class SelectCountMenu extends Menu implements ItemHolder
{
    private int count;
    private static final Command<SelectCountMenu> SELECT_COUNT_MENU_COMMAND;
    private final Cache cache;
    private static boolean seenIllegalCash;
    private SellItem sellItem;
    
    public SelectCountMenu(final MenuSetting setting, final Player player, @Nullable final Menu previousMenu, final MenuLoader menuLoader) {
        super(setting, player, previousMenu, menuLoader);
        this.count = 1;
        if (setting.getCache() == null) {
            setting.setCache(this.cache = new Cache());
        }
        else {
            final Object cache2 = setting.getCache();
            if (cache2 instanceof final Cache cache0) {
                this.cache = cache0;
            }
            else {
                if (!SelectCountMenu.seenIllegalCash) {
                    Main.getMessage().error("Illegal cache type '%s'! Excepted %s", new Object[] { setting.getCache().getClass(), Cache.class });
                    SelectCountMenu.seenIllegalCash = true;
                }
                this.cache = new Cache();
            }
        }
        if (previousMenu != null && previousMenu.getLastClickedItem() != null) {
            final Object data = previousMenu.getLastClickedItem().getData();
            if (data instanceof final SellItem sellItem0) {
                this.registerPlaceholders((Placeholder)(this.sellItem = sellItem0));
                this.registerPlaceholder("{count}", () -> this.count);
                this.registerPlaceholder("{price_count}", () -> NumberUtil.format(this.sellItem.getPriceForOne() * this.count));
            }
        }
    }
    
    @Override
    public void open() {
        if (this.sellItem == null) {
            Main.getMessage().error("Failed to open SelectCountMenu! %s, %s", new Object[] { this.previousMenu, (this.previousMenu == null) ? null : this.previousMenu.getLastClickedItem() });
            return;
        }
        super.open();
    }
    
    @Override
    protected void generate() {
        this.customItems.clear();
        final MenuItem item = this.cache.getItem().build(this, this.sellItem.getItemStack(), new Placeholderable[0]);
        item.getItemStack().setAmount(this.count);
        this.customItems.add(item);
    }
    
    public int getCount() {
        return this.count;
    }
    
    public SellItem getSellItem() {
        return this.sellItem;
    }
    
    @Override
    protected boolean runCommand(final String[] cmd) throws CommandException {
        if (SelectCountMenu.SELECT_COUNT_MENU_COMMAND.getSubcommands().containsKey(cmd[0])) {
            SelectCountMenu.SELECT_COUNT_MENU_COMMAND.process((Object)this, cmd);
            return true;
        }
        return false;
    }
    
    @Override
    public ItemStack getItemStack() {
        if (this.sellItem == null) {
            return new ItemStack(Material.JIGSAW);
        }
        final ItemStack item = this.sellItem.getItemStack();
        item.setAmount(this.count);
        return item;
    }
    
    static {
        (SELECT_COUNT_MENU_COMMAND = new Command("root")).addSubCommand(new Command("[ADD]").argument((Argument)new ArgumentInteger("count")).executor((v, args) -> {
            final int x = (int)args.getOrThrow((Object)"count");
            v.count += x;
            if (v.count > v.sellItem.getAmount()) {
                v.count = v.sellItem.getAmount();
            }
            v.refresh();
        }));
        SelectCountMenu.SELECT_COUNT_MENU_COMMAND.addSubCommand(new Command("[REMOVE]").argument((Argument)new ArgumentInteger("count")).executor((v, args) -> {
            final int x = (int)args.getOrThrow((Object)"count");
            v.count -= x;
            if (v.count < 1) {
                v.count = 1;
            }
            v.refresh();
        }));
    }
    
    private class Cache
    {
        private MenuItemBuilder item;
        
        public MenuItemBuilder getItem() {
            if (this.item == null) {
                this.item = (MenuItemBuilder)SelectCountMenu.this.setting.getContext().getAs("item", (Class)MenuItemBuilder.class);
            }
            return this.item;
        }
    }
}
