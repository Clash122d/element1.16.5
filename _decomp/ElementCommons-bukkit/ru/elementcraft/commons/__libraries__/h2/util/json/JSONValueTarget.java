// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

import java.math.BigDecimal;
import java.util.ArrayDeque;

public final class JSONValueTarget extends JSONTarget<JSONValue>
{
    private final ArrayDeque<JSONValue> stack;
    private final ArrayDeque<String> names;
    private boolean needSeparator;
    private String memberName;
    private JSONValue result;
    
    public JSONValueTarget() {
        this.stack = new ArrayDeque<JSONValue>();
        this.names = new ArrayDeque<String>();
    }
    
    @Override
    public void startObject() {
        this.beforeValue();
        this.names.push((this.memberName != null) ? this.memberName : "");
        this.memberName = null;
        this.stack.push(new JSONObject());
    }
    
    @Override
    public void endObject() {
        if (this.memberName != null) {
            throw new IllegalStateException();
        }
        final JSONValue jsonValue = this.stack.poll();
        if (!(jsonValue instanceof JSONObject)) {
            throw new IllegalStateException();
        }
        this.memberName = this.names.pop();
        this.afterValue(jsonValue);
    }
    
    @Override
    public void startArray() {
        this.beforeValue();
        this.names.push((this.memberName != null) ? this.memberName : "");
        this.memberName = null;
        this.stack.push(new JSONArray());
    }
    
    @Override
    public void endArray() {
        final JSONValue jsonValue = this.stack.poll();
        if (!(jsonValue instanceof JSONArray)) {
            throw new IllegalStateException();
        }
        this.memberName = this.names.pop();
        this.afterValue(jsonValue);
    }
    
    @Override
    public void member(final String memberName) {
        if (this.memberName != null || !(this.stack.peek() instanceof JSONObject)) {
            throw new IllegalStateException();
        }
        this.memberName = memberName;
        this.beforeValue();
    }
    
    @Override
    public void valueNull() {
        this.beforeValue();
        this.afterValue(JSONNull.NULL);
    }
    
    @Override
    public void valueFalse() {
        this.beforeValue();
        this.afterValue(JSONBoolean.FALSE);
    }
    
    @Override
    public void valueTrue() {
        this.beforeValue();
        this.afterValue(JSONBoolean.TRUE);
    }
    
    @Override
    public void valueNumber(final BigDecimal bigDecimal) {
        this.beforeValue();
        this.afterValue(new JSONNumber(bigDecimal));
    }
    
    @Override
    public void valueString(final String s) {
        this.beforeValue();
        this.afterValue(new JSONString(s));
    }
    
    private void beforeValue() {
        if (this.memberName == null && this.stack.peek() instanceof JSONObject) {
            throw new IllegalStateException();
        }
        if (this.needSeparator) {
            if (this.stack.isEmpty()) {
                throw new IllegalStateException();
            }
            this.needSeparator = false;
        }
    }
    
    private void afterValue(final JSONValue result) {
        final JSONValue jsonValue = this.stack.peek();
        if (jsonValue == null) {
            this.result = result;
        }
        else if (jsonValue instanceof JSONObject) {
            ((JSONObject)jsonValue).addMember(this.memberName, result);
        }
        else {
            ((JSONArray)jsonValue).addElement(result);
        }
        this.needSeparator = true;
        this.memberName = null;
    }
    
    @Override
    public boolean isPropertyExpected() {
        return this.memberName == null && this.stack.peek() instanceof JSONObject;
    }
    
    @Override
    public boolean isValueSeparatorExpected() {
        return this.needSeparator;
    }
    
    @Override
    public JSONValue getResult() {
        if (!this.stack.isEmpty() || this.result == null) {
            throw new IllegalStateException();
        }
        return this.result;
    }
}
