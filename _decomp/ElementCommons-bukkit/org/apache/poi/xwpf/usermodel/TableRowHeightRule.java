// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xwpf.usermodel;

import java.util.HashMap;
import java.util.Map;

public enum TableRowHeightRule
{
    AUTO(1), 
    EXACT(2), 
    AT_LEAST(3);
    
    private static Map<Integer, TableRowHeightRule> imap;
    private final int value;
    
    private TableRowHeightRule(final int val) {
        this.value = val;
    }
    
    public static TableRowHeightRule valueOf(final int type) {
        final TableRowHeightRule err = TableRowHeightRule.imap.get(type);
        if (err == null) {
            throw new IllegalArgumentException("Unknown table row height rule: " + type);
        }
        return err;
    }
    
    public int getValue() {
        return this.value;
    }
    
    static {
        TableRowHeightRule.imap = new HashMap<Integer, TableRowHeightRule>();
        for (final TableRowHeightRule p : values()) {
            TableRowHeightRule.imap.put(p.getValue(), p);
        }
    }
}
