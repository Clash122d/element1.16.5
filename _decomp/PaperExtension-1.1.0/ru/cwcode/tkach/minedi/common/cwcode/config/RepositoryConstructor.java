// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.common.cwcode.config;

import ru.cwcode.tkach.config.repository.Repository;
import ru.cwcode.tkach.minedi.DiApplication;
import ru.cwcode.tkach.minedi.data.BeanData;
import ru.cwcode.tkach.config.repository.RepositoryManager;
import ru.cwcode.tkach.minedi.constructor.BeanConstructor;

public class RepositoryConstructor implements BeanConstructor
{
    final RepositoryManager repositoryManager;
    
    public RepositoryConstructor(final RepositoryManager repositoryManager) {
        this.repositoryManager = repositoryManager;
    }
    
    @Override
    public <T> T construct(final Class<T> clazz, final BeanData data, final DiApplication application) {
        if (!Repository.class.isAssignableFrom(clazz)) {
            return null;
        }
        return (T)this.repositoryManager.getRepository((Class)clazz);
    }
}
