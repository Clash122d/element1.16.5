// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.xml.BeanDefinitionParser;
import org.slf4j.Logger;
import org.springframework.beans.factory.xml.NamespaceHandlerSupport;

@Deprecated
public class RedissonNamespaceHandlerSupport extends NamespaceHandlerSupport
{
    static final Logger log;
    
    public void init() {
        RedissonNamespaceHandlerSupport.log.error("Spring XML configuration is deprecated and will be removed in future!");
        final RedissonNamespaceParserSupport helper = new RedissonNamespaceParserSupport();
        final RedissonGenericObjectDefinitionParser defaultParser = new RedissonGenericObjectDefinitionParser(helper);
        final RedissonReadAndWriteLockDefinitionParser readAndWriteLockParser = new RedissonReadAndWriteLockDefinitionParser(helper);
        final RedissonMultiLockDefinitionParser nestedParser = new RedissonMultiLockDefinitionParser(helper);
        final RedissonNestedElementAwareDecorator readWriteLockDecorator = new RedissonNestedElementAwareDecorator(new String[] { "read-lock", "write-lock" }, "read-write-lock-ref");
        final RedissonGenericObjectDefinitionParser readWriteLockParser = new RedissonGenericObjectDefinitionParser(helper, readWriteLockDecorator);
        final RedissonNestedElementAwareDecorator remoteServiceDecorator = new RedissonNestedElementAwareDecorator(new String[] { "rpc-server", "rpc-client" }, "remote-service-ref");
        final RedissonGenericObjectDefinitionParser remoteServiceParser = new RedissonGenericObjectDefinitionParser(helper, remoteServiceDecorator);
        final RedissonNestedElementAwareDecorator liveObjectServiceDecorator = new RedissonNestedElementAwareDecorator(new String[] { "live-object", "live-object-registration" }, "live-object-service-ref");
        final RedissonGenericObjectDefinitionParser liveObjectServiceParser = new RedissonGenericObjectDefinitionParser(helper, liveObjectServiceDecorator);
        this.registerBeanDefinitionParser("client", (BeanDefinitionParser)new RedissonDefinitionParser(helper));
        this.registerBeanDefinitionParser("redis", (BeanDefinitionParser)new RedisDefinitionParser(helper));
        this.registerBeanDefinitionParser("binary-stream", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("geo", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("set-cache", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("map-cache", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("bucket", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("buckets", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("hyper-log-log", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("list", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("list-multimap", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("list-multimap-cache", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("local-cached-map", (BeanDefinitionParser)new RedissonGenericObjectDefinitionParser(helper, new LocalCachedMapOptionsDecorator()));
        this.registerBeanDefinitionParser("map", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("set-multimap", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("set-multimap-cache", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("semaphore", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("permit-expirable-semaphore", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("lock", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("fair-lock", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("read-write-lock", (BeanDefinitionParser)readWriteLockParser);
        this.registerBeanDefinitionParser("read-lock", (BeanDefinitionParser)readAndWriteLockParser);
        this.registerBeanDefinitionParser("write-lock", (BeanDefinitionParser)readAndWriteLockParser);
        this.registerBeanDefinitionParser("multi-lock", (BeanDefinitionParser)nestedParser);
        this.registerBeanDefinitionParser("red-lock", (BeanDefinitionParser)nestedParser);
        this.registerBeanDefinitionParser("set", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("sorted-set", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("scored-sorted-set", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("lex-sorted-set", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("topic", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("pattern-topic", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("blocking-fair-queue", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("queue", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("delayed-queue", (BeanDefinitionParser)new RedissonGenericObjectDefinitionParser(helper, new DelayedQueueDecorator()));
        this.registerBeanDefinitionParser("priority-queue", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("priority-deque", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("blocking-queue", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("bounded-blocking-queue", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("deque", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("blocking-deque", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("atomic-long", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("atomic-double", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("count-down-latch", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("bit-set", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("bloom-filter", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("script", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("executor-service", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("remote-service", (BeanDefinitionParser)remoteServiceParser);
        this.registerBeanDefinitionParser("rpc-server", (BeanDefinitionParser)new RedissonRPCServerDefinitionParser(helper));
        this.registerBeanDefinitionParser("rpc-client", (BeanDefinitionParser)new RedissonRPCClientDefinitionParser(helper, new RemoteInvocationOptionDecorator()));
        this.registerBeanDefinitionParser("keys", (BeanDefinitionParser)defaultParser);
        this.registerBeanDefinitionParser("live-object-service", (BeanDefinitionParser)liveObjectServiceParser);
        this.registerBeanDefinitionParser("live-object", (BeanDefinitionParser)new RedissonLiveObjectDefinitionParser(helper));
        this.registerBeanDefinitionParser("live-object-registration", (BeanDefinitionParser)new RedissonLiveObjectRegistrationDefinitionParser(helper));
    }
    
    static {
        log = LoggerFactory.getLogger((Class)RedissonNamespaceHandlerSupport.class);
    }
}
