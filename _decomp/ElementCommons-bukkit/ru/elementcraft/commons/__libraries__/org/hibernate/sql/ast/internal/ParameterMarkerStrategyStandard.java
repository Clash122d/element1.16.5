// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.ParameterMarkerStrategy;

public class ParameterMarkerStrategyStandard implements ParameterMarkerStrategy
{
    public static final ParameterMarkerStrategyStandard INSTANCE;
    
    @Override
    public String createMarker(final int position, final JdbcType jdbcType) {
        return "?";
    }
    
    public static boolean isStandardRenderer(final ParameterMarkerStrategy check) {
        return check == null || ParameterMarkerStrategyStandard.class.equals(check.getClass());
    }
    
    static {
        INSTANCE = new ParameterMarkerStrategyStandard();
    }
}
