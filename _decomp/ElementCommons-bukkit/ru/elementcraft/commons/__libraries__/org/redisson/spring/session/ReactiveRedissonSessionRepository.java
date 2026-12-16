// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.session;

import org.springframework.session.Session;
import ru.elementcraft.commons.__libraries__.reactor.core.publisher.Mono;
import org.springframework.context.ApplicationEventPublisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import org.springframework.session.ReactiveSessionRepository;

@Deprecated
public class ReactiveRedissonSessionRepository implements ReactiveSessionRepository<RedissonSessionRepository.RedissonSession>
{
    private final RedissonSessionRepository repository;
    
    public ReactiveRedissonSessionRepository(final RedissonClient redissonClient, final ApplicationEventPublisher eventPublisher, final String keyPrefix) {
        this.repository = new RedissonSessionRepository(redissonClient, eventPublisher, keyPrefix);
    }
    
    public void setDefaultMaxInactiveInterval(final int defaultMaxInactiveInterval) {
        this.repository.setDefaultMaxInactiveInterval(defaultMaxInactiveInterval);
    }
    
    public Mono<RedissonSessionRepository.RedissonSession> createSession() {
        return Mono.fromCallable(() -> this.repository.createSession());
    }
    
    public Mono<Void> save(final RedissonSessionRepository.RedissonSession session) {
        return Mono.empty();
    }
    
    public Mono<RedissonSessionRepository.RedissonSession> findById(final String id) {
        return Mono.fromCallable(() -> this.repository.findById(id));
    }
    
    public Mono<Void> deleteById(final String id) {
        return Mono.fromRunnable(() -> this.repository.deleteById(id));
    }
}
