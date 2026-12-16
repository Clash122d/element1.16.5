// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.transform;

interface ColumnAndFormulaTarget
{
    TargetColumnAdapter makeColumnAdapter(final ColumnDefaults p0);
    
    void addColumn(final TargetColumnAdapter p0);
    
    void addFormula(final String p0);
}
