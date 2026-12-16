// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.repository.yml;

import ru.cwcode.tkach.config.repository.Repository;
import ru.cwcode.tkach.config.repository.RepositoryOptions;
import org.jetbrains.annotations.NotNull;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;
import java.util.Optional;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfigManager;
import ru.cwcode.tkach.config.repository.RepositoryManager;

public class YmlRepositoryManager implements RepositoryManager<YmlRepository<?, ?>>
{
    YmlConfigManager ymlConfigManager;
    
    public YmlRepositoryManager(final YmlConfigManager ymlConfigManager) {
        this.ymlConfigManager = ymlConfigManager;
    }
    
    @Override
    public <R extends YmlRepository<?, ?>> R getRepository(final Class<R> repositoryClass) {
        return this.load(repositoryClass, false);
    }
    
    @Override
    public boolean reload(final YmlRepository<?, ?> repository) {
        this.load(repository.getClass(), true);
        return true;
    }
    
    @NotNull
    public <R extends YmlRepository<?, ?>> R load(final Class<R> repositoryClass, final boolean force) {
        final String name = extractRepositoryName(repositoryClass);
        if (!force) {
            final Optional<YmlConfig> config = this.ymlConfigManager.findConfig(name);
            if (config.isPresent() && repositoryClass.isInstance(config.get())) {
                return repositoryClass.cast(config.get());
            }
        }
        return this.ymlConfigManager.load(name, repositoryClass);
    }
    
    @NotNull
    private static <R extends YmlRepository<?, ?>> String extractRepositoryName(final Class<R> repositoryClass) {
        String name = repositoryClass.getSimpleName();
        final RepositoryOptions options = repositoryClass.getAnnotation(RepositoryOptions.class);
        if (options != null && !options.name().isEmpty()) {
            name = options.name();
        }
        return name;
    }
}
