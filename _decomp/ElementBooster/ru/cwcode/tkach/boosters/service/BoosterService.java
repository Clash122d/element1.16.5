// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.boosters.service;

import java.util.Collection;
import java.util.Set;
import ru.cwcode.tkach.boosters.data.BoosterData;
import java.util.Optional;
import ru.cwcode.tkach.boosters.config.BoosterRepository;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class BoosterService
{
    BoosterRepository boosterRepository;
    
    public Optional<BoosterData> getBooster(final String key) {
        return this.boosterRepository.get((Object)key);
    }
    
    public Set<String> boosterKeys() {
        return this.boosterRepository.keys();
    }
    
    public Collection<BoosterData> boosterList() {
        return this.boosterRepository.list();
    }
}
