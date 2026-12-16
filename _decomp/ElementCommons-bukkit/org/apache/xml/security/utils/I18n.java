// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import java.util.Locale;
import java.text.MessageFormat;
import org.apache.xml.security.Init;
import java.util.ResourceBundle;

public final class I18n
{
    public static final String NOT_INITIALIZED_MSG = "You must initialize the xml-security library correctly before you use it. Call the static method \"org.apache.xml.security.Init.init();\" to do that before you use any functionality from that library.";
    private static ResourceBundle resourceBundle;
    private static boolean alreadyInitialized;
    
    private I18n() {
    }
    
    public static String translate(final String message, final Object[] args) {
        return getExceptionMessage(message, args);
    }
    
    public static String translate(final String message) {
        return getExceptionMessage(message);
    }
    
    public static String getExceptionMessage(final String msgID) {
        try {
            return I18n.resourceBundle.getString(msgID);
        }
        catch (final Throwable t) {
            if (Init.isInitialized()) {
                return "No message with ID \"" + msgID + "\" found in resource bundle \"" + "org/apache/xml/security/resource/xmlsecurity" + "\"";
            }
            return "You must initialize the xml-security library correctly before you use it. Call the static method \"org.apache.xml.security.Init.init();\" to do that before you use any functionality from that library.";
        }
    }
    
    public static String getExceptionMessage(final String msgID, final Exception originalException) {
        try {
            final Object[] exArgs = { originalException.getMessage() };
            return MessageFormat.format(I18n.resourceBundle.getString(msgID), exArgs);
        }
        catch (final Throwable t) {
            if (Init.isInitialized()) {
                return "No message with ID \"" + msgID + "\" found in resource bundle \"" + "org/apache/xml/security/resource/xmlsecurity" + "\". Original Exception was a " + originalException.getClass().getName() + " and message " + originalException.getMessage();
            }
            return "You must initialize the xml-security library correctly before you use it. Call the static method \"org.apache.xml.security.Init.init();\" to do that before you use any functionality from that library.";
        }
    }
    
    public static String getExceptionMessage(final String msgID, final Object[] exArgs) {
        try {
            return MessageFormat.format(I18n.resourceBundle.getString(msgID), exArgs);
        }
        catch (final Throwable t) {
            if (Init.isInitialized()) {
                return "No message with ID \"" + msgID + "\" found in resource bundle \"" + "org/apache/xml/security/resource/xmlsecurity" + "\"";
            }
            return "You must initialize the xml-security library correctly before you use it. Call the static method \"org.apache.xml.security.Init.init();\" to do that before you use any functionality from that library.";
        }
    }
    
    public static synchronized void init(final String languageCode, final String countryCode) {
        if (I18n.alreadyInitialized) {
            return;
        }
        I18n.resourceBundle = ResourceBundle.getBundle("org/apache/xml/security/resource/xmlsecurity", new Locale(languageCode, countryCode));
        I18n.alreadyInitialized = true;
    }
    
    public static synchronized void init(final ResourceBundle resourceBundle) {
        if (I18n.alreadyInitialized) {
            return;
        }
        I18n.resourceBundle = resourceBundle;
        I18n.alreadyInitialized = true;
    }
    
    static {
        I18n.alreadyInitialized = false;
    }
}
