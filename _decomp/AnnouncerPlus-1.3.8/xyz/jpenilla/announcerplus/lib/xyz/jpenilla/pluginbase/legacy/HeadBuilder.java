// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy;

import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.OfflinePlayer;
import java.util.UUID;

@Deprecated
public class HeadBuilder extends ItemBuilder
{
    public HeadBuilder(final String base64) {
        super(SkullCreator.itemFromBase64(base64));
    }
    
    @Deprecated
    public HeadBuilder(final UUID uuid) {
        super(SkullCreator.itemFromUuid(uuid));
    }
    
    public HeadBuilder(final OfflinePlayer offlinePlayer) {
        super(SkullCreator.itemFromOfflinePlayer(offlinePlayer));
    }
    
    public HeadBuilder setSkin(final String base64) {
        this.setMeta(SkullCreator.itemWithBase64(this.build(), base64).getItemMeta());
        return this;
    }
    
    public HeadBuilder setSkin(final UUID uuid) {
        this.setMeta((ItemMeta)SkullCreator.metaWithUuid(this.getMeta(), uuid));
        return this;
    }
}
