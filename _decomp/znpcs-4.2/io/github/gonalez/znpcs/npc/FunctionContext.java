// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc;

public interface FunctionContext
{
    NPC getNPC();
    
    public static class DefaultContext implements FunctionContext
    {
        private final NPC npc;
        
        public DefaultContext(final NPC npc) {
            this.npc = npc;
        }
        
        @Override
        public NPC getNPC() {
            return this.npc;
        }
    }
    
    public static class ContextWithValue extends DefaultContext implements WithValue
    {
        private final String value;
        
        public ContextWithValue(final NPC npc, final String value) {
            super(npc);
            this.value = value;
        }
        
        @Override
        public String getValue() {
            return this.value;
        }
    }
    
    public interface WithValue extends FunctionContext
    {
        String getValue();
    }
}
