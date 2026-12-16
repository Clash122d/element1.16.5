// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.sequence;

public final class HANASequenceSupport extends NextvalSequenceSupport
{
    public static final SequenceSupport INSTANCE;
    
    @Override
    public String getFromDual() {
        return " from sys.dummy";
    }
    
    @Override
    public boolean sometimesNeedsStartingValue() {
        return true;
    }
    
    static {
        INSTANCE = new HANASequenceSupport();
    }
}
