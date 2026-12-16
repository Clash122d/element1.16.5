// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.config;

import ru.cwcode.tkach.minedi.annotation.EventListener;
import java.util.function.Consumer;
import ru.cwcode.tkach.minedi.processing.event.BeanConstructedEvent;
import ru.cwcode.tkach.customitems.data.items.CustomFurnaceItem;
import ru.cwcode.tkach.customitems.data.items.UnbreakableAnvilBlock;
import ru.cwcode.tkach.customitems.data.items.MendingItem;
import ru.cwcode.tkach.customitems.data.items.SpawnerBreakerTNT;
import ru.cwcode.tkach.customitems.data.items.SchematicItem;
import ru.cwcode.tkach.customitems.data.items.PotionEffectItem;
import ru.cwcode.tkach.customitems.data.items.CustomTNT;
import ru.cwcode.tkach.customitems.data.items.ChronosItem;
import ru.cwcode.tkach.config.repository.RepositoryEntry;
import ru.cwcode.tkach.customitems.data.items.AntimageItem;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.customitems.data.items.CustomItem;
import ru.cwcode.tkach.config.repository.yml.YmlRepository;

@Config
public class CustomItemRepository extends YmlRepository<String, CustomItem>
{
    public CustomItemRepository() {
        this.put((RepositoryEntry)new AntimageItem());
        this.put((RepositoryEntry)new ChronosItem());
        this.put((RepositoryEntry)new CustomTNT());
        this.put((RepositoryEntry)new PotionEffectItem());
        this.put((RepositoryEntry)new SchematicItem("trap.schem"));
        this.put((RepositoryEntry)new SpawnerBreakerTNT());
        this.put((RepositoryEntry)new MendingItem());
        this.put((RepositoryEntry)new UnbreakableAnvilBlock());
        this.put((RepositoryEntry)new CustomFurnaceItem());
    }
    
    @EventListener
    private void onBeanConstructedEvent(final BeanConstructedEvent event) {
        CustomItem.unregisterEventHandlers();
        this.list().forEach(CustomItem::registerEventHandlers);
    }
}
