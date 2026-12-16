// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.session.config;

import java.util.Map;
import org.springframework.core.annotation.AnnotationAttributes;
import org.springframework.core.type.AnnotationMetadata;
import org.springframework.context.annotation.Bean;
import ru.elementcraft.commons.__libraries__.org.redisson.spring.session.RedissonSessionRepository;
import org.springframework.context.ApplicationEventPublisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ImportAware;
import org.springframework.session.config.annotation.web.http.SpringHttpSessionConfiguration;

@Configuration
@Deprecated
public class RedissonHttpSessionConfiguration extends SpringHttpSessionConfiguration implements ImportAware
{
    private Integer maxInactiveIntervalInSeconds;
    private String keyPrefix;
    
    @Bean
    public RedissonSessionRepository sessionRepository(final RedissonClient redissonClient, final ApplicationEventPublisher eventPublisher) {
        final RedissonSessionRepository repository = new RedissonSessionRepository(redissonClient, eventPublisher, this.keyPrefix);
        repository.setDefaultMaxInactiveInterval(this.maxInactiveIntervalInSeconds);
        return repository;
    }
    
    public void setMaxInactiveIntervalInSeconds(final Integer maxInactiveIntervalInSeconds) {
        this.maxInactiveIntervalInSeconds = maxInactiveIntervalInSeconds;
    }
    
    public void setKeyPrefix(final String keyPrefix) {
        this.keyPrefix = keyPrefix;
    }
    
    public void setImportMetadata(final AnnotationMetadata importMetadata) {
        final Map<String, Object> map = importMetadata.getAnnotationAttributes(EnableRedissonHttpSession.class.getName());
        final AnnotationAttributes attrs = AnnotationAttributes.fromMap((Map)map);
        this.keyPrefix = attrs.getString("keyPrefix");
        this.maxInactiveIntervalInSeconds = (Integer)attrs.getNumber("maxInactiveIntervalInSeconds");
    }
}
