// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.cfgxml.spi;

import java.util.Collection;
import java.util.HashSet;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi.JaxbCfgCollectionCacheType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi.JaxbCfgEntityCacheType;
import java.util.ArrayList;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi.JaxbCfgEventListenerGroupType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi.JaxbCfgEventListenerType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi.JaxbCfgMappingReferenceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi.JaxbCfgConfigPropertyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.cfg.spi.JaxbCfgHibernateConfiguration;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.event.spi.EventType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.CacheRegionDefinition;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;

public class LoadedConfig
{
    private static final Logger log;
    private String sessionFactoryName;
    private final Map<String, Object> configurationValues;
    private List<CacheRegionDefinition> cacheRegionDefinitions;
    private List<MappingReference> mappingReferences;
    private Map<EventType<?>, Set<String>> eventListenerMap;
    
    public LoadedConfig(final String sessionFactoryName) {
        this.configurationValues = new ConcurrentHashMap<String, Object>(16, 0.75f, 1);
        this.sessionFactoryName = sessionFactoryName;
    }
    
    public String getSessionFactoryName() {
        return this.sessionFactoryName;
    }
    
    public Map<String, Object> getConfigurationValues() {
        return this.configurationValues;
    }
    
    public List<CacheRegionDefinition> getCacheRegionDefinitions() {
        return (this.cacheRegionDefinitions == null) ? Collections.emptyList() : this.cacheRegionDefinitions;
    }
    
    public List<MappingReference> getMappingReferences() {
        return (this.mappingReferences == null) ? Collections.emptyList() : this.mappingReferences;
    }
    
    public Map<EventType<?>, Set<String>> getEventListenerMap() {
        return (this.eventListenerMap == null) ? Collections.emptyMap() : this.eventListenerMap;
    }
    
    public static LoadedConfig consume(final JaxbCfgHibernateConfiguration jaxbCfg) {
        final LoadedConfig cfg = new LoadedConfig(jaxbCfg.getSessionFactory().getName());
        for (final JaxbCfgConfigPropertyType jaxbProperty : jaxbCfg.getSessionFactory().getProperty()) {
            cfg.addConfigurationValue(jaxbProperty.getName(), jaxbProperty.getValue());
        }
        for (final JaxbCfgMappingReferenceType jaxbMapping : jaxbCfg.getSessionFactory().getMapping()) {
            cfg.addMappingReference(MappingReference.consume(jaxbMapping));
        }
        for (final Object cacheDeclaration : jaxbCfg.getSessionFactory().getClassCacheOrCollectionCache()) {
            cfg.addCacheRegionDefinition(parseCacheRegionDefinition(cacheDeclaration));
        }
        if (!jaxbCfg.getSessionFactory().getListener().isEmpty()) {
            for (final JaxbCfgEventListenerType listener : jaxbCfg.getSessionFactory().getListener()) {
                final EventType<?> eventType = EventType.resolveEventTypeByName(listener.getType().value());
                cfg.addEventListener(eventType, listener.getClazz());
            }
        }
        if (!jaxbCfg.getSessionFactory().getEvent().isEmpty()) {
            for (final JaxbCfgEventListenerGroupType listenerGroup : jaxbCfg.getSessionFactory().getEvent()) {
                if (listenerGroup.getListener().isEmpty()) {
                    continue;
                }
                final String eventTypeName = listenerGroup.getType().value();
                final EventType<?> eventType2 = EventType.resolveEventTypeByName(eventTypeName);
                for (final JaxbCfgEventListenerType listener2 : listenerGroup.getListener()) {
                    if (listener2.getType() != null) {
                        LoadedConfig.log.debugf("Listener [%s] defined as part of a group also defined event type", listener2.getClazz());
                    }
                    cfg.addEventListener(eventType2, listener2.getClazz());
                }
            }
        }
        return cfg;
    }
    
    private static String trim(final String value) {
        if (value == null) {
            return null;
        }
        return value.trim();
    }
    
    private void addConfigurationValue(final String propertyName, String value) {
        value = trim(value);
        this.configurationValues.put(propertyName, value);
        if (!propertyName.startsWith("hibernate.")) {
            this.configurationValues.put("hibernate." + propertyName, value);
        }
    }
    
    private void addMappingReference(final MappingReference mappingReference) {
        if (this.mappingReferences == null) {
            this.mappingReferences = new ArrayList<MappingReference>();
        }
        this.mappingReferences.add(mappingReference);
    }
    
    private static CacheRegionDefinition parseCacheRegionDefinition(final Object cacheDeclaration) {
        if (cacheDeclaration instanceof JaxbCfgEntityCacheType) {
            final JaxbCfgEntityCacheType jaxbClassCache = (JaxbCfgEntityCacheType)cacheDeclaration;
            return new CacheRegionDefinition(CacheRegionDefinition.CacheRegionType.ENTITY, jaxbClassCache.getClazz(), jaxbClassCache.getUsage().value(), jaxbClassCache.getRegion(), "all".equals(jaxbClassCache.getInclude()));
        }
        final JaxbCfgCollectionCacheType jaxbCollectionCache = (JaxbCfgCollectionCacheType)cacheDeclaration;
        return new CacheRegionDefinition(CacheRegionDefinition.CacheRegionType.COLLECTION, jaxbCollectionCache.getCollection(), jaxbCollectionCache.getUsage().value(), jaxbCollectionCache.getRegion(), false);
    }
    
    public void addCacheRegionDefinition(final CacheRegionDefinition cacheRegionDefinition) {
        if (this.cacheRegionDefinitions == null) {
            this.cacheRegionDefinitions = new ArrayList<CacheRegionDefinition>();
        }
        this.cacheRegionDefinitions.add(cacheRegionDefinition);
    }
    
    public void addEventListener(final EventType<?> eventType, final String listenerClass) {
        if (this.eventListenerMap == null) {
            this.eventListenerMap = new HashMap<EventType<?>, Set<String>>();
        }
        Set<String> listenerClasses = this.eventListenerMap.get(eventType);
        if (listenerClasses == null) {
            listenerClasses = new HashSet<String>();
            this.eventListenerMap.put(eventType, listenerClasses);
        }
        listenerClasses.add(listenerClass);
    }
    
    public void merge(final LoadedConfig incoming) {
        if (this.sessionFactoryName != null) {
            if (incoming.getSessionFactoryName() != null) {
                LoadedConfig.log.debugf("More than one cfg.xml file attempted to supply SessionFactory name: [%s], [%s].  Keeping initially discovered one [%s]", this.getSessionFactoryName(), incoming.getSessionFactoryName(), this.getSessionFactoryName());
            }
        }
        else {
            this.sessionFactoryName = incoming.getSessionFactoryName();
        }
        this.addConfigurationValues(incoming.getConfigurationValues());
        this.addMappingReferences(incoming.getMappingReferences());
        this.addCacheRegionDefinitions(incoming.getCacheRegionDefinitions());
        this.addEventListeners(incoming.getEventListenerMap());
    }
    
    protected void addConfigurationValues(final Map<String, Object> configurationValues) {
        if (configurationValues == null) {
            return;
        }
        this.configurationValues.putAll(configurationValues);
    }
    
    private void addMappingReferences(final List<MappingReference> mappingReferences) {
        if (mappingReferences == null) {
            return;
        }
        if (this.mappingReferences == null) {
            this.mappingReferences = new ArrayList<MappingReference>();
        }
        this.mappingReferences.addAll(mappingReferences);
    }
    
    private void addCacheRegionDefinitions(final List<CacheRegionDefinition> cacheRegionDefinitions) {
        if (cacheRegionDefinitions == null) {
            return;
        }
        if (this.cacheRegionDefinitions == null) {
            this.cacheRegionDefinitions = new ArrayList<CacheRegionDefinition>();
        }
        this.cacheRegionDefinitions.addAll(cacheRegionDefinitions);
    }
    
    private void addEventListeners(final Map<EventType<?>, Set<String>> eventListenerMap) {
        if (eventListenerMap == null) {
            return;
        }
        if (this.eventListenerMap == null) {
            this.eventListenerMap = new HashMap<EventType<?>, Set<String>>();
        }
        for (final Map.Entry<EventType<?>, Set<String>> incomingEntry : eventListenerMap.entrySet()) {
            Set<String> listenerClasses = this.eventListenerMap.get(incomingEntry.getKey());
            if (listenerClasses == null) {
                listenerClasses = new HashSet<String>();
                this.eventListenerMap.put(incomingEntry.getKey(), listenerClasses);
            }
            listenerClasses.addAll(incomingEntry.getValue());
        }
    }
    
    public static LoadedConfig baseline() {
        return new LoadedConfig(null);
    }
    
    static {
        log = Logger.getLogger(LoadedConfig.class);
    }
}
