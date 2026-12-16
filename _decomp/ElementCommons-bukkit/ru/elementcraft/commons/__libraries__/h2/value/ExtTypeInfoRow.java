// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.value;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.h2.util.ParserUtil;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.h2.message.DbException;
import java.util.LinkedHashMap;

public final class ExtTypeInfoRow extends ExtTypeInfo
{
    private final LinkedHashMap<String, TypeInfo> fields;
    private int hash;
    
    public ExtTypeInfoRow(final Typed[] array) {
        this(array, array.length);
    }
    
    public ExtTypeInfoRow(final Typed[] array, final int n) {
        if (n > 16384) {
            throw DbException.get(54011, "16384");
        }
        final LinkedHashMap fields = new LinkedHashMap((int)Math.ceil(n / 0.75));
        int i = 0;
        while (i < n) {
            fields.put("C" + ++i, array[i].getType());
        }
        this.fields = fields;
    }
    
    public ExtTypeInfoRow(final LinkedHashMap<String, TypeInfo> fields) {
        if (fields.size() > 16384) {
            throw DbException.get(54011, "16384");
        }
        this.fields = fields;
    }
    
    public Set<Map.Entry<String, TypeInfo>> getFields() {
        return this.fields.entrySet();
    }
    
    @Override
    public StringBuilder getSQL(final StringBuilder sb, final int n) {
        sb.append('(');
        int n2 = 0;
        for (final Map.Entry entry : this.fields.entrySet()) {
            if (n2 != 0) {
                sb.append(", ");
            }
            n2 = 1;
            ParserUtil.quoteIdentifier(sb, (String)entry.getKey(), n).append(' ');
            ((TypeInfo)entry.getValue()).getSQL(sb, n);
        }
        return sb.append(')');
    }
    
    @Override
    public int hashCode() {
        final int hash = this.hash;
        if (hash != 0) {
            return hash;
        }
        int hash2 = 67378403;
        for (final Map.Entry entry : this.fields.entrySet()) {
            hash2 = (hash2 * 31 + ((String)entry.getKey()).hashCode()) * 37 + ((TypeInfo)entry.getValue()).hashCode();
        }
        return this.hash = hash2;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o.getClass() != ExtTypeInfoRow.class) {
            return false;
        }
        final LinkedHashMap<String, TypeInfo> fields = ((ExtTypeInfoRow)o).fields;
        if (this.fields.size() != fields.size()) {
            return false;
        }
        final Iterator<Map.Entry<String, TypeInfo>> iterator = this.fields.entrySet().iterator();
        final Iterator<Map.Entry<String, TypeInfo>> iterator2 = fields.entrySet().iterator();
        while (iterator.hasNext()) {
            final Map.Entry entry = iterator.next();
            final Map.Entry entry2 = iterator2.next();
            if (!((String)entry.getKey()).equals(entry2.getKey()) || !((TypeInfo)entry.getValue()).equals(entry2.getValue())) {
                return false;
            }
        }
        return true;
    }
}
