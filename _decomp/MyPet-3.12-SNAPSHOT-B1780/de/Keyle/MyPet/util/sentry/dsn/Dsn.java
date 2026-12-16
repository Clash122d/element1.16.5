// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.dsn;

import de.Keyle.MyPet.api.util.logger.slf4j.LoggerFactory;
import java.util.List;
import java.util.LinkedList;
import java.util.Collections;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Collection;
import java.util.Arrays;
import de.Keyle.MyPet.util.sentry.util.Util;
import de.Keyle.MyPet.util.sentry.config.Lookup;
import java.net.URISyntaxException;
import java.util.HashSet;
import java.util.HashMap;
import java.net.URI;
import java.util.Map;
import java.util.Set;
import de.Keyle.MyPet.api.util.logger.slf4j.Logger;

public class Dsn
{
    public static final String DEFAULT_DSN = "noop://localhost?async=false";
    private static final Logger logger;
    private String secretKey;
    private String publicKey;
    private String projectId;
    private String protocol;
    private String host;
    private int port;
    private String path;
    private Set<String> protocolSettings;
    private Map<String, String> options;
    private URI uri;
    
    public Dsn(final String dsn) throws InvalidDsnException {
        this(URI.create(dsn));
    }
    
    public Dsn(final URI dsn) throws InvalidDsnException {
        if (dsn == null) {
            throw new InvalidDsnException("DSN constructed with null value!");
        }
        this.options = new HashMap<String, String>();
        this.protocolSettings = new HashSet<String>();
        this.extractProtocolInfo(dsn);
        this.extractUserKeys(dsn);
        this.extractHostInfo(dsn);
        this.extractPathInfo(dsn);
        this.extractOptions(dsn);
        this.makeOptionsImmutable();
        this.validate();
        try {
            this.uri = new URI(this.protocol, null, this.host, this.port, this.path, null, null);
        }
        catch (final URISyntaxException e) {
            throw new InvalidDsnException("Impossible to determine Sentry's URI from the DSN '" + dsn + "'", e);
        }
    }
    
    public static String dsnLookup() {
        return dsnFrom(Lookup.getDefault());
    }
    
    public static String dsnFrom(final Lookup lookup) {
        String dsn = lookup.get("dsn");
        if (Util.isNullOrEmpty(dsn)) {
            dsn = lookup.get("dns");
        }
        if (Util.isNullOrEmpty(dsn)) {
            Dsn.logger.warn("*** Couldn't find a suitable DSN, Sentry operations will do nothing! See documentation: https://docs.sentry.io/clients/java/ ***");
            dsn = "noop://localhost?async=false";
        }
        return dsn;
    }
    
    private void extractPathInfo(final URI dsnUri) {
        final String uriPath = dsnUri.getPath();
        if (uriPath == null) {
            return;
        }
        final int projectIdStart = uriPath.lastIndexOf("/") + 1;
        this.path = uriPath.substring(0, projectIdStart);
        this.projectId = uriPath.substring(projectIdStart);
    }
    
    private void extractHostInfo(final URI dsnUri) {
        this.host = dsnUri.getHost();
        this.port = dsnUri.getPort();
    }
    
    private void extractProtocolInfo(final URI dsnUri) {
        final String scheme = dsnUri.getScheme();
        if (scheme == null) {
            return;
        }
        final String[] schemeDetails = scheme.split("\\+");
        this.protocolSettings.addAll(Arrays.asList(schemeDetails).subList(0, schemeDetails.length - 1));
        this.protocol = schemeDetails[schemeDetails.length - 1];
    }
    
    private void extractUserKeys(final URI dsnUri) {
        final String userInfo = dsnUri.getUserInfo();
        if (userInfo == null) {
            return;
        }
        final String[] userDetails = userInfo.split(":");
        this.publicKey = userDetails[0];
        if (userDetails.length > 1) {
            this.secretKey = userDetails[1];
        }
    }
    
    private void extractOptions(final URI dsnUri) {
        final String query = dsnUri.getQuery();
        if (query == null || query.isEmpty()) {
            return;
        }
        for (final String optionPair : query.split("&")) {
            try {
                final String[] pairDetails = optionPair.split("=");
                final String key = URLDecoder.decode(pairDetails[0], "UTF-8");
                final String value = (pairDetails.length > 1) ? URLDecoder.decode(pairDetails[1], "UTF-8") : null;
                this.options.put(key, value);
            }
            catch (final UnsupportedEncodingException e) {
                throw new IllegalArgumentException("Impossible to decode the query parameter '" + optionPair + "'", e);
            }
        }
    }
    
    private void makeOptionsImmutable() {
        this.options = Collections.unmodifiableMap((Map<? extends String, ? extends String>)this.options);
        this.protocolSettings = Collections.unmodifiableSet((Set<? extends String>)this.protocolSettings);
    }
    
    private void validate() {
        final List<String> missingElements = new LinkedList<String>();
        if (this.host == null) {
            missingElements.add("host");
        }
        if (this.protocol != null && !this.protocol.equalsIgnoreCase("noop") && !this.protocol.equalsIgnoreCase("out")) {
            if (this.publicKey == null) {
                missingElements.add("public key");
            }
            if (this.projectId == null || this.projectId.isEmpty()) {
                missingElements.add("project ID");
            }
        }
        if (!missingElements.isEmpty()) {
            throw new InvalidDsnException("Invalid DSN, the following properties aren't set '" + missingElements + "'");
        }
    }
    
    public String getSecretKey() {
        return this.secretKey;
    }
    
    public String getPublicKey() {
        return this.publicKey;
    }
    
    public String getProjectId() {
        return this.projectId;
    }
    
    public String getProtocol() {
        return this.protocol;
    }
    
    public String getHost() {
        return this.host;
    }
    
    public int getPort() {
        return this.port;
    }
    
    public String getPath() {
        return this.path;
    }
    
    public Set<String> getProtocolSettings() {
        return this.protocolSettings;
    }
    
    public Map<String, String> getOptions() {
        return this.options;
    }
    
    public URI getUri() {
        return this.uri;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Dsn dsn = (Dsn)o;
        if (this.port != dsn.port) {
            return false;
        }
        if (!this.host.equals(dsn.host)) {
            return false;
        }
        if (!this.options.equals(dsn.options)) {
            return false;
        }
        if (!this.path.equals(dsn.path)) {
            return false;
        }
        if (!this.projectId.equals(dsn.projectId)) {
            return false;
        }
        if (this.protocol != null) {
            if (this.protocol.equals(dsn.protocol)) {
                return this.protocolSettings.equals(dsn.protocolSettings) && this.publicKey.equals(dsn.publicKey) && Util.equals(this.secretKey, dsn.secretKey);
            }
        }
        else if (dsn.protocol == null) {
            return this.protocolSettings.equals(dsn.protocolSettings) && this.publicKey.equals(dsn.publicKey) && Util.equals(this.secretKey, dsn.secretKey);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = this.publicKey.hashCode();
        result = 31 * result + this.projectId.hashCode();
        result = 31 * result + this.host.hashCode();
        result = 31 * result + this.port;
        result = 31 * result + this.path.hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "Dsn{uri=" + this.uri + '}';
    }
    
    static {
        logger = LoggerFactory.getLogger(Dsn.class);
    }
}
