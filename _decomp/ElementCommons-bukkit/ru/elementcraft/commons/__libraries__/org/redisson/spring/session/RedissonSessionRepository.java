// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.session;

import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchResult;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RBatch;
import ru.elementcraft.commons.__libraries__.org.redisson.api.BatchOptions;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RTopic;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RSet;
import java.util.HashMap;
import java.util.Collections;
import org.springframework.expression.Expression;
import org.springframework.session.events.SessionExpiredEvent;
import org.springframework.session.events.SessionDeletedEvent;
import org.springframework.context.ApplicationEvent;
import org.springframework.session.Session;
import org.springframework.session.events.SessionCreatedEvent;
import java.util.Iterator;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RMap;
import java.time.Duration;
import java.time.Instant;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.redisson.codec.CompositeCodec;
import org.springframework.session.MapSession;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.StringCodec;
import org.springframework.util.StringUtils;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RPatternTopic;
import org.springframework.context.ApplicationEventPublisher;
import ru.elementcraft.commons.__libraries__.org.redisson.api.RedissonClient;
import org.springframework.expression.spel.standard.SpelExpressionParser;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.redisson.api.listener.PatternMessageListener;
import org.springframework.session.FindByIndexNameSessionRepository;

@Deprecated
public class RedissonSessionRepository implements FindByIndexNameSessionRepository<RedissonSession>, PatternMessageListener<String>
{
    static final String SESSION_ATTR_PREFIX = "session-attr:";
    private static final Logger log;
    private static final String SPRING_SECURITY_CONTEXT = "SPRING_SECURITY_CONTEXT";
    private static final SpelExpressionParser SPEL_PARSER;
    private RedissonClient redisson;
    private ApplicationEventPublisher eventPublisher;
    private RPatternTopic deletedTopic;
    private RPatternTopic expiredTopic;
    private RPatternTopic createdTopic;
    private String keyPrefix;
    private Integer defaultMaxInactiveInterval;
    
    public RedissonSessionRepository(final RedissonClient redissonClient, final ApplicationEventPublisher eventPublisher, final String keyPrefix) {
        this.keyPrefix = "spring:session:";
        this.redisson = redissonClient;
        this.eventPublisher = eventPublisher;
        if (StringUtils.hasText(keyPrefix)) {
            this.keyPrefix = keyPrefix;
        }
        this.deletedTopic = this.redisson.getPatternTopic("__keyevent@*:del", StringCodec.INSTANCE);
        this.expiredTopic = this.redisson.getPatternTopic("__keyevent@*:expired", StringCodec.INSTANCE);
        this.createdTopic = this.redisson.getPatternTopic(this.getEventsChannelPrefix() + "*", StringCodec.INSTANCE);
        this.deletedTopic.addListener(String.class, this);
        this.expiredTopic.addListener(String.class, this);
        this.createdTopic.addListener(String.class, this);
    }
    
    public RedissonSessionRepository(final RedissonClient redissonClient, final ApplicationEventPublisher eventPublisher) {
        this(redissonClient, eventPublisher, null);
    }
    
    private MapSession loadSession(final String sessionId) {
        final RMap<String, Object> map = this.redisson.getMap(this.keyPrefix + sessionId, new CompositeCodec(StringCodec.INSTANCE, this.redisson.getConfig().getCodec()));
        final Set<Map.Entry<String, Object>> entrySet = map.readAllEntrySet();
        if (entrySet.isEmpty()) {
            return null;
        }
        final MapSession delegate = new MapSession(sessionId);
        for (final Map.Entry<String, Object> entry : entrySet) {
            if ("session:creationTime".equals(entry.getKey())) {
                delegate.setCreationTime(Instant.ofEpochMilli(entry.getValue()));
            }
            else if ("session:lastAccessedTime".equals(entry.getKey())) {
                delegate.setLastAccessedTime(Instant.ofEpochMilli(entry.getValue()));
            }
            else if ("session:maxInactiveInterval".equals(entry.getKey())) {
                delegate.setMaxInactiveInterval(Duration.ofSeconds(entry.getValue()));
            }
            else {
                if (!entry.getKey().startsWith("session-attr:")) {
                    continue;
                }
                delegate.setAttribute(entry.getKey().substring("session-attr:".length()), entry.getValue());
            }
        }
        return delegate;
    }
    
    public void onMessage(final CharSequence pattern, final CharSequence channel, final String body) {
        if (this.createdTopic.getPatternNames().contains(pattern.toString())) {
            final RedissonSession session = this.findById(body);
            if (session != null) {
                this.publishEvent((ApplicationEvent)new SessionCreatedEvent((Object)this, (Session)session));
            }
        }
        else if (this.deletedTopic.getPatternNames().contains(pattern.toString())) {
            if (!body.startsWith(this.getExpiredKeyPrefix())) {
                return;
            }
            final String id = body.split(this.getExpiredKeyPrefix())[1];
            final MapSession mapSession = this.loadSession(id);
            if (mapSession != null) {
                final RedissonSession session2 = new RedissonSession(mapSession);
                session2.clearPrincipal();
                this.publishEvent((ApplicationEvent)new SessionDeletedEvent((Object)this, (Session)session2));
            }
        }
        else if (this.expiredTopic.getPatternNames().contains(pattern.toString())) {
            if (!body.startsWith(this.getExpiredKeyPrefix())) {
                return;
            }
            final String id = body.split(this.getExpiredKeyPrefix())[1];
            final MapSession mapSession = this.loadSession(id);
            if (mapSession != null) {
                final RedissonSession session2 = new RedissonSession(mapSession);
                session2.clearPrincipal();
                this.publishEvent((ApplicationEvent)new SessionExpiredEvent((Object)this, (Session)session2));
            }
        }
    }
    
    private void publishEvent(final ApplicationEvent event) {
        try {
            this.eventPublisher.publishEvent(event);
        }
        catch (final Exception e) {
            RedissonSessionRepository.log.error(e.getMessage(), (Throwable)e);
        }
    }
    
    public void setDefaultMaxInactiveInterval(final int defaultMaxInactiveInterval) {
        this.defaultMaxInactiveInterval = defaultMaxInactiveInterval;
    }
    
    public RedissonSession createSession() {
        final RedissonSession session = new RedissonSession();
        if (this.defaultMaxInactiveInterval != null) {
            session.setMaxInactiveInterval(Duration.ofSeconds(this.defaultMaxInactiveInterval));
        }
        return session;
    }
    
    public void save(final RedissonSession session) {
    }
    
    public RedissonSession findById(final String id) {
        final MapSession mapSession = this.loadSession(id);
        if (mapSession == null || mapSession.isExpired()) {
            return null;
        }
        return new RedissonSession(mapSession);
    }
    
    public void deleteById(final String id) {
        final RedissonSession session = this.findById(id);
        if (session == null) {
            return;
        }
        this.redisson.getBucket(this.getExpiredKey(id)).delete();
        session.clearPrincipal();
        session.setMaxInactiveInterval(Duration.ZERO);
    }
    
    public void setKeyPrefix(final String keyPrefix) {
        this.keyPrefix = keyPrefix;
    }
    
    String resolvePrincipal(final Session session) {
        final String principalName = (String)session.getAttribute(RedissonSessionRepository.PRINCIPAL_NAME_INDEX_NAME);
        if (principalName != null) {
            return principalName;
        }
        final Object auth = session.getAttribute("SPRING_SECURITY_CONTEXT");
        if (auth == null) {
            return null;
        }
        final Expression expression = RedissonSessionRepository.SPEL_PARSER.parseExpression("authentication?.name");
        return (String)expression.getValue(auth, (Class)String.class);
    }
    
    String getEventsChannelName(final String sessionId) {
        return this.getEventsChannelPrefix() + sessionId;
    }
    
    String getExpiredKey(final String sessionId) {
        return this.getExpiredKeyPrefix() + sessionId;
    }
    
    String getExpiredKeyPrefix() {
        return this.keyPrefix + "sessions:expires:";
    }
    
    String getEventsChannelPrefix() {
        return this.keyPrefix + "created:event:";
    }
    
    String getPrincipalKey(final String principalName) {
        return this.keyPrefix + "index:" + FindByIndexNameSessionRepository.PRINCIPAL_NAME_INDEX_NAME + ":" + principalName;
    }
    
    String getSessionAttrNameKey(final String name) {
        return "session-attr:" + name;
    }
    
    public Map<String, RedissonSession> findByIndexNameAndIndexValue(final String indexName, final String indexValue) {
        if (!RedissonSessionRepository.PRINCIPAL_NAME_INDEX_NAME.equals(indexName)) {
            return Collections.emptyMap();
        }
        final RSet<String> set = this.getPrincipalSet(indexValue);
        final Set<String> sessionIds = set.readAll();
        final Map<String, RedissonSession> result = new HashMap<String, RedissonSession>();
        for (final String id : sessionIds) {
            final RedissonSession session = this.findById(id);
            if (session != null) {
                result.put(id, session);
            }
        }
        return result;
    }
    
    private RSet<String> getPrincipalSet(final String indexValue) {
        final String principalKey = this.getPrincipalKey(indexValue);
        return this.redisson.getSet(principalKey, StringCodec.INSTANCE);
    }
    
    static {
        log = LoggerFactory.getLogger((Class)RedissonSessionRepository.class);
        SPEL_PARSER = new SpelExpressionParser();
    }
    
    final class RedissonSession implements Session
    {
        private String principalName;
        private final MapSession delegate;
        private RMap<String, Object> map;
        
        RedissonSession() {
            this.delegate = new MapSession();
            this.map = RedissonSessionRepository.this.redisson.getMap(RedissonSessionRepository.this.keyPrefix + this.delegate.getId(), new CompositeCodec(StringCodec.INSTANCE, RedissonSessionRepository.this.redisson.getConfig().getCodec()));
            final Map<String, Object> newMap = new HashMap<String, Object>(3);
            newMap.put("session:creationTime", this.delegate.getCreationTime().toEpochMilli());
            newMap.put("session:lastAccessedTime", this.delegate.getLastAccessedTime().toEpochMilli());
            newMap.put("session:maxInactiveInterval", this.delegate.getMaxInactiveInterval().getSeconds());
            this.map.putAll(newMap);
            this.updateExpiration();
            final String channelName = RedissonSessionRepository.this.getEventsChannelName(this.delegate.getId());
            final RTopic topic = RedissonSessionRepository.this.redisson.getTopic(channelName, StringCodec.INSTANCE);
            topic.publish(this.delegate.getId());
        }
        
        private void updateExpiration() {
            if (this.delegate.getMaxInactiveInterval().getSeconds() > 0L) {
                RedissonSessionRepository.this.redisson.getBucket(RedissonSessionRepository.this.getExpiredKey(this.delegate.getId())).set("", this.delegate.getMaxInactiveInterval().getSeconds(), TimeUnit.SECONDS);
                this.map.expire(Duration.ofSeconds(this.delegate.getMaxInactiveInterval().getSeconds() + 60L));
            }
        }
        
        RedissonSession(final MapSession session) {
            this.delegate = session;
            this.map = RedissonSessionRepository.this.redisson.getMap(RedissonSessionRepository.this.keyPrefix + session.getId(), new CompositeCodec(StringCodec.INSTANCE, RedissonSessionRepository.this.redisson.getConfig().getCodec()));
            this.principalName = RedissonSessionRepository.this.resolvePrincipal((Session)this);
        }
        
        public String getId() {
            return this.delegate.getId();
        }
        
        public <T> T getAttribute(final String attributeName) {
            return (T)this.delegate.getAttribute(attributeName);
        }
        
        public Set<String> getAttributeNames() {
            return this.delegate.getAttributeNames();
        }
        
        public void setAttribute(final String attributeName, final Object attributeValue) {
            if (attributeValue == null) {
                this.removeAttribute(attributeName);
                return;
            }
            this.delegate.setAttribute(attributeName, attributeValue);
            if (this.map != null) {
                this.map.fastPut(RedissonSessionRepository.this.getSessionAttrNameKey(attributeName), attributeValue);
                if (attributeName.equals(FindByIndexNameSessionRepository.PRINCIPAL_NAME_INDEX_NAME) || attributeName.equals("SPRING_SECURITY_CONTEXT")) {
                    if (this.principalName != null) {
                        final RSet<String> set = RedissonSessionRepository.this.getPrincipalSet(this.principalName);
                        set.remove(this.getId());
                    }
                    this.principalName = RedissonSessionRepository.this.resolvePrincipal((Session)this);
                    if (this.principalName != null) {
                        final RSet<String> set = RedissonSessionRepository.this.getPrincipalSet(this.principalName);
                        set.add(this.getId());
                    }
                }
            }
        }
        
        public void clearPrincipal() {
            this.principalName = RedissonSessionRepository.this.resolvePrincipal((Session)this);
            if (this.principalName != null) {
                final RSet<String> set = RedissonSessionRepository.this.getPrincipalSet(this.principalName);
                set.remove(this.getId());
            }
        }
        
        public void removeAttribute(final String attributeName) {
            this.delegate.removeAttribute(attributeName);
            if (this.map != null) {
                this.map.fastRemove(RedissonSessionRepository.this.getSessionAttrNameKey(attributeName));
            }
        }
        
        public Instant getCreationTime() {
            return this.delegate.getCreationTime();
        }
        
        public void setLastAccessedTime(final Instant lastAccessedTime) {
            this.delegate.setLastAccessedTime(lastAccessedTime);
            if (this.map != null) {
                this.map.fastPut("session:lastAccessedTime", lastAccessedTime.toEpochMilli());
                this.updateExpiration();
            }
        }
        
        public Instant getLastAccessedTime() {
            return this.delegate.getLastAccessedTime();
        }
        
        public void setMaxInactiveInterval(final Duration interval) {
            this.delegate.setMaxInactiveInterval(interval);
            if (this.map != null) {
                this.map.fastPut("session:maxInactiveInterval", interval.getSeconds());
                this.updateExpiration();
            }
        }
        
        public Duration getMaxInactiveInterval() {
            return this.delegate.getMaxInactiveInterval();
        }
        
        public boolean isExpired() {
            return this.delegate.isExpired();
        }
        
        public String changeSessionId() {
            final String oldId = this.delegate.getId();
            final String id = this.delegate.changeSessionId();
            final RBatch batch = RedissonSessionRepository.this.redisson.createBatch(BatchOptions.defaults());
            batch.getBucket(RedissonSessionRepository.this.getExpiredKey(oldId)).remainTimeToLiveAsync();
            batch.getBucket(RedissonSessionRepository.this.getExpiredKey(oldId)).deleteAsync();
            batch.getMap(this.map.getName(), this.map.getCodec()).readAllMapAsync();
            batch.getMap(this.map.getName()).deleteAsync();
            final BatchResult<?> res = batch.execute();
            final List<?> list = res.getResponses();
            Long remainTTL = (Long)list.get(0);
            final Map<String, Object> oldState = (Map<String, Object>)list.get(2);
            if (remainTTL == -2L) {
                remainTTL = this.delegate.getMaxInactiveInterval().toMillis();
            }
            final RBatch batchNew = RedissonSessionRepository.this.redisson.createBatch();
            batchNew.getMap(RedissonSessionRepository.this.keyPrefix + id, this.map.getCodec()).putAllAsync(oldState);
            if (remainTTL > 0L) {
                batchNew.getBucket(RedissonSessionRepository.this.getExpiredKey(id)).setAsync("", remainTTL, TimeUnit.MILLISECONDS);
            }
            batchNew.execute();
            this.map = RedissonSessionRepository.this.redisson.getMap(RedissonSessionRepository.this.keyPrefix + id, this.map.getCodec());
            return id;
        }
    }
}
