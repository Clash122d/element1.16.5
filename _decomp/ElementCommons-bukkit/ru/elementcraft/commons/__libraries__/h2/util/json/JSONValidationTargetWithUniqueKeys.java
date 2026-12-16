// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

import java.math.BigDecimal;
import java.util.List;
import java.util.Collections;
import java.util.HashSet;
import java.util.ArrayDeque;

public final class JSONValidationTargetWithUniqueKeys extends JSONValidationTarget
{
    private final ArrayDeque<Object> stack;
    private final ArrayDeque<String> names;
    private boolean needSeparator;
    private String memberName;
    private JSONItemType type;
    
    public JSONValidationTargetWithUniqueKeys() {
        this.stack = new ArrayDeque<Object>();
        this.names = new ArrayDeque<String>();
    }
    
    @Override
    public void startObject() {
        this.beforeValue();
        this.names.push((this.memberName != null) ? this.memberName : "");
        this.memberName = null;
        this.stack.push(new HashSet());
    }
    
    @Override
    public void endObject() {
        if (this.memberName != null) {
            throw new IllegalStateException();
        }
        if (!(this.stack.poll() instanceof HashSet)) {
            throw new IllegalStateException();
        }
        this.memberName = this.names.pop();
        this.afterValue(JSONItemType.OBJECT);
    }
    
    @Override
    public void startArray() {
        this.beforeValue();
        this.names.push((this.memberName != null) ? this.memberName : "");
        this.memberName = null;
        this.stack.push(Collections.emptyList());
    }
    
    @Override
    public void endArray() {
        if (!(this.stack.poll() instanceof List)) {
            throw new IllegalStateException();
        }
        this.memberName = this.names.pop();
        this.afterValue(JSONItemType.ARRAY);
    }
    
    @Override
    public void member(final String memberName) {
        if (this.memberName != null || !(this.stack.peek() instanceof HashSet)) {
            throw new IllegalStateException();
        }
        this.memberName = memberName;
        this.beforeValue();
    }
    
    @Override
    public void valueNull() {
        this.beforeValue();
        this.afterValue(JSONItemType.SCALAR);
    }
    
    @Override
    public void valueFalse() {
        this.beforeValue();
        this.afterValue(JSONItemType.SCALAR);
    }
    
    @Override
    public void valueTrue() {
        this.beforeValue();
        this.afterValue(JSONItemType.SCALAR);
    }
    
    @Override
    public void valueNumber(final BigDecimal bigDecimal) {
        this.beforeValue();
        this.afterValue(JSONItemType.SCALAR);
    }
    
    @Override
    public void valueString(final String s) {
        this.beforeValue();
        this.afterValue(JSONItemType.SCALAR);
    }
    
    private void beforeValue() {
        if (this.memberName == null && this.stack.peek() instanceof HashSet) {
            throw new IllegalStateException();
        }
        if (this.needSeparator) {
            if (this.stack.isEmpty()) {
                throw new IllegalStateException();
            }
            this.needSeparator = false;
        }
    }
    
    private void afterValue(final JSONItemType type) {
        final HashSet peek = this.stack.peek();
        if (peek == null) {
            this.type = type;
        }
        else if (peek instanceof HashSet && !peek.add(this.memberName)) {
            throw new IllegalStateException();
        }
        this.needSeparator = true;
        this.memberName = null;
    }
    
    @Override
    public boolean isPropertyExpected() {
        return this.memberName == null && this.stack.peek() instanceof HashSet;
    }
    
    @Override
    public boolean isValueSeparatorExpected() {
        return this.needSeparator;
    }
    
    @Override
    public JSONItemType getResult() {
        if (!this.stack.isEmpty() || this.type == null) {
            throw new IllegalStateException();
        }
        return this.type;
    }
}
