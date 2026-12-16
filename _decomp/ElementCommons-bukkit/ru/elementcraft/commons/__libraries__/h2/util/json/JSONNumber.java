// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

import java.math.BigDecimal;

public class JSONNumber extends JSONValue
{
    private final BigDecimal value;
    
    JSONNumber(final BigDecimal value) {
        this.value = value;
    }
    
    @Override
    public void addTo(final JSONTarget<?> jsonTarget) {
        jsonTarget.valueNumber(this.value);
    }
    
    public BigDecimal getBigDecimal() {
        return this.value;
    }
}
