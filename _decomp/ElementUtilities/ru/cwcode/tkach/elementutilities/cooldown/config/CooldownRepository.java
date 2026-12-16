// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.cooldown.config;

import ru.cwcode.tkach.elementutilities.cooldown.data.TagCooldown;
import ru.cwcode.tkach.elementutilities.cooldown.data.PdcCooldown;
import ru.cwcode.tkach.elementutilities.cooldown.data.MaterialCooldown;
import ru.cwcode.tkach.config.repository.RepositoryEntry;
import ru.cwcode.tkach.elementutilities.cooldown.data.ItemStackCooldown;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.elementutilities.cooldown.data.Cooldown;
import ru.cwcode.tkach.config.repository.yml.YmlRepository;

@Config
public class CooldownRepository extends YmlRepository<String, Cooldown>
{
    public CooldownRepository() {
        this.put((RepositoryEntry)new ItemStackCooldown());
        this.put((RepositoryEntry)new MaterialCooldown());
        this.put((RepositoryEntry)new PdcCooldown());
        this.put((RepositoryEntry)new TagCooldown());
    }
}
