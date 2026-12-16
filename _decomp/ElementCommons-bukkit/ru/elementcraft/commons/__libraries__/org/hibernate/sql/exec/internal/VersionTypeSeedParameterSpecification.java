// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.ExecutionContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBindings;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityVersionMapping;

public class VersionTypeSeedParameterSpecification extends AbstractJdbcParameter
{
    private final EntityVersionMapping versionMapping;
    
    public VersionTypeSeedParameterSpecification(final EntityVersionMapping versionMapping) {
        super(versionMapping.getJdbcMapping());
        this.versionMapping = versionMapping;
    }
    
    @Override
    public void bindParameterValue(final PreparedStatement statement, final int startPosition, final JdbcParameterBindings jdbcParamBindings, final ExecutionContext executionContext) throws SQLException {
        this.getJdbcMapping().getJdbcValueBinder().bind(statement, this.versionMapping.getJavaType().seed(this.versionMapping.getLength(), (this.versionMapping.getTemporalPrecision() != null) ? this.versionMapping.getTemporalPrecision() : this.versionMapping.getPrecision(), this.versionMapping.getScale(), executionContext.getSession()), startPosition, executionContext.getSession());
    }
}
