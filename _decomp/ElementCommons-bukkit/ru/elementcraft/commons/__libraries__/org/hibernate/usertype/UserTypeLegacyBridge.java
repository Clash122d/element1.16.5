// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.usertype;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfigurationAware;

public class UserTypeLegacyBridge extends BaseUserTypeSupport<Object> implements ParameterizedType, TypeConfigurationAware
{
    public static final String TYPE_NAME_PARAM_KEY = "hbm-type-name";
    private TypeConfiguration typeConfiguration;
    private String hbmStyleTypeName;
    
    public UserTypeLegacyBridge() {
    }
    
    public UserTypeLegacyBridge(final String hbmStyleTypeName) {
        this.hbmStyleTypeName = hbmStyleTypeName;
    }
    
    @Override
    public TypeConfiguration getTypeConfiguration() {
        return this.typeConfiguration;
    }
    
    @Override
    public void setTypeConfiguration(final TypeConfiguration typeConfiguration) {
        this.typeConfiguration = typeConfiguration;
    }
    
    @Override
    public void setParameterValues(final Properties parameters) {
        if (this.hbmStyleTypeName != null) {
            return;
        }
        this.hbmStyleTypeName = parameters.getProperty("hbm-type-name");
        if (this.hbmStyleTypeName == null) {
            throw new MappingException("Missing `@Parameter` for `hbm-type-name`");
        }
    }
    
    @Override
    protected void resolve(final BiConsumer resolutionConsumer) {
        assert this.typeConfiguration != null;
        final BasicType<Object> registeredType = this.typeConfiguration.getBasicTypeRegistry().getRegisteredType(this.hbmStyleTypeName);
        resolutionConsumer.accept(registeredType.getJavaTypeDescriptor(), registeredType.getJdbcType());
    }
}
