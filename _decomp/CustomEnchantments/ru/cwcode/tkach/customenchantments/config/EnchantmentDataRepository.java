// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.config;

import ru.cwcode.tkach.config.repository.RepositoryEntry;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.customenchantments.enchantments.EnchantmentData;
import ru.cwcode.tkach.config.repository.yml.YmlRepository;

@Config
public class EnchantmentDataRepository extends YmlRepository<String, EnchantmentData>
{
    public EnchantmentDataRepository() {
        this.put((RepositoryEntry)new EnchantmentData("drill"));
        this.put((RepositoryEntry)new EnchantmentData("autosmelt"));
        this.put((RepositoryEntry)new EnchantmentData("magnetize"));
    }
}
