// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.datatype.jsr310.deser.key;

@Deprecated
public class YearMothKeyDeserializer extends YearMonthKeyDeserializer
{
    public static final YearMothKeyDeserializer INSTANCE;
    
    private YearMothKeyDeserializer() {
    }
    
    static {
        INSTANCE = new YearMothKeyDeserializer();
    }
}
