// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.internal.hbm;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.log.DeprecationLogger;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmLazyEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmLazyWithNoProxyEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmOuterJoinEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi.JaxbHbmFetchStyleEnum;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.spi.MappingDefaults;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchStyle;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.FetchTiming;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi.FetchCharacteristicsSingularAssociation;

public class FetchCharacteristicsSingularAssociationImpl implements FetchCharacteristicsSingularAssociation
{
    private final FetchTiming fetchTiming;
    private final FetchStyle fetchStyle;
    private final boolean unwrapProxies;
    
    private FetchCharacteristicsSingularAssociationImpl(final FetchTiming fetchTiming, final FetchStyle fetchStyle, final boolean unwrapProxies) {
        this.fetchTiming = fetchTiming;
        this.fetchStyle = fetchStyle;
        this.unwrapProxies = unwrapProxies;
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
    public boolean isUnwrapProxies() {
        return this.unwrapProxies;
    }
    
    public static FetchCharacteristicsSingularAssociationImpl interpretManyToOne(final MappingDefaults mappingDefaults, final JaxbHbmFetchStyleEnum fetchMapping, final JaxbHbmOuterJoinEnum outerJoinMapping, final JaxbHbmLazyWithNoProxyEnum lazyMapping) {
        final Builder builder = new Builder(mappingDefaults);
        if (fetchMapping == null) {
            if (outerJoinMapping == null) {
                builder.setFetchStyle(FetchStyle.SELECT);
            }
            else {
                switch (outerJoinMapping) {
                    case TRUE: {
                        builder.setFetchStyle(FetchStyle.JOIN);
                        break;
                    }
                    default: {
                        builder.setFetchStyle(FetchStyle.SELECT);
                        break;
                    }
                }
            }
        }
        else if (fetchMapping == JaxbHbmFetchStyleEnum.JOIN) {
            builder.setFetchStyle(FetchStyle.JOIN);
        }
        else {
            builder.setFetchStyle(FetchStyle.SELECT);
        }
        if (lazyMapping != null) {
            if (lazyMapping == JaxbHbmLazyWithNoProxyEnum.NO_PROXY) {
                builder.setFetchTiming(FetchTiming.DELAYED);
                builder.setUnwrapProxies(true);
            }
            else if (lazyMapping == JaxbHbmLazyWithNoProxyEnum.PROXY) {
                builder.setFetchTiming(FetchTiming.DELAYED);
            }
            else if (lazyMapping == JaxbHbmLazyWithNoProxyEnum.FALSE) {
                builder.setFetchTiming(FetchTiming.IMMEDIATE);
            }
        }
        return builder.createFetchCharacteristics();
    }
    
    public static FetchCharacteristicsSingularAssociationImpl interpretManyToManyElement(final MappingDefaults mappingDefaults, final JaxbHbmFetchStyleEnum fetchMapping, final JaxbHbmOuterJoinEnum outerJoinMapping, final JaxbHbmLazyEnum lazyMapping) {
        final Builder builder = new Builder(mappingDefaults);
        if (fetchMapping == null) {
            if (outerJoinMapping == null) {
                builder.setFetchTiming(FetchTiming.IMMEDIATE);
                builder.setFetchStyle(FetchStyle.JOIN);
            }
            else {
                DeprecationLogger.DEPRECATION_LOGGER.deprecatedManyToManyOuterJoin();
                builder.setFetchTiming(FetchTiming.IMMEDIATE);
                builder.setFetchStyle(FetchStyle.JOIN);
            }
        }
        else {
            DeprecationLogger.DEPRECATION_LOGGER.deprecatedManyToManyFetch();
            builder.setFetchTiming(FetchTiming.IMMEDIATE);
            builder.setFetchStyle(FetchStyle.JOIN);
        }
        if (lazyMapping != null && lazyMapping == JaxbHbmLazyEnum.FALSE) {
            builder.setFetchTiming(FetchTiming.IMMEDIATE);
        }
        return builder.createFetchCharacteristics();
    }
    
    public static FetchCharacteristicsSingularAssociationImpl interpretOneToOne(final MappingDefaults mappingDefaults, final JaxbHbmFetchStyleEnum fetchMapping, final JaxbHbmOuterJoinEnum outerJoinMapping, final JaxbHbmLazyWithNoProxyEnum lazyMapping, final boolean constrained) {
        final Builder builder = new Builder(mappingDefaults);
        if (fetchMapping == null) {
            if (outerJoinMapping == null) {
                if (!constrained) {
                    builder.setFetchTiming(FetchTiming.IMMEDIATE);
                    builder.setFetchStyle(FetchStyle.JOIN);
                }
                else {
                    builder.setFetchStyle(FetchStyle.SELECT);
                }
            }
            else {
                switch (outerJoinMapping) {
                    case TRUE: {
                        builder.setFetchStyle(FetchStyle.JOIN);
                        break;
                    }
                    default: {
                        builder.setFetchStyle(FetchStyle.SELECT);
                        break;
                    }
                }
            }
        }
        else if (fetchMapping == JaxbHbmFetchStyleEnum.JOIN) {
            builder.setFetchStyle(FetchStyle.JOIN);
        }
        else {
            builder.setFetchStyle(FetchStyle.SELECT);
        }
        if (lazyMapping != null) {
            if (lazyMapping == JaxbHbmLazyWithNoProxyEnum.NO_PROXY) {
                builder.setFetchTiming(FetchTiming.DELAYED);
                builder.setUnwrapProxies(true);
            }
            else if (lazyMapping == JaxbHbmLazyWithNoProxyEnum.PROXY) {
                builder.setFetchTiming(FetchTiming.DELAYED);
            }
            else if (lazyMapping == JaxbHbmLazyWithNoProxyEnum.FALSE) {
                builder.setFetchTiming(FetchTiming.IMMEDIATE);
            }
        }
        return builder.createFetchCharacteristics();
    }
    
    public static class Builder
    {
        private FetchTiming fetchTiming;
        private FetchStyle fetchStyle;
        private boolean unwrapProxies;
        
        public Builder(final MappingDefaults mappingDefaults) {
            this.fetchTiming = FetchTiming.DELAYED;
            this.fetchStyle = FetchStyle.SELECT;
        }
        
        public Builder setFetchTiming(final FetchTiming fetchTiming) {
            this.fetchTiming = fetchTiming;
            return this;
        }
        
        public Builder setFetchStyle(final FetchStyle fetchStyle) {
            this.fetchStyle = fetchStyle;
            return this;
        }
        
        public Builder setUnwrapProxies(final boolean unwrapProxies) {
            this.unwrapProxies = unwrapProxies;
            return this;
        }
        
        public FetchCharacteristicsSingularAssociationImpl createFetchCharacteristics() {
            return new FetchCharacteristicsSingularAssociationImpl(this.fetchTiming, this.fetchStyle, this.unwrapProxies);
        }
    }
}
