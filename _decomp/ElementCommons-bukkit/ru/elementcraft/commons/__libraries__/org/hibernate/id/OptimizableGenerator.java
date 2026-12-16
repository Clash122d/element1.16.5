// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced.Optimizer;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.ExportableProducer;
import ru.elementcraft.commons.__libraries__.org.hibernate.id.factory.spi.StandardGenerator;

public interface OptimizableGenerator extends IdentifierGenerator, StandardGenerator, ExportableProducer
{
    public static final String IMPLICIT_NAME_BASE = "implicit_name_base";
    public static final String INITIAL_PARAM = "initial_value";
    public static final int DEFAULT_INITIAL_VALUE = 1;
    public static final String INCREMENT_PARAM = "increment_size";
    public static final int DEFAULT_INCREMENT_SIZE = 50;
    public static final String OPT_PARAM = "optimizer";
    
    Optimizer getOptimizer();
}
