// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.db.kernel.util;

import java.util.HashMap;
import java.util.Map;

public class InsertBuilder
{
    private final Map<String, Object> values;
    private final String table;
    
    public InsertBuilder(final String table) {
        this.values = new HashMap<String, Object>();
        this.table = table;
    }
    
    public void add(final String colum, final Object value) {
        this.values.put(colum, value);
    }
    
    public String build() {
        if (this.values.isEmpty()) {
            throw new IllegalStateException("values is empty!");
        }
        final StringBuilder sql = new StringBuilder("INSERT INTO ");
        sql.append(this.table).append(" (");
        final StringBuilder values = new StringBuilder(" VALUES(");
        this.values.forEach((k, v) -> {
            if (k.contains("'") || k.contains("\\") || k.contains("\"")) {
                sql.append(this.quoteAndEscape(k));
            }
            else {
                sql.append(k);
            }
            sql.append(",");
            if (v instanceof final String s) {
                values.append(this.quoteAndEscape(s));
            }
            else {
                values.append(v);
            }
            values.append(",");
            return;
        });
        sql.setLength();
        values.setLength();
        sql.append(")").append((CharSequence)values).append(")");
        return sql.toString();
    }
    
    public String quoteAndEscape(final String raw) {
        final StringBuilder sb = new StringBuilder(" ");
        int x = 0;
        for (int i = 0; i < raw.length(); ++i) {
            final char c = raw.charAt(i);
            if (c == '\\') {
                sb.append('\\');
            }
            else if (c == '\"' || c == '\'') {
                if (x == 0) {
                    x = ((c == '\"') ? 39 : 34);
                }
                if (x == c) {
                    sb.append('\\');
                }
            }
            sb.append(c);
        }
        if (x == 0) {
            x = 39;
        }
        sb.setCharAt();
        sb.append((char)x);
        return sb.toString();
    }
}
