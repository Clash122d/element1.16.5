// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform;

import java.io.Serializable;
import java.util.List;

interface ColumnAndFormulaSource
{
    String getColumnAttribute();
    
    String getFormulaAttribute();
    
    List<Serializable> getColumnOrFormula();
    
    SourceColumnAdapter wrap(final Serializable p0);
}
