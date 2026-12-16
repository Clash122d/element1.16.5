// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.InputStream;
import java.net.URL;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

public class H2AuthConfigXml extends DefaultHandler
{
    private H2AuthConfig result;
    private HasConfigProperties lastConfigProperties;
    
    @Override
    public void startElement(final String s, final String s2, final String str, final Attributes attributes) throws SAXException {
        switch (str) {
            case "h2Auth": {
                (this.result = new H2AuthConfig()).setAllowUserRegistration("true".equals(getAttributeValueOr("allowUserRegistration", attributes, "false")));
                this.result.setCreateMissingRoles("true".equals(getAttributeValueOr("createMissingRoles", attributes, "true")));
                break;
            }
            case "realm": {
                final RealmConfig lastConfigProperties = new RealmConfig();
                lastConfigProperties.setName(getMandatoryAttributeValue("name", attributes));
                lastConfigProperties.setValidatorClass(getMandatoryAttributeValue("validatorClass", attributes));
                this.result.getRealms().add(lastConfigProperties);
                this.lastConfigProperties = lastConfigProperties;
                break;
            }
            case "userToRolesMapper": {
                final UserToRolesMapperConfig lastConfigProperties2 = new UserToRolesMapperConfig();
                lastConfigProperties2.setClassName(getMandatoryAttributeValue("className", attributes));
                this.result.getUserToRolesMappers().add(lastConfigProperties2);
                this.lastConfigProperties = lastConfigProperties2;
                break;
            }
            case "property": {
                if (this.lastConfigProperties == null) {
                    throw new SAXException("property element in the wrong place");
                }
                this.lastConfigProperties.getProperties().add(new PropertyConfig(getMandatoryAttributeValue("name", attributes), getMandatoryAttributeValue("value", attributes)));
                break;
            }
            default: {
                throw new SAXException("unexpected element " + str);
            }
        }
    }
    
    @Override
    public void endElement(final String s, final String s2, final String s3) throws SAXException {
        if (this.lastConfigProperties != null && !s3.equals("property")) {
            this.lastConfigProperties = null;
        }
    }
    
    @Override
    public InputSource resolveEntity(final String s, final String s2) throws IOException, SAXException {
        return new InputSource(new StringReader(""));
    }
    
    private static String getMandatoryAttributeValue(final String str, final Attributes attributes) throws SAXException {
        final String value = attributes.getValue(str);
        if (value == null || value.trim().equals("")) {
            throw new SAXException("missing attribute " + str);
        }
        return value;
    }
    
    private static String getAttributeValueOr(final String s, final Attributes attributes, final String s2) {
        final String value = attributes.getValue(s);
        if (value == null || value.trim().equals("")) {
            return s2;
        }
        return value;
    }
    
    public H2AuthConfig getResult() {
        return this.result;
    }
    
    public static H2AuthConfig parseFrom(final URL url) throws SAXException, IOException, ParserConfigurationException {
        try (final InputStream openStream = url.openStream()) {
            return parseFrom(openStream);
        }
    }
    
    public static H2AuthConfig parseFrom(final InputStream inputStream) throws SAXException, IOException, ParserConfigurationException {
        final SAXParserFactory instance = SAXParserFactory.newInstance();
        instance.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
        instance.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
        instance.setFeature("http://xml.org/sax/features/external-general-entities", false);
        instance.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
        instance.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        final SAXParser saxParser = instance.newSAXParser();
        final H2AuthConfigXml h2AuthConfigXml = new H2AuthConfigXml();
        saxParser.parse(inputStream, h2AuthConfigXml);
        return h2AuthConfigXml.getResult();
    }
}
