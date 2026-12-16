// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.config;

import ru.cwcode.tkach.config.repository.RepositoryEntry;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.comprador.data.Category;
import ru.cwcode.tkach.config.repository.yml.YmlRepository;

@Config
public class BuyerCategoriesRepository extends YmlRepository<String, Category>
{
    public BuyerCategoriesRepository() {
        this.put((RepositoryEntry)new Category());
    }
}
