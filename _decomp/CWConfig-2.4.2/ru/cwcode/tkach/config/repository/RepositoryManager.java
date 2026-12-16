// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.repository;

import ru.cwcode.tkach.config.repository.yml.YmlRepository;

public interface RepositoryManager<RT extends Repository<?, ?>>
{
     <R extends RT> R getRepository(final Class<R> p0);
    
    boolean reload(final YmlRepository<?, ?> p0);
}
