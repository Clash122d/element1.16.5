// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol.convertor;

public class BooleanNumberReplayConvertor implements Convertor<Boolean>
{
    private long number;
    
    public BooleanNumberReplayConvertor(final long number) {
        this.number = number;
    }
    
    @Override
    public Boolean convert(final Object obj) {
        return (long)obj != this.number;
    }
}
