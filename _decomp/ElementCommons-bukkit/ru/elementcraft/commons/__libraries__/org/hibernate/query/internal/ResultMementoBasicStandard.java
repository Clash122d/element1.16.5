// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilder;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBean;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CustomType;
import ru.elementcraft.commons.__libraries__.org.hibernate.usertype.UserType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.CompleteResultBuilderBasicValuedConverted;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.internal.ConverterHelper;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.resource.beans.spi.ManagedBeanRegistry;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.AttributeConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.complete.CompleteResultBuilderBasicValuedStandard;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ColumnResult;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.results.ResultBuilderBasicValued;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.named.ResultMementoBasic;

public class ResultMementoBasicStandard implements ResultMementoBasic
{
    public final String explicitColumnName;
    private final ResultBuilderBasicValued builder;
    
    public ResultMementoBasicStandard(final ColumnResult definition, final ResultSetMappingResolutionContext context) {
        this.explicitColumnName = definition.name();
        final SessionFactoryImplementor sessionFactory = context.getSessionFactory();
        final TypeConfiguration typeConfiguration = sessionFactory.getTypeConfiguration();
        final Class<?> definedType = definition.type();
        if (Void.TYPE == definedType) {
            this.builder = new CompleteResultBuilderBasicValuedStandard(this.explicitColumnName, null, null);
        }
        else if (AttributeConverter.class.isAssignableFrom(definedType)) {
            final Class<? extends AttributeConverter<?, ?>> converterClass = (Class<? extends AttributeConverter<?, ?>>)definedType;
            final ManagedBean<? extends AttributeConverter<?, ?>> converterBean = sessionFactory.getServiceRegistry().requireService(ManagedBeanRegistry.class).getBean(converterClass);
            final JavaType<? extends AttributeConverter<?, ?>> converterJtd = typeConfiguration.getJavaTypeRegistry().getDescriptor(converterClass);
            final ParameterizedType parameterizedType = ConverterHelper.extractAttributeConverterParameterizedType(converterBean.getBeanClass());
            this.builder = new CompleteResultBuilderBasicValuedConverted<Object, Object>(this.explicitColumnName, converterBean, converterJtd, this.determineDomainJavaType(parameterizedType, typeConfiguration.getJavaTypeRegistry()), this.resolveUnderlyingMapping(parameterizedType, typeConfiguration));
        }
        else {
            final BasicType<Object> registeredBasicType = typeConfiguration.getBasicTypeRegistry().getRegisteredType(definition.type().getName());
            BasicType<?> explicitType;
            JavaType<?> explicitJavaType;
            if (registeredBasicType != null) {
                explicitType = registeredBasicType;
                explicitJavaType = registeredBasicType.getJavaTypeDescriptor();
            }
            else {
                final JavaTypeRegistry jtdRegistry = typeConfiguration.getJavaTypeRegistry();
                final JavaType<Object> registeredJtd = jtdRegistry.getDescriptor(definition.type());
                final ManagedBeanRegistry beanRegistry = sessionFactory.getServiceRegistry().requireService(ManagedBeanRegistry.class);
                if (BasicType.class.isAssignableFrom(registeredJtd.getJavaTypeClass())) {
                    final ManagedBean<BasicType<?>> typeBean = beanRegistry.getBean(registeredJtd.getJavaTypeClass());
                    explicitType = typeBean.getBeanInstance();
                    explicitJavaType = explicitType.getJavaTypeDescriptor();
                }
                else if (UserType.class.isAssignableFrom(registeredJtd.getJavaTypeClass())) {
                    final ManagedBean<UserType<?>> userTypeBean = beanRegistry.getBean(registeredJtd.getJavaTypeClass());
                    explicitType = new CustomType<Object>(userTypeBean.getBeanInstance(), typeConfiguration);
                    explicitJavaType = explicitType.getJavaTypeDescriptor();
                }
                else {
                    explicitType = null;
                    explicitJavaType = jtdRegistry.getDescriptor(definition.type());
                }
            }
            this.builder = new CompleteResultBuilderBasicValuedStandard(this.explicitColumnName, explicitType, explicitJavaType);
        }
    }
    
    private BasicJavaType<?> determineDomainJavaType(final ParameterizedType parameterizedType, final JavaTypeRegistry jtdRegistry) {
        final Type[] typeParameters = parameterizedType.getActualTypeArguments();
        final Type domainTypeType = typeParameters[0];
        final Class<?> domainClass = (Class<?>)domainTypeType;
        return (BasicJavaType)jtdRegistry.getDescriptor(domainClass);
    }
    
    private BasicValuedMapping resolveUnderlyingMapping(final ParameterizedType parameterizedType, final TypeConfiguration typeConfiguration) {
        final Type[] typeParameters = parameterizedType.getActualTypeArguments();
        return typeConfiguration.standardBasicTypeForJavaType((Class<Object>)typeParameters[1]);
    }
    
    public ResultMementoBasicStandard(final String explicitColumnName, final BasicType<?> explicitType, final ResultSetMappingResolutionContext context) {
        this.explicitColumnName = explicitColumnName;
        this.builder = new CompleteResultBuilderBasicValuedStandard(explicitColumnName, explicitType, (explicitType != null) ? explicitType.getJavaTypeDescriptor() : null);
    }
    
    @Override
    public ResultBuilderBasicValued resolve(final Consumer<String> querySpaceConsumer, final ResultSetMappingResolutionContext context) {
        return this.builder;
    }
}
