// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.procedure.spi.ProcedureParameterImplementor;
import java.util.List;

public interface ProcedureParameterMetadataImplementor extends ParameterMetadataImplementor
{
    List<? extends ProcedureParameterImplementor<?>> getRegistrationsAsList();
}
