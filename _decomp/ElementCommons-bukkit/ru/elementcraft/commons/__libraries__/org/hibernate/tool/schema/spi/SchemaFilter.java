// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Sequence;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Table;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.Namespace;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SchemaFilter
{
    public static final SchemaFilter ALL = new SchemaFilter() {
        @Override
        public boolean includeNamespace(final Namespace namespace) {
            return true;
        }
        
        @Override
        public boolean includeTable(final Table table) {
            return true;
        }
        
        @Override
        public boolean includeSequence(final Sequence sequence) {
            return true;
        }
    };
    
    boolean includeNamespace(final Namespace p0);
    
    boolean includeTable(final Table p0);
    
    boolean includeSequence(final Sequence p0);
}
