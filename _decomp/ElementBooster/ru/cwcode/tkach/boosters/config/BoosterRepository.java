// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.boosters.config;

import ru.cwcode.tkach.minedi.annotation.EventListener;
import java.util.function.Consumer;
import ru.cwcode.tkach.minedi.processing.event.BeanConstructedEvent;
import ru.cwcode.tkach.boosters.data.MoneyBooster;
import ru.cwcode.tkach.boosters.data.FarmerBooster;
import ru.cwcode.tkach.boosters.data.ExperienceBooster;
import ru.cwcode.tkach.config.repository.RepositoryEntry;
import ru.cwcode.tkach.boosters.data.CompradorBooster;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.boosters.data.BoosterData;
import ru.cwcode.tkach.config.repository.yml.YmlRepository;

@Config
public class BoosterRepository extends YmlRepository<String, BoosterData>
{
    public BoosterRepository() {
        this.put((RepositoryEntry)new CompradorBooster());
        this.put((RepositoryEntry)new ExperienceBooster());
        this.put((RepositoryEntry)new FarmerBooster());
        this.put((RepositoryEntry)new MoneyBooster());
    }
    
    @EventListener
    private void beanConstructedEvent(final BeanConstructedEvent event) {
        BoosterData.unregisterEventHandlers();
        this.list().forEach(BoosterData::registerEventHandlers);
    }
}
