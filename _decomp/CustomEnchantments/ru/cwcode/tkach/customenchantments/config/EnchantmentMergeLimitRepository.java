// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.config;

import ru.cwcode.tkach.config.repository.RepositoryEntry;
import org.bukkit.enchantments.Enchantment;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.customenchantments.data.EnchantmentMergeLimit;
import ru.cwcode.tkach.config.repository.yml.YmlRepository;

@Config
public class EnchantmentMergeLimitRepository extends YmlRepository<String, EnchantmentMergeLimit>
{
    public EnchantmentMergeLimitRepository() {
        this.put((RepositoryEntry)new EnchantmentMergeLimit(Enchantment.DIG_SPEED.getKey().getKey(), 10));
        this.put((RepositoryEntry)new EnchantmentMergeLimit(Enchantment.DAMAGE_ALL.getKey().getKey(), 5));
    }
}
