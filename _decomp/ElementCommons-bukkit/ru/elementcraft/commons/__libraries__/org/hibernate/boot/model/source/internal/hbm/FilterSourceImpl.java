// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFilterAliasMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.io.Serializable;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFilterType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.FilterSource;

public class FilterSourceImpl extends AbstractHbmSourceNode implements FilterSource
{
    private final String name;
    private final String condition;
    private final boolean autoAliasInjection;
    private final Map<String, String> aliasTableMap;
    private final Map<String, String> aliasEntityMap;
    
    public FilterSourceImpl(final MappingDocument mappingDocument, final JaxbHbmFilterType filterElement) {
        super(mappingDocument);
        this.aliasTableMap = new HashMap<String, String>();
        this.aliasEntityMap = new HashMap<String, String>();
        this.name = filterElement.getName();
        final String explicitAutoAliasInjectionSetting = filterElement.getAutoAliasInjection();
        final String conditionAttribute = filterElement.getCondition();
        String conditionContent = null;
        for (final Serializable content : filterElement.getContent()) {
            if (content instanceof String) {
                final String str = content.toString();
                if (StringHelper.isBlank(str)) {
                    continue;
                }
                conditionContent = str.trim();
            }
            else {
                final JaxbHbmFilterAliasMappingType aliasMapping = JaxbHbmFilterAliasMappingType.class.cast(content);
                if (StringHelper.isNotEmpty(aliasMapping.getTable())) {
                    this.aliasTableMap.put(aliasMapping.getAlias(), aliasMapping.getTable());
                }
                else {
                    if (!StringHelper.isNotEmpty(aliasMapping.getEntity())) {
                        throw new MappingException("filter alias must define either table or entity attribute", mappingDocument.getOrigin());
                    }
                    this.aliasEntityMap.put(aliasMapping.getAlias(), aliasMapping.getTable());
                }
            }
        }
        this.condition = NullnessHelper.coalesce(conditionContent, conditionAttribute);
        this.autoAliasInjection = (!StringHelper.isNotEmpty(explicitAutoAliasInjectionSetting) || Boolean.valueOf(explicitAutoAliasInjectionSetting));
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public String getCondition() {
        return this.condition;
    }
    
    @Override
    public boolean shouldAutoInjectAliases() {
        return this.autoAliasInjection;
    }
    
    @Override
    public Map<String, String> getAliasToTableMap() {
        return this.aliasTableMap;
    }
    
    @Override
    public Map<String, String> getAliasToEntityMap() {
        return this.aliasEntityMap;
    }
}
