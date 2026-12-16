// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.jaxb.hbm.spi;

public abstract class PluralAttributeInfoIdBagAdapter extends JaxbHbmToolingHintContainer implements PluralAttributeInfo
{
    @Override
    public JaxbHbmOneToManyCollectionElementType getOneToMany() {
        return null;
    }
    
    @Override
    public boolean isInverse() {
        return false;
    }
}
