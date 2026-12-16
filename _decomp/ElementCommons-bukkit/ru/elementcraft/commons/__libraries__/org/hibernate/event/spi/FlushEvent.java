// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.event.spi;

public class FlushEvent extends AbstractEvent
{
    private int numberOfEntitiesProcessed;
    private int numberOfCollectionsProcessed;
    
    public FlushEvent(final EventSource source) {
        super(source);
    }
    
    public int getNumberOfEntitiesProcessed() {
        return this.numberOfEntitiesProcessed;
    }
    
    public void setNumberOfEntitiesProcessed(final int numberOfEntitiesProcessed) {
        this.numberOfEntitiesProcessed = numberOfEntitiesProcessed;
    }
    
    public int getNumberOfCollectionsProcessed() {
        return this.numberOfCollectionsProcessed;
    }
    
    public void setNumberOfCollectionsProcessed(final int numberOfCollectionsProcessed) {
        this.numberOfCollectionsProcessed = numberOfCollectionsProcessed;
    }
}
