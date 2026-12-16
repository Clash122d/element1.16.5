// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmLazyWithExtraEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmOuterJoinEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFetchStyleWithSubselectEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MappingDefaults;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.FetchCharacteristicsPluralAttribute;

public class FetchCharacteristicsPluralAttributeImpl implements FetchCharacteristicsPluralAttribute
{
    private final FetchTiming fetchTiming;
    private final FetchStyle fetchStyle;
    private final Integer batchSize;
    private boolean extraLazy;
    
    public FetchCharacteristicsPluralAttributeImpl(final FetchTiming fetchTiming, final FetchStyle fetchStyle, final Integer batchSize, final boolean extraLazy) {
        this.fetchTiming = fetchTiming;
        this.fetchStyle = fetchStyle;
        this.batchSize = batchSize;
        this.extraLazy = extraLazy;
    }
    
    @Override
    public FetchTiming getFetchTiming() {
        return this.fetchTiming;
    }
    
    @Override
    public FetchStyle getFetchStyle() {
        return this.fetchStyle;
    }
    
    @Override
    public Integer getBatchSize() {
        return this.batchSize;
    }
    
    @Override
    public boolean isExtraLazy() {
        return this.getFetchTiming() == FetchTiming.DELAYED && this.extraLazy;
    }
    
    public static FetchCharacteristicsPluralAttributeImpl interpret(final MappingDefaults mappingDefaults, final JaxbHbmFetchStyleWithSubselectEnum fetch, final JaxbHbmOuterJoinEnum outerJoin, final JaxbHbmLazyWithExtraEnum lazy, final int batchSize) {
        final Builder builder = new Builder(mappingDefaults);
        if (fetch == null) {
            if (outerJoin != null) {
                if (outerJoin == JaxbHbmOuterJoinEnum.TRUE) {
                    builder.setFetchStyle(FetchStyle.JOIN);
                }
            }
        }
        else if (fetch == JaxbHbmFetchStyleWithSubselectEnum.SUBSELECT) {
            builder.setFetchStyle(FetchStyle.SUBSELECT);
        }
        else if (fetch == JaxbHbmFetchStyleWithSubselectEnum.JOIN) {
            builder.setFetchStyle(FetchStyle.JOIN);
        }
        if (lazy != null) {
            if (lazy == JaxbHbmLazyWithExtraEnum.TRUE) {
                builder.setFetchTiming(FetchTiming.DELAYED);
            }
            else if (lazy == JaxbHbmLazyWithExtraEnum.FALSE) {
                builder.setFetchTiming(FetchTiming.IMMEDIATE);
            }
            else if (lazy == JaxbHbmLazyWithExtraEnum.EXTRA) {
                builder.setFetchTiming(FetchTiming.DELAYED);
                builder.setExtraLazy(true);
            }
        }
        builder.setBatchSize(batchSize);
        if (batchSize > 0 && (builder.fetchStyle == FetchStyle.JOIN || builder.fetchStyle == FetchStyle.SELECT)) {
            builder.setFetchStyle(FetchStyle.BATCH);
        }
        return builder.createPluralAttributeFetchCharacteristics();
    }
    
    public static class Builder
    {
        private FetchTiming fetchTiming;
        private FetchStyle fetchStyle;
        private Integer batchSize;
        private boolean extraLazy;
        
        public Builder(final MappingDefaults mappingDefaults) {
            this.setFetchStyle(FetchStyle.SELECT);
            if (mappingDefaults.areCollectionsImplicitlyLazy()) {
                this.setFetchTiming(FetchTiming.DELAYED);
            }
            else {
                this.setFetchTiming(FetchTiming.IMMEDIATE);
            }
        }
        
        public Builder setFetchTiming(final FetchTiming fetchTiming) {
            this.fetchTiming = fetchTiming;
            return this;
        }
        
        public Builder setFetchStyle(final FetchStyle fetchStyle) {
            this.fetchStyle = fetchStyle;
            return this;
        }
        
        public Builder setBatchSize(final Integer batchSize) {
            this.batchSize = batchSize;
            return this;
        }
        
        public void setExtraLazy(final boolean extraLazy) {
            this.extraLazy = extraLazy;
        }
        
        public FetchCharacteristicsPluralAttributeImpl createPluralAttributeFetchCharacteristics() {
            return new FetchCharacteristicsPluralAttributeImpl(this.fetchTiming, this.fetchStyle, this.batchSize, this.extraLazy);
        }
    }
}
