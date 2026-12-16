// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.spring.support;

import org.springframework.beans.factory.config.MethodInvokingFactoryBean;
import ru.elementcraft.commons.__libraries__.org.redisson.spring.misc.BeanMethodInvoker;
import org.w3c.dom.Node;
import org.springframework.beans.factory.config.ConstructorArgumentValues;
import org.springframework.beans.factory.parsing.ComponentDefinition;
import org.springframework.beans.factory.support.BeanDefinitionReaderUtils;
import org.springframework.beans.factory.config.BeanDefinition;
import org.springframework.beans.factory.config.BeanDefinitionHolder;
import org.springframework.beans.factory.parsing.BeanComponentDefinition;
import org.w3c.dom.NamedNodeMap;
import org.springframework.util.Assert;
import org.springframework.core.Conventions;
import org.w3c.dom.Attr;
import org.springframework.beans.factory.support.BeanDefinitionBuilder;
import org.springframework.beans.factory.xml.ParserContext;
import org.springframework.util.StringUtils;
import org.w3c.dom.Element;

@Deprecated
public class RedissonNamespaceParserSupport
{
    public static final String REDISSON_NAMESPACE = "http://redisson.org/schema/redisson";
    static final String REF_SUFFIX = "-ref";
    static final String API_CLASS_PATH_PREFIX = "ru.elementcraft.commons.__libraries__.org.redisson.api.R";
    static final String IMPL_CLASS_PATH_PREFIX = "ru.elementcraft.commons.__libraries__.org.redisson.Redisson";
    static final String ID_ATTRIBUTE = "id";
    static final String NAME_ATTRIBUTE = "name";
    static final String REDISSON_REF_ATTRIBUTE = "redisson-ref";
    static final String READ_WRITE_LOCK_REF_ATTRIBUTE = "read-write-lock-ref";
    static final String EXECUTOR_REF_ATTRIBUTE = "executor-ref";
    static final String REMOTE_SERVICE_REF_ATTRIBUTE = "remote-service-ref";
    static final String LIVE_OBJECT_SERVICE_REF_ATTRIBUTE = "live-object-service-ref";
    static final String OBJECT_ID_REF_ATTRIBUTE = "object-id-ref";
    static final String MAX_IDLE_ATTRIBUTE = "max-idle";
    static final String TIME_TO_LIVE_ATTRIBUTE = "time-to-live";
    static final String MAX_IDLE_UNIT_ATTRIBUTE = "max-idle-unit";
    static final String TIME_TO_LIVE_UNIT_ATTRIBUTE = "time-to-live-unit";
    static final String CONCURRENT_WORKERS_ATTRIBUTE = "concurrent-workers";
    static final String WITHIN_ATTRIBUTE = "within";
    static final String TIME_UNIT_ATTRIBUTE = "time-unit";
    static final String API_CLASS_ATTRIBUTE = "api-class";
    static final String CLASS_ATTRIBUTE = "class";
    static final String OBJECT_ID_ATTRIBUTE = "object-id";
    static final String READ_LOCK_ELEMENT = "read-lock";
    static final String WRITE_LOCK_ELEMENT = "write-lock";
    static final String RPC_SERVER_ELEMENT = "rpc-server";
    static final String RPC_CLIENT_ELEMENT = "rpc-client";
    static final String REMOTE_INVOCATION_OPTIONS_ELEMENT = "remote-invocation-options";
    static final String REMOTE_NO_ACK_ELEMENT = "remote-no-ack";
    static final String REMOTE_ACK_ELEMENT = "remote-ack";
    static final String REMOTE_NO_RESULT_ELEMENT = "remote-no-result";
    static final String REMOTE_RESULT_ELEMENT = "remote-result";
    static final String LOCAL_CACHED_MAP_OPTIONS_ELEMENT = "local-cached-map-options";
    static final String LIVE_OBJECT_ELEMENT = "live-object";
    static final String LIVE_OBJECT_REGISTRATION_ELEMENT = "live-object-registration";
    
    public String[] parseAliase(final Element element) {
        if (element == null) {
            return null;
        }
        String[] aliases = null;
        final String name = element.getAttribute("name");
        if (StringUtils.hasLength(name)) {
            aliases = StringUtils.trimArrayElements(StringUtils.commaDelimitedListToStringArray(name));
        }
        return aliases;
    }
    
    public void parseAttributes(final Element element, final ParserContext parserContext, final BeanDefinitionBuilder builder) {
        final NamedNodeMap attributes = element.getAttributes();
        for (int x = 0; x < attributes.getLength(); ++x) {
            final Attr attribute = (Attr)attributes.item(x);
            if (this.isEligibleAttribute(attribute)) {
                String propertyName = attribute.getLocalName();
                if (propertyName.endsWith("-ref")) {
                    propertyName = propertyName.substring(0, attribute.getLocalName().length() - "-ref".length());
                }
                propertyName = Conventions.attributeNameToPropertyName(propertyName);
                Assert.state(StringUtils.hasText(propertyName), "Illegal property name returned from 'extractPropertyName(String)': cannot be null or empty.");
                if (attribute.getLocalName().endsWith("-ref")) {
                    builder.addPropertyReference(propertyName, attribute.getValue());
                }
                else {
                    builder.addPropertyValue(propertyName, (Object)attribute.getValue());
                }
            }
        }
    }
    
    public BeanDefinitionBuilder createBeanDefinitionBuilder(final Element element, final ParserContext parserContext, final Class<?> cls) {
        final BeanDefinitionBuilder builder = BeanDefinitionBuilder.genericBeanDefinition();
        builder.getRawBeanDefinition().setBeanClass((Class)cls);
        builder.getRawBeanDefinition().setSource(parserContext.extractSource((Object)element));
        if (parserContext.isNested()) {
            builder.setScope(parserContext.getContainingBeanDefinition().getScope());
        }
        if (parserContext.isDefaultLazyInit()) {
            builder.setLazyInit(true);
        }
        return builder;
    }
    
    public BeanComponentDefinition registerBeanDefinition(final BeanDefinitionBuilder builder, final String id, final String[] aliases, final ParserContext parserContext) {
        final BeanDefinitionHolder holder = new BeanDefinitionHolder((BeanDefinition)builder.getBeanDefinition(), id, aliases);
        BeanDefinitionReaderUtils.registerBeanDefinition(holder, parserContext.getRegistry());
        final BeanComponentDefinition componentDefinition = new BeanComponentDefinition(holder);
        parserContext.registerComponent((ComponentDefinition)componentDefinition);
        return componentDefinition;
    }
    
    public BeanComponentDefinition registerBeanDefinition(final BeanDefinitionBuilder builder, final Element element, final ParserContext parserContext) {
        final BeanDefinitionHolder holder = new BeanDefinitionHolder((BeanDefinition)builder.getBeanDefinition(), this.getId(element, builder, parserContext), this.parseAliase(element));
        BeanDefinitionReaderUtils.registerBeanDefinition(holder, parserContext.getRegistry());
        final BeanComponentDefinition componentDefinition = new BeanComponentDefinition(holder);
        parserContext.registerComponent((ComponentDefinition)componentDefinition);
        return componentDefinition;
    }
    
    public void addConstructorArgs(final Element element, final String attribute, final Class<?> type, final BeanDefinition bd) {
        if (element.hasAttribute(attribute)) {
            this.addConstructorArgs(element.getAttribute(attribute), type, bd);
        }
    }
    
    public void addConstructorArgs(final Object value, final Class<?> type, final BeanDefinition bd) {
        final ConstructorArgumentValues.ValueHolder vHolder = new ConstructorArgumentValues.ValueHolder(value, type.getName());
        final ConstructorArgumentValues args = bd.getConstructorArgumentValues();
        args.addIndexedArgumentValue(args.getArgumentCount(), vHolder);
    }
    
    public void addConstructorArgs(final Element element, final String attribute, final Class<?> type, final BeanDefinitionBuilder builder) {
        this.addConstructorArgs(element, attribute, type, (BeanDefinition)builder.getRawBeanDefinition());
    }
    
    public void addConstructorArgs(final Object value, final Class<?> type, final BeanDefinitionBuilder builder) {
        this.addConstructorArgs(value, type, (BeanDefinition)builder.getRawBeanDefinition());
    }
    
    public String getName(final Node node) {
        return Conventions.attributeNameToPropertyName(node.getLocalName());
    }
    
    public String getId(final Element element, final BeanDefinitionBuilder builder, final ParserContext parserContext) {
        String id = null;
        if (element != null) {
            id = element.getAttribute("id");
        }
        if (!StringUtils.hasText(id)) {
            id = this.generateId(builder, parserContext);
        }
        return id;
    }
    
    public String generateId(final BeanDefinitionBuilder builder, final ParserContext parserContext) {
        return parserContext.getReaderContext().generateBeanName((BeanDefinition)builder.getRawBeanDefinition());
    }
    
    public void populateIdAttribute(final Element element, final BeanDefinitionBuilder builder, final ParserContext parserContext) {
        if (element == null) {
            return;
        }
        if (!StringUtils.hasText(element.getAttribute("id"))) {
            element.setAttribute("id", this.generateId(builder, parserContext));
        }
    }
    
    public BeanComponentDefinition factoryInvoker(final Element element, final String bean, final String method, final Object[] args, final ParserContext parserContext) {
        final BeanDefinitionBuilder builder = this.preInvoke(element, bean, method, args, parserContext, true);
        builder.addPropertyReference("targetObject", bean);
        return this.doInvoke(element, builder, parserContext);
    }
    
    public BeanComponentDefinition factoryInvoker(final Element element, final Object obj, final String method, final Object[] args, final ParserContext parserContext) {
        final BeanDefinitionBuilder builder = this.preInvoke(element, obj, method, args, parserContext, true);
        builder.addPropertyValue("targetObject", obj);
        return this.doInvoke(element, builder, parserContext);
    }
    
    public BeanComponentDefinition factoryInvoker(final String bean, final String method, final Object[] args, final ParserContext parserContext) {
        return this.factoryInvoker(null, bean, method, args, parserContext);
    }
    
    public BeanComponentDefinition factoryInvoker(final Object obj, final String method, final Object[] args, final ParserContext parserContext) {
        return this.factoryInvoker(null, obj, method, args, parserContext);
    }
    
    public BeanComponentDefinition invoker(final Element element, final String bean, final String method, final Object[] args, final ParserContext parserContext) {
        final BeanDefinitionBuilder builder = this.preInvoke(element, bean, method, args, parserContext, false);
        builder.addPropertyReference("targetObject", bean);
        return this.doInvoke(element, builder, parserContext);
    }
    
    public BeanComponentDefinition invoker(final Element element, final Object obj, final String method, final Object[] args, final ParserContext parserContext) {
        final BeanDefinitionBuilder builder = this.preInvoke(element, obj, method, args, parserContext, false);
        builder.addPropertyValue("targetObject", obj);
        return this.doInvoke(element, builder, parserContext);
    }
    
    public BeanComponentDefinition invoker(final String bean, final String method, final Object[] args, final ParserContext parserContext) {
        return this.invoker(null, bean, method, args, parserContext);
    }
    
    public BeanComponentDefinition invoker(final Object obj, final String method, final Object[] args, final ParserContext parserContext) {
        return this.invoker(null, obj, method, args, parserContext);
    }
    
    private BeanDefinitionBuilder preInvoke(final Element element, final Object obj, final String method, final Object[] args, final ParserContext parserContext, final boolean factory) {
        Class<?> beanClass = BeanMethodInvoker.class;
        if (factory) {
            beanClass = MethodInvokingFactoryBean.class;
        }
        final BeanDefinitionBuilder builder = this.createBeanDefinitionBuilder(element, parserContext, beanClass);
        if (obj instanceof Class) {
            builder.addPropertyValue("staticMethod", (Object)(((Class)obj).getName() + "." + method));
        }
        else {
            builder.addPropertyValue("targetMethod", (Object)method);
        }
        builder.addPropertyValue("arguments", (Object)args);
        if (element != null) {
            parserContext.getDelegate().parseQualifierElements(element, builder.getRawBeanDefinition());
        }
        return builder;
    }
    
    private BeanComponentDefinition doInvoke(final Element element, final BeanDefinitionBuilder builder, final ParserContext parserContext) {
        final String id = this.getId(element, builder, parserContext);
        return this.registerBeanDefinition(builder, id, this.parseAliase(element), parserContext);
    }
    
    public boolean isEligibleAttribute(final String attributeName) {
        return !"xmlns".equals(attributeName) && !attributeName.startsWith("xmlns:") && !"id".equals(attributeName) && !"name".equals(attributeName);
    }
    
    public boolean isEligibleAttribute(final Attr attribute) {
        return this.isEligibleAttribute(attribute.getName());
    }
    
    public boolean isRedissonNS(final Node node) {
        return node != null && "http://redisson.org/schema/redisson".equals(node.getNamespaceURI());
    }
    
    public String getAttribute(final Element element, final String attribute) {
        return element.getAttribute(attribute);
    }
    
    public void setAttribute(final Element element, final String attribute, final String value) {
        element.setAttribute(attribute, value);
    }
    
    public boolean hasAttribute(final Element element, final String attribute) {
        return element.hasAttribute(attribute);
    }
    
    public boolean hasElement(final Element element, final String tagName) {
        return element.getElementsByTagNameNS("http://redisson.org/schema/redisson", tagName).getLength() > 0;
    }
    
    public Element getSingleElement(final Element element, final String tagName) {
        return (Element)element.getElementsByTagNameNS("http://redisson.org/schema/redisson", tagName).item(0);
    }
}
