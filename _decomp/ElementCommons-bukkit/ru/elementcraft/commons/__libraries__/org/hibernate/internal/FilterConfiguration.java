// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.internal;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Joinable;
import java.util.HashMap;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.Map;

public class FilterConfiguration
{
    private final String name;
    private final String condition;
    private final boolean autoAliasInjection;
    private final Map<String, String> aliasTableMap;
    private final Map<String, String> aliasEntityMap;
    private final PersistentClass persistentClass;
    
    public FilterConfiguration(final String name, final String condition, final boolean autoAliasInjection, final Map<String, String> aliasTableMap, final Map<String, String> aliasEntityMap, final PersistentClass persistentClass) {
        this.name = name;
        this.condition = condition;
        this.autoAliasInjection = autoAliasInjection;
        this.aliasTableMap = aliasTableMap;
        this.aliasEntityMap = aliasEntityMap;
        this.persistentClass = persistentClass;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getCondition() {
        return this.condition;
    }
    
    public boolean useAutoAliasInjection() {
        return this.autoAliasInjection;
    }
    
    public Map<String, String> getAliasTableMap(final SessionFactoryImplementor factory) {
        final Map<String, String> mergedAliasTableMap = this.mergeAliasMaps(factory);
        if (!mergedAliasTableMap.isEmpty()) {
            return mergedAliasTableMap;
        }
        if (this.persistentClass != null) {
            final String table = this.persistentClass.getTable().getQualifiedName(factory.getSqlStringGenerationContext());
            return Collections.singletonMap((String)null, table);
        }
        return Collections.emptyMap();
    }
    
    private Map<String, String> mergeAliasMaps(final SessionFactoryImplementor factory) {
        final Map<String, String> ret = new HashMap<String, String>();
        if (this.aliasTableMap != null) {
            ret.putAll(this.aliasTableMap);
        }
        if (this.aliasEntityMap != null) {
            for (final Map.Entry<String, String> entry : this.aliasEntityMap.entrySet()) {
                final Joinable joinable = (Joinable)factory.getRuntimeMetamodels().getMappingMetamodel().getEntityDescriptor(entry.getValue());
                ret.put(entry.getKey(), joinable.getTableName());
            }
        }
        return ret;
    }
}
