// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.report;

public class HierarchyObjectReport extends ShallowObjectReport
{
    public HierarchyObjectReport(final String title, final Object object) {
        super(title, object);
        Class<?> type = object.getClass();
        while ((type = type.getSuperclass()) != null) {
            this.scanClass(object, type);
        }
    }
}
