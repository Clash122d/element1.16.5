// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.itembuilder;

import java.util.UUID;
import org.bukkit.OfflinePlayer;
import xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy.SkullCreator;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;

public class HeadBuilder extends ItemBuilder<HeadBuilder, SkullMeta>
{
    private HeadBuilder(final ItemStack stack, final SkullMeta meta) {
        super(stack, (ItemMeta)meta);
    }
    
    public HeadBuilder(final String base64) {
        super(SkullCreator.itemFromBase64(base64));
    }
    
    public HeadBuilder(final OfflinePlayer offlinePlayer) {
        super(SkullCreator.itemFromOfflinePlayer(offlinePlayer));
    }
    
    @Deprecated
    public HeadBuilder(final UUID uuid) {
        super(SkullCreator.itemFromUuid(uuid));
    }
    
    public HeadBuilder skin(final String base64) {
        return this.meta((SkullMeta)SkullCreator.itemWithBase64(this.build(), base64).getItemMeta());
    }
    
    public HeadBuilder skin(final UUID uuid) {
        return this.meta(SkullCreator.metaWithUuid(((ItemBuilder<B, ItemMeta>)this).meta(), uuid));
    }
    
    @Override
    protected HeadBuilder create(final ItemStack stack, final SkullMeta meta) {
        return new HeadBuilder(stack, meta);
    }
}
