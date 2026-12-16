// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.jackson.yaml;

import ru.cwcode.tkach.config.base.Config;
import java.util.Iterator;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.lang.reflect.Field;
import java.lang.annotation.Annotation;
import ru.cwcode.tkach.config.annotation.Description;
import java.util.Arrays;
import java.util.Map;
import ru.cwcode.cwutils.collections.CollectionUtils;
import ru.cwcode.tkach.config.base.manager.ConfigCreator;
import ru.cwcode.tkach.config.base.manager.ConfigMapper;
import ru.cwcode.tkach.config.base.manager.ConfigPersister;
import ru.cwcode.tkach.config.base.manager.ConfigLoader;
import ru.cwcode.tkach.config.base.ConfigPlatform;
import ru.cwcode.tkach.config.jackson.JacksonConfigManager;

public class YmlConfigManager extends JacksonConfigManager<YmlConfig>
{
    public YmlConfigManager(final ConfigPlatform configPlatform, final ConfigLoader<YmlConfig> loader, final ConfigPersister<YmlConfig> persister, final ConfigMapper<YmlConfig> mapper, final ConfigCreator<YmlConfig> creator) {
        super(configPlatform, loader, persister, mapper, creator);
        persister.setPreprocessor(this.getConfigPreprocessor());
    }
    
    public YmlConfigManager(final ConfigPlatform configPlatform, final ConfigCreator<YmlConfig> creator) {
        this(configPlatform, new ConfigLoader<YmlConfig>(), new ConfigPersister<YmlConfig>(), new YmlConfigMapper(), creator);
    }
    
    public YmlConfigManager(final ConfigPlatform configPlatform) {
        super(configPlatform, new ConfigPersister(), new YmlConfigMapper());
        this.persister.setPreprocessor((ConfigPersister.Preprocessor<C>)this.getConfigPreprocessor());
    }
    
    private ConfigPersister.Preprocessor<YmlConfig> getConfigPreprocessor() {
        return new ConfigPersister.Preprocessor<YmlConfig>() {
            @Override
            public String preprocess(final YmlConfig config, String data) {
                final String[] header = config.header();
                if (header != null) {
                    data = CollectionUtils.toString((Object[])header, "#", "\n", false) + data;
                }
                for (Map.Entry<String, String[]> descriptionEntry : Arrays.stream(config.getClass().getDeclaredFields()).filter(x -> x.isAnnotationPresent(Description.class)).collect(Collectors.toMap((Function<? super Field, ?>)Field::getName, o -> o.getAnnotation(Description.class).value())).entrySet()) {
                    data = data.replaceFirst("(\n" + (String)descriptionEntry.getKey(), CollectionUtils.toString((Object[])descriptionEntry.getValue(), "\n#", "", false) + "$1");
                }
                return data;
            }
        };
    }
    
    @Override
    public YmlConfigMapper mapper() {
        return (YmlConfigMapper)super.mapper();
    }
}
