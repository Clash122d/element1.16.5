// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.result;

public class ResultWithGeneratedKeys
{
    private final long updateCount;
    
    public static ResultWithGeneratedKeys of(final long n) {
        return new ResultWithGeneratedKeys(n);
    }
    
    ResultWithGeneratedKeys(final long updateCount) {
        this.updateCount = updateCount;
    }
    
    public ResultInterface getGeneratedKeys() {
        return null;
    }
    
    public long getUpdateCount() {
        return this.updateCount;
    }
    
    public static final class WithKeys extends ResultWithGeneratedKeys
    {
        private final ResultInterface generatedKeys;
        
        public WithKeys(final long n, final ResultInterface generatedKeys) {
            super(n);
            this.generatedKeys = generatedKeys;
        }
        
        @Override
        public ResultInterface getGeneratedKeys() {
            return this.generatedKeys;
        }
    }
}
