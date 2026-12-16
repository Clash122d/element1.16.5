// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcParameterBinder;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ParameterMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.OutputableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.exec.spi.JdbcCallFunctionReturn;

public class JdbcCallFunctionReturnImpl extends JdbcCallParameterRegistrationImpl implements JdbcCallFunctionReturn
{
    public JdbcCallFunctionReturnImpl(final OutputableType<?> ormType, final JdbcCallParameterExtractorImpl<?> parameterExtractor, final JdbcCallRefCursorExtractorImpl refCursorExtractor) {
        super(null, 1, (refCursorExtractor == null) ? ParameterMode.OUT : ParameterMode.REF_CURSOR, ormType, null, parameterExtractor, refCursorExtractor);
    }
}
