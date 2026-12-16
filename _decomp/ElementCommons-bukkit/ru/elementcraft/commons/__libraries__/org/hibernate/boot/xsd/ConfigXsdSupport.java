// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.xsd;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class ConfigXsdSupport
{
    private static final XsdDescriptor[] xsdCache;
    
    public XsdDescriptor latestJpaDescriptor() {
        return getJPA31();
    }
    
    public static boolean shouldBeMappedToLatestJpaDescriptor(final String uri) {
        return getJPA10().getNamespaceUri().matches(uri);
    }
    
    public XsdDescriptor jpaXsd(final String version) {
        switch (version) {
            case "1.0": {
                return getJPA10();
            }
            case "2.0": {
                return getJPA20();
            }
            case "2.1": {
                return getJPA21();
            }
            case "2.2": {
                return getJPA22();
            }
            case "3.0": {
                return getJPA30();
            }
            case "3.1": {
                return getJPA31();
            }
            default: {
                throw new IllegalArgumentException("Unrecognized JPA persistence.xml XSD version : `" + version);
            }
        }
    }
    
    public static XsdDescriptor cfgXsd() {
        final int index = 0;
        synchronized (ConfigXsdSupport.xsdCache) {
            XsdDescriptor cfgXml = ConfigXsdSupport.xsdCache[0];
            if (cfgXml == null) {
                cfgXml = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/xsd/cfg/legacy-configuration-4.0.xsd", "4.0", "http://www.hibernate.org/xsd/orm/cfg");
                ConfigXsdSupport.xsdCache[0] = cfgXml;
            }
            return cfgXml;
        }
    }
    
    public static XsdDescriptor getJPA10() {
        final int index = 1;
        synchronized (ConfigXsdSupport.xsdCache) {
            XsdDescriptor jpa10 = ConfigXsdSupport.xsdCache[1];
            if (jpa10 == null) {
                jpa10 = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/jpa/persistence_1_0.xsd", "1.0", "http://java.sun.com/xml/ns/persistence");
                ConfigXsdSupport.xsdCache[1] = jpa10;
            }
            return jpa10;
        }
    }
    
    public static XsdDescriptor getJPA20() {
        final int index = 2;
        synchronized (ConfigXsdSupport.xsdCache) {
            XsdDescriptor jpa20 = ConfigXsdSupport.xsdCache[2];
            if (jpa20 == null) {
                jpa20 = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/jpa/persistence_2_0.xsd", "2.0", "http://java.sun.com/xml/ns/persistence");
                ConfigXsdSupport.xsdCache[2] = jpa20;
            }
            return jpa20;
        }
    }
    
    public static XsdDescriptor getJPA21() {
        final int index = 3;
        synchronized (ConfigXsdSupport.xsdCache) {
            XsdDescriptor jpa21 = ConfigXsdSupport.xsdCache[3];
            if (jpa21 == null) {
                jpa21 = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/jpa/persistence_2_1.xsd", "2.1", "http://xmlns.jcp.org/xml/ns/persistence");
                ConfigXsdSupport.xsdCache[3] = jpa21;
            }
            return jpa21;
        }
    }
    
    public static XsdDescriptor getJPA22() {
        final int index = 4;
        synchronized (ConfigXsdSupport.xsdCache) {
            XsdDescriptor jpa22 = ConfigXsdSupport.xsdCache[4];
            if (jpa22 == null) {
                jpa22 = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/jpa/persistence_2_2.xsd", "2.2", "http://xmlns.jcp.org/xml/ns/persistence");
                ConfigXsdSupport.xsdCache[4] = jpa22;
            }
            return jpa22;
        }
    }
    
    public static XsdDescriptor getJPA30() {
        final int index = 5;
        synchronized (ConfigXsdSupport.xsdCache) {
            XsdDescriptor jpa30 = ConfigXsdSupport.xsdCache[5];
            if (jpa30 == null) {
                jpa30 = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/jpa/persistence_3_0.xsd", "3.0", "https://jakarta.ee/xml/ns/persistence");
                ConfigXsdSupport.xsdCache[5] = jpa30;
            }
            return jpa30;
        }
    }
    
    public static XsdDescriptor getJPA31() {
        final int index = 6;
        synchronized (ConfigXsdSupport.xsdCache) {
            XsdDescriptor jpa31 = ConfigXsdSupport.xsdCache[6];
            if (jpa31 == null) {
                jpa31 = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/jpa/persistence_3_1.xsd", "3.1", "https://jakarta.ee/xml/ns/persistence");
                ConfigXsdSupport.xsdCache[6] = jpa31;
            }
            return jpa31;
        }
    }
    
    static {
        xsdCache = new XsdDescriptor[7];
    }
}
