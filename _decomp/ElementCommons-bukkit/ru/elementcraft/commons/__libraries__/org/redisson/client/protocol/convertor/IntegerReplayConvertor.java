// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

public class IntegerReplayConvertor implements Convertor<Integer>
{
    private Integer nullValue;
    
    public IntegerReplayConvertor() {
    }
    
    public IntegerReplayConvertor(final Integer nullValue) {
        this.nullValue = nullValue;
    }
    
    @Override
    public Integer convert(final Object obj) {
        if (obj == null) {
            return this.nullValue;
        }
        return ((Long)obj).intValue();
    }
}
