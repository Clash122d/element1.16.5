// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

import java.util.Collections;
import java.util.List;

public abstract class PluralAttributeInfoPrimitiveArrayAdapter extends JaxbHbmToolingHintContainer implements PluralAttributeInfo
{
    @Override
    public boolean isInverse() {
        return false;
    }
    
    @Override
    public JaxbHbmLazyWithExtraEnum getLazy() {
        return JaxbHbmLazyWithExtraEnum.FALSE;
    }
    
    @Override
    public JaxbHbmOneToManyCollectionElementType getOneToMany() {
        return null;
    }
    
    @Override
    public JaxbHbmCompositeCollectionElementType getCompositeElement() {
        return null;
    }
    
    @Override
    public JaxbHbmManyToManyCollectionElementType getManyToMany() {
        return null;
    }
    
    @Override
    public JaxbHbmManyToAnyCollectionElementType getManyToAny() {
        return null;
    }
    
    @Override
    public List<JaxbHbmFilterType> getFilter() {
        return Collections.emptyList();
    }
    
    @Override
    public String getCascade() {
        return null;
    }
}
