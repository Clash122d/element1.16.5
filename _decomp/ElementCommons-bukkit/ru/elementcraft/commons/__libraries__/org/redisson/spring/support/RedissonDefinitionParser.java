// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import ru.elementcraft.commons.__libraries__.org.redisson.Redisson;
import ru.elementcraft.commons.__libraries__.org.redisson.config.Config;
import org.springframework.beans.factory.parsing.BeanComponentDefinition;
import org.springframework.beans.factory.support.AbstractBeanDefinition;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.util.StringUtils;
import java.util.Iterator;
import java.util.List;
import org.springframework.core.Conventions;
import org.w3c.dom.Node;
import org.springframework.util.xml.DomUtils;
import org.springframework.beans.factory.parsing.CompositeComponentDefinition;
import org.springframework.beans.factory.xml.ParserContext;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.w3c.dom.Element;
import org.springframework.beans.factory.xml.BeanDefinitionParser;

@Deprecated
public final class RedissonDefinitionParser implements BeanDefinitionParser
{
    public static final String ID_ATTRIBUTE = "id";
    public static final String NAME_ATTRIBUTE = "name";
    private static final String REF_SUFFIX = "-ref";
    private static final String REDISSON_REF = "redisson-ref";
    private final RedissonNamespaceParserSupport helper;
    
    RedissonDefinitionParser(final RedissonNamespaceParserSupport helper) {
        this.helper = helper;
    }
    
    private void parseChildElements(final Element element, final String parentId, final String redissonRef, final BeanDefinitionBuilder redissonDef, final ParserContext parserContext) {
        if (element.hasChildNodes()) {
            final CompositeComponentDefinition compositeDef = new CompositeComponentDefinition(parentId, parserContext.extractSource((Object)element));
            parserContext.pushContainingComponent(compositeDef);
            final List<Element> childElts = DomUtils.getChildElements(element);
            for (final Element elt : childElts) {
                if ("qualifier".equals(elt.getLocalName())) {
                    continue;
                }
                String localName = parserContext.getDelegate().getLocalName((Node)elt);
                localName = Conventions.attributeNameToPropertyName(localName);
                if (ConfigType.contains(localName)) {
                    this.parseConfigTypes(elt, localName, redissonDef, parserContext);
                }
                else if (AddressType.contains(localName)) {
                    this.parseAddressTypes(elt, localName, redissonDef, parserContext);
                }
                else {
                    if (!this.helper.isRedissonNS(elt)) {
                        continue;
                    }
                    elt.setAttribute("redisson-ref", redissonRef);
                    parserContext.getDelegate().parseCustomElement(elt);
                }
            }
            parserContext.popContainingComponent();
        }
    }
    
    private void parseConfigTypes(final Element element, final String configType, final BeanDefinitionBuilder redissonDef, final ParserContext parserContext) {
        final BeanDefinitionBuilder builder = this.helper.createBeanDefinitionBuilder(element, parserContext, null);
        final AbstractBeanDefinition bd = builder.getRawBeanDefinition();
        bd.setFactoryMethodName("use" + StringUtils.capitalize(configType));
        bd.setFactoryBeanName(parserContext.getContainingComponent().getName());
        final String id = parserContext.getReaderContext().generateBeanName((BeanDefinition)bd);
        this.helper.registerBeanDefinition(builder, id, this.helper.parseAliase(element), parserContext);
        this.helper.parseAttributes(element, parserContext, builder);
        redissonDef.addDependsOn(id);
        this.parseChildElements(element, id, null, redissonDef, parserContext);
        parserContext.getDelegate().parseQualifierElements(element, bd);
    }
    
    private void parseAddressTypes(final Element element, final String addressType, final BeanDefinitionBuilder redissonDef, final ParserContext parserContext) {
        final BeanComponentDefinition invoker = this.helper.invoker(element, parserContext.getContainingComponent().getName(), "add" + StringUtils.capitalize(addressType), new String[] { element.getAttribute("value") }, parserContext);
        final String id = invoker.getName();
        redissonDef.addDependsOn(id);
    }
    
    public BeanDefinition parse(final Element element, final ParserContext parserContext) {
        final BeanDefinitionBuilder configBuilder = this.helper.createBeanDefinitionBuilder(element, parserContext, Config.class);
        final String configId = this.helper.getId(null, configBuilder, parserContext);
        this.helper.parseAttributes(element, parserContext, configBuilder);
        this.helper.registerBeanDefinition(configBuilder, configId, null, parserContext);
        final BeanDefinitionBuilder builder = this.helper.createBeanDefinitionBuilder(element, parserContext, Redisson.class);
        builder.setFactoryMethod("create");
        builder.setDestroyMethodName("shutdown");
        builder.addConstructorArgReference(configId);
        parserContext.getDelegate().parseQualifierElements(element, builder.getRawBeanDefinition());
        final String id = this.helper.getId(element, builder, parserContext);
        this.helper.parseAttributes(element, parserContext, configBuilder);
        this.parseChildElements(element, configId, id, builder, parserContext);
        this.helper.registerBeanDefinition(builder, id, this.helper.parseAliase(element), parserContext);
        return (BeanDefinition)builder.getBeanDefinition();
    }
    
    enum ConfigType
    {
        singleServer, 
        sentinelServers, 
        replicatedServers, 
        masterSlaveServers, 
        clusterServers;
        
        public static boolean contains(final String type) {
            try {
                valueOf(type);
                return true;
            }
            catch (final IllegalArgumentException e) {
                return false;
            }
        }
    }
    
    enum AddressType
    {
        slaveAddress, 
        sentinelAddress, 
        nodeAddress;
        
        public static boolean contains(final String type) {
            try {
                valueOf(type);
                return true;
            }
            catch (final IllegalArgumentException e) {
                return false;
            }
        }
    }
}
