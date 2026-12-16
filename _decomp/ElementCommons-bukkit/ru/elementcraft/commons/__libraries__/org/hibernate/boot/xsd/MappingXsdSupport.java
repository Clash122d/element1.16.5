// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.xsd;

import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class MappingXsdSupport
{
    public static final MappingXsdSupport INSTANCE;
    public static final XsdDescriptor _310;
    public static final XsdDescriptor jpa10;
    public static final XsdDescriptor jpa20;
    public static final XsdDescriptor jpa21;
    public static final XsdDescriptor jpa22;
    public static final XsdDescriptor jpa30;
    public static final XsdDescriptor jpa31;
    public static final XsdDescriptor hbmXml;
    public static final XsdDescriptor hibernateMappingXml;
    
    private MappingXsdSupport() {
    }
    
    public static XsdDescriptor latestDescriptor() {
        return MappingXsdSupport._310;
    }
    
    public static XsdDescriptor latestJpaDescriptor() {
        return MappingXsdSupport.jpa22;
    }
    
    public static boolean shouldBeMappedToLatestJpaDescriptor(final String uri) {
        return MappingXsdSupport.jpa10.getNamespaceUri().equals(uri);
    }
    
    public static boolean isValidJpaVersion(final String version) {
        switch (version) {
            case "1.0":
            case "2.0":
            case "2.1":
            case "2.2":
            case "3.0":
            case "3.1": {
                return true;
            }
            default: {
                return false;
            }
        }
    }
    
    public XsdDescriptor jpaXsd(final String version) {
        switch (version) {
            case "1.0": {
                return MappingXsdSupport.jpa10;
            }
            case "2.0": {
                return MappingXsdSupport.jpa20;
            }
            case "2.1": {
                return MappingXsdSupport.jpa21;
            }
            case "2.2": {
                return MappingXsdSupport.jpa22;
            }
            case "3.0:": {
                return MappingXsdSupport.jpa30;
            }
            case "3.1:": {
                return MappingXsdSupport.jpa31;
            }
            default: {
                throw new IllegalArgumentException("Unrecognized JPA orm.xml XSD version : `" + version);
            }
        }
    }
    
    public XsdDescriptor hbmXsd() {
        return MappingXsdSupport.hbmXml;
    }
    
    static {
        INSTANCE = new MappingXsdSupport();
        _310 = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/xsd/mapping/mapping-3.1.0.xsd", "3.1", "http://www.hibernate.org/xsd/orm/mapping");
        jpa10 = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/jpa/orm_1_0.xsd", "1.0", "http://java.sun.com/xml/ns/persistence/orm");
        jpa20 = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/jpa/orm_2_0.xsd", "2.0", "http://java.sun.com/xml/ns/persistence/orm");
        jpa21 = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/jpa/orm_2_1.xsd", "2.1", "http://xmlns.jcp.org/xml/ns/persistence/orm");
        jpa22 = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/jpa/orm_2_2.xsd", "2.2", "http://xmlns.jcp.org/xml/ns/persistence/orm");
        jpa30 = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/jpa/orm_3_0.xsd", "3.0", "https://jakarta.ee/xml/ns/persistence/orm");
        jpa31 = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/jpa/orm_3_1.xsd", "3.1", "https://jakarta.ee/xml/ns/persistence/orm");
        hbmXml = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/xsd/mapping/legacy-mapping-4.0.xsd", "4.0", "http://www.hibernate.org/xsd/orm/hbm");
        hibernateMappingXml = LocalXsdResolver.buildXsdDescriptor("ru/elementcraft/commons/__libraries__/org/hibernate/hibernate-mapping-4.0.xsd", "4.0", "http://www.hibernate.org/xsd/hibernate-mapping");
    }
}
