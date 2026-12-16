// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.ReflectHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MetadataBuildingContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.SizeSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.TableSpecificationSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.TableInformationContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHint;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmToolingHintType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.ToolingHintContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.ToolingHintContext;
import java.util.Iterator;
import java.util.HashMap;
import java.util.Collections;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmConfigParameterType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.spi.access.AccessType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmNaturalIdCacheType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.TruthValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.Caching;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCacheType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.ExecuteUpdateResultCheckStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.CustomSql;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmCustomSqlDmlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmUnionSubclassEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmJoinedSubclassEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmDiscriminatorSubclassEntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.InheritanceType;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmEntityBaseDefinition;

public class Helper
{
    public static InheritanceType interpretInheritanceType(final JaxbHbmEntityBaseDefinition entityElement) {
        if (entityElement instanceof JaxbHbmDiscriminatorSubclassEntityType) {
            return InheritanceType.DISCRIMINATED;
        }
        if (entityElement instanceof JaxbHbmJoinedSubclassEntityType) {
            return InheritanceType.JOINED;
        }
        if (entityElement instanceof JaxbHbmUnionSubclassEntityType) {
            return InheritanceType.UNION;
        }
        return InheritanceType.NO_INHERITANCE;
    }
    
    public static CustomSql buildCustomSql(final JaxbHbmCustomSqlDmlType customSqlElement) {
        if (customSqlElement == null) {
            return null;
        }
        final ExecuteUpdateResultCheckStyle checkStyle = (customSqlElement.getCheck() == null) ? (customSqlElement.isCallable() ? ExecuteUpdateResultCheckStyle.NONE : ExecuteUpdateResultCheckStyle.COUNT) : customSqlElement.getCheck();
        return new CustomSql(customSqlElement.getValue(), customSqlElement.isCallable(), checkStyle);
    }
    
    public static Caching createCaching(final JaxbHbmCacheType cacheElement) {
        if (cacheElement == null) {
            return new Caching(TruthValue.UNKNOWN);
        }
        return new Caching(cacheElement.getRegion(), cacheElement.getUsage(), cacheElement.getInclude() == null || !"non-lazy".equals(cacheElement.getInclude().value()), TruthValue.TRUE);
    }
    
    public static Caching createNaturalIdCaching(final JaxbHbmNaturalIdCacheType cacheElement) {
        if (cacheElement == null) {
            return new Caching(TruthValue.UNKNOWN);
        }
        return new Caching(StringHelper.nullIfEmpty(cacheElement.getRegion()), null, false, TruthValue.TRUE);
    }
    
    public static String getPropertyAccessorName(final String access, final boolean isEmbedded, final String defaultAccess) {
        return getValue(access, isEmbedded ? "embedded" : defaultAccess);
    }
    
    public static <T> T getValue(final T value, final T defaultValue) {
        return (value == null) ? defaultValue : value;
    }
    
    public static Map<String, String> extractParameters(final List<JaxbHbmConfigParameterType> xmlParamElements) {
        if (xmlParamElements == null || xmlParamElements.isEmpty()) {
            return Collections.emptyMap();
        }
        final HashMap<String, String> params = new HashMap<String, String>();
        for (final JaxbHbmConfigParameterType paramElement : xmlParamElements) {
            params.put(paramElement.getName(), paramElement.getValue());
        }
        return params;
    }
    
    static ToolingHintContext collectToolingHints(final ToolingHintContext baseline, final ToolingHintContainer toolingHintContainer) {
        return collectToolingHints(baseline, toolingHintContainer, false);
    }
    
    private static ToolingHintContext collectToolingHints(final ToolingHintContext baseline, final ToolingHintContainer toolingHintContainer, final boolean onlyInheritable) {
        final ToolingHintContext localToolingHints = new ToolingHintContext(baseline);
        if (toolingHintContainer != null && toolingHintContainer.getToolingHints() != null) {
            for (final JaxbHbmToolingHintType toolingHintJaxbBinding : toolingHintContainer.getToolingHints()) {
                if (onlyInheritable && !toolingHintJaxbBinding.isInheritable()) {
                    continue;
                }
                final String hintName = toolingHintJaxbBinding.getName();
                ToolingHint toolingHint = localToolingHints.getToolingHint(hintName);
                if (toolingHint == null) {
                    toolingHint = new ToolingHint(hintName, toolingHintJaxbBinding.isInheritable());
                    localToolingHints.add(toolingHint);
                }
                else if (baseline != null) {
                    final ToolingHint inherited = baseline.getToolingHint(hintName);
                    if (toolingHint == inherited) {
                        toolingHint = new ToolingHint(hintName, toolingHintJaxbBinding.isInheritable());
                        localToolingHints.add(toolingHint);
                    }
                }
                toolingHint.addValue(toolingHintJaxbBinding.getValue());
            }
        }
        return localToolingHints;
    }
    
    public static TableSpecificationSource createTableSource(final MappingDocument mappingDocument, final TableInformationContainer entityElement, final InLineViewNameInferrer inLineViewNameInferrer) {
        return createTableSource(mappingDocument, entityElement, inLineViewNameInferrer, null, null, null);
    }
    
    public static TableSpecificationSource createTableSource(final MappingDocument mappingDocument, final TableInformationContainer tableInformationContainer, final InLineViewNameInferrer inLineViewNameInferrer, final String rowId, final String comment, final String checkConstraint) {
        if (StringHelper.isEmpty(tableInformationContainer.getSubselectAttribute()) && StringHelper.isEmpty(tableInformationContainer.getSubselect())) {
            return new TableSourceImpl(mappingDocument, tableInformationContainer.getSchema(), tableInformationContainer.getCatalog(), tableInformationContainer.getTable(), rowId, comment, checkConstraint);
        }
        return new InLineViewSourceImpl(mappingDocument, tableInformationContainer.getSchema(), tableInformationContainer.getCatalog(), (tableInformationContainer.getSubselectAttribute() != null) ? tableInformationContainer.getSubselectAttribute() : tableInformationContainer.getSubselect(), (tableInformationContainer.getTable() == null) ? inLineViewNameInferrer.inferInLineViewName() : tableInformationContainer.getTable(), comment);
    }
    
    public static SizeSource interpretSizeSource(final Integer length, final Integer scale, final Integer precision) {
        if (length != null || precision != null || scale != null) {
            return new SizeSourceImpl(length, scale, precision);
        }
        return null;
    }
    
    public static SizeSource interpretSizeSource(final Integer length, final String scale, final String precision) {
        return interpretSizeSource(length, (scale == null) ? null : Integer.valueOf(Integer.parseInt(scale)), (precision == null) ? null : Integer.valueOf(Integer.parseInt(precision)));
    }
    
    public static Class reflectedPropertyClass(final MetadataBuildingContext buildingContext, final String attributeOwnerClassName, final String attributeName) {
        final Class attributeOwnerClass = buildingContext.getBootstrapContext().getClassLoaderAccess().classForName(attributeOwnerClassName);
        return reflectedPropertyClass(buildingContext, attributeOwnerClass, attributeName);
    }
    
    public static Class reflectedPropertyClass(final MetadataBuildingContext buildingContext, final Class attributeOwnerClass, final String attributeName) {
        return ReflectHelper.reflectedPropertyClass(attributeOwnerClass, attributeName);
    }
    
    public interface InLineViewNameInferrer
    {
        String inferInLineViewName();
    }
}
