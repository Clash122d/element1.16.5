// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MessageDigestUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.StringBuilderPool;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.AuthenticatorUtils;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.StringUtils;
import java.util.concurrent.ThreadLocalRandom;
import java.security.MessageDigest;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import java.util.Map;
import java.nio.charset.Charset;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;

public class Realm
{
    private static final String DEFAULT_NC = "00000001";
    private static final String EMPTY_ENTITY_MD5 = "d41d8cd98f00b204e9800998ecf8427e";
    private final String principal;
    private final String password;
    private final AuthScheme scheme;
    private final String realmName;
    private final String nonce;
    private final String algorithm;
    private final String response;
    private final String opaque;
    private final String qop;
    private final String nc;
    private final String cnonce;
    private final Uri uri;
    private final boolean usePreemptiveAuth;
    private final Charset charset;
    private final String ntlmHost;
    private final String ntlmDomain;
    private final boolean useAbsoluteURI;
    private final boolean omitQuery;
    private final Map<String, String> customLoginConfig;
    private final String servicePrincipalName;
    private final boolean useCanonicalHostname;
    private final String loginContextName;
    
    private Realm(final AuthScheme scheme, final String principal, final String password, final String realmName, final String nonce, final String algorithm, final String response, final String opaque, final String qop, final String nc, final String cnonce, final Uri uri, final boolean usePreemptiveAuth, final Charset charset, final String ntlmDomain, final String ntlmHost, final boolean useAbsoluteURI, final boolean omitQuery, final String servicePrincipalName, final boolean useCanonicalHostname, final Map<String, String> customLoginConfig, final String loginContextName) {
        this.scheme = Assertions.assertNotNull(scheme, "scheme");
        this.principal = principal;
        this.password = password;
        this.realmName = realmName;
        this.nonce = nonce;
        this.algorithm = algorithm;
        this.response = response;
        this.opaque = opaque;
        this.qop = qop;
        this.nc = nc;
        this.cnonce = cnonce;
        this.uri = uri;
        this.usePreemptiveAuth = usePreemptiveAuth;
        this.charset = charset;
        this.ntlmDomain = ntlmDomain;
        this.ntlmHost = ntlmHost;
        this.useAbsoluteURI = useAbsoluteURI;
        this.omitQuery = omitQuery;
        this.servicePrincipalName = servicePrincipalName;
        this.useCanonicalHostname = useCanonicalHostname;
        this.customLoginConfig = customLoginConfig;
        this.loginContextName = loginContextName;
    }
    
    public String getPrincipal() {
        return this.principal;
    }
    
    public String getPassword() {
        return this.password;
    }
    
    public AuthScheme getScheme() {
        return this.scheme;
    }
    
    public String getRealmName() {
        return this.realmName;
    }
    
    public String getNonce() {
        return this.nonce;
    }
    
    public String getAlgorithm() {
        return this.algorithm;
    }
    
    public String getResponse() {
        return this.response;
    }
    
    public String getOpaque() {
        return this.opaque;
    }
    
    public String getQop() {
        return this.qop;
    }
    
    public String getNc() {
        return this.nc;
    }
    
    public String getCnonce() {
        return this.cnonce;
    }
    
    public Uri getUri() {
        return this.uri;
    }
    
    public Charset getCharset() {
        return this.charset;
    }
    
    public boolean isUsePreemptiveAuth() {
        return this.usePreemptiveAuth;
    }
    
    public String getNtlmDomain() {
        return this.ntlmDomain;
    }
    
    public String getNtlmHost() {
        return this.ntlmHost;
    }
    
    public boolean isUseAbsoluteURI() {
        return this.useAbsoluteURI;
    }
    
    public boolean isOmitQuery() {
        return this.omitQuery;
    }
    
    public Map<String, String> getCustomLoginConfig() {
        return this.customLoginConfig;
    }
    
    public String getServicePrincipalName() {
        return this.servicePrincipalName;
    }
    
    public boolean isUseCanonicalHostname() {
        return this.useCanonicalHostname;
    }
    
    public String getLoginContextName() {
        return this.loginContextName;
    }
    
    @Override
    public String toString() {
        return "Realm{principal='" + this.principal + '\'' + ", password='" + this.password + '\'' + ", scheme=" + this.scheme + ", realmName='" + this.realmName + '\'' + ", nonce='" + this.nonce + '\'' + ", algorithm='" + this.algorithm + '\'' + ", response='" + this.response + '\'' + ", opaque='" + this.opaque + '\'' + ", qop='" + this.qop + '\'' + ", nc='" + this.nc + '\'' + ", cnonce='" + this.cnonce + '\'' + ", uri=" + this.uri + ", usePreemptiveAuth=" + this.usePreemptiveAuth + ", charset=" + this.charset + ", ntlmHost='" + this.ntlmHost + '\'' + ", ntlmDomain='" + this.ntlmDomain + '\'' + ", useAbsoluteURI=" + this.useAbsoluteURI + ", omitQuery=" + this.omitQuery + ", customLoginConfig=" + this.customLoginConfig + ", servicePrincipalName='" + this.servicePrincipalName + '\'' + ", useCanonicalHostname=" + this.useCanonicalHostname + ", loginContextName='" + this.loginContextName + '\'' + '}';
    }
    
    public enum AuthScheme
    {
        BASIC, 
        DIGEST, 
        NTLM, 
        SPNEGO, 
        KERBEROS;
    }
    
    public static class Builder
    {
        private final String principal;
        private final String password;
        private AuthScheme scheme;
        private String realmName;
        private String nonce;
        private String algorithm;
        private String response;
        private String opaque;
        private String qop;
        private String nc;
        private String cnonce;
        private Uri uri;
        private String methodName;
        private boolean usePreemptive;
        private String ntlmDomain;
        private Charset charset;
        private String ntlmHost;
        private boolean useAbsoluteURI;
        private boolean omitQuery;
        private Map<String, String> customLoginConfig;
        private String servicePrincipalName;
        private boolean useCanonicalHostname;
        private String loginContextName;
        
        public Builder() {
            this.nc = "00000001";
            this.methodName = "GET";
            this.ntlmDomain = System.getProperty("http.auth.ntlm.domain");
            this.charset = StandardCharsets.UTF_8;
            this.ntlmHost = "localhost";
            this.useAbsoluteURI = false;
            this.principal = null;
            this.password = null;
        }
        
        public Builder(final String principal, final String password) {
            this.nc = "00000001";
            this.methodName = "GET";
            this.ntlmDomain = System.getProperty("http.auth.ntlm.domain");
            this.charset = StandardCharsets.UTF_8;
            this.ntlmHost = "localhost";
            this.useAbsoluteURI = false;
            this.principal = principal;
            this.password = password;
        }
        
        public Builder setNtlmDomain(final String ntlmDomain) {
            this.ntlmDomain = ntlmDomain;
            return this;
        }
        
        public Builder setNtlmHost(final String host) {
            this.ntlmHost = host;
            return this;
        }
        
        public Builder setScheme(final AuthScheme scheme) {
            this.scheme = scheme;
            return this;
        }
        
        public Builder setRealmName(final String realmName) {
            this.realmName = realmName;
            return this;
        }
        
        public Builder setNonce(final String nonce) {
            this.nonce = nonce;
            return this;
        }
        
        public Builder setAlgorithm(final String algorithm) {
            this.algorithm = algorithm;
            return this;
        }
        
        public Builder setResponse(final String response) {
            this.response = response;
            return this;
        }
        
        public Builder setOpaque(final String opaque) {
            this.opaque = opaque;
            return this;
        }
        
        public Builder setQop(final String qop) {
            if (MiscUtils.isNonEmpty(qop)) {
                this.qop = qop;
            }
            return this;
        }
        
        public Builder setNc(final String nc) {
            this.nc = nc;
            return this;
        }
        
        public Builder setUri(final Uri uri) {
            this.uri = uri;
            return this;
        }
        
        public Builder setMethodName(final String methodName) {
            this.methodName = methodName;
            return this;
        }
        
        public Builder setUsePreemptiveAuth(final boolean usePreemptiveAuth) {
            this.usePreemptive = usePreemptiveAuth;
            return this;
        }
        
        public Builder setUseAbsoluteURI(final boolean useAbsoluteURI) {
            this.useAbsoluteURI = useAbsoluteURI;
            return this;
        }
        
        public Builder setOmitQuery(final boolean omitQuery) {
            this.omitQuery = omitQuery;
            return this;
        }
        
        public Builder setCharset(final Charset charset) {
            this.charset = charset;
            return this;
        }
        
        public Builder setCustomLoginConfig(final Map<String, String> customLoginConfig) {
            this.customLoginConfig = customLoginConfig;
            return this;
        }
        
        public Builder setServicePrincipalName(final String servicePrincipalName) {
            this.servicePrincipalName = servicePrincipalName;
            return this;
        }
        
        public Builder setUseCanonicalHostname(final boolean useCanonicalHostname) {
            this.useCanonicalHostname = useCanonicalHostname;
            return this;
        }
        
        public Builder setLoginContextName(final String loginContextName) {
            this.loginContextName = loginContextName;
            return this;
        }
        
        private String parseRawQop(final String rawQop) {
            final String[] rawServerSupportedQops = rawQop.split(",");
            final String[] serverSupportedQops = new String[rawServerSupportedQops.length];
            for (int i = 0; i < rawServerSupportedQops.length; ++i) {
                serverSupportedQops[i] = rawServerSupportedQops[i].trim();
            }
            for (final String rawServerSupportedQop : serverSupportedQops) {
                if (rawServerSupportedQop.equals("auth")) {
                    return rawServerSupportedQop;
                }
            }
            for (final String rawServerSupportedQop : serverSupportedQops) {
                if (rawServerSupportedQop.equals("auth-int")) {
                    return rawServerSupportedQop;
                }
            }
            return null;
        }
        
        public Builder parseWWWAuthenticateHeader(final String headerLine) {
            this.setRealmName(this.match(headerLine, "realm")).setNonce(this.match(headerLine, "nonce")).setOpaque(this.match(headerLine, "opaque")).setScheme(MiscUtils.isNonEmpty(this.nonce) ? AuthScheme.DIGEST : AuthScheme.BASIC);
            final String algorithm = this.match(headerLine, "algorithm");
            if (MiscUtils.isNonEmpty(algorithm)) {
                this.setAlgorithm(algorithm);
            }
            final String rawQop = this.match(headerLine, "qop");
            if (rawQop != null) {
                this.setQop(this.parseRawQop(rawQop));
            }
            return this;
        }
        
        public Builder parseProxyAuthenticateHeader(final String headerLine) {
            this.setRealmName(this.match(headerLine, "realm")).setNonce(this.match(headerLine, "nonce")).setOpaque(this.match(headerLine, "opaque")).setScheme(MiscUtils.isNonEmpty(this.nonce) ? AuthScheme.DIGEST : AuthScheme.BASIC);
            final String algorithm = this.match(headerLine, "algorithm");
            if (MiscUtils.isNonEmpty(algorithm)) {
                this.setAlgorithm(algorithm);
            }
            this.setQop(this.match(headerLine, "qop"));
            return this;
        }
        
        private void newCnonce(final MessageDigest md) {
            byte[] b = new byte[8];
            ThreadLocalRandom.current().nextBytes(b);
            b = md.digest(b);
            this.cnonce = StringUtils.toHexString(b);
        }
        
        private String match(final String headerLine, final String token) {
            if (headerLine == null) {
                return null;
            }
            int match = headerLine.indexOf(token);
            if (match <= 0) {
                return null;
            }
            match += token.length() + 1;
            final int trailingComa = headerLine.indexOf(",", match);
            String value = headerLine.substring(match, (trailingComa > 0) ? trailingComa : headerLine.length());
            value = ((value.length() > 0 && value.charAt(value.length() - 1) == '\"') ? value.substring(0, value.length() - 1) : value);
            return (value.charAt(0) == '\"') ? value.substring(1) : value;
        }
        
        private byte[] md5FromRecycledStringBuilder(final StringBuilder sb, final MessageDigest md) {
            md.update(StringUtils.charSequence2ByteBuffer(sb, StandardCharsets.ISO_8859_1));
            sb.setLength();
            return md.digest();
        }
        
        private byte[] ha1(final StringBuilder sb, final MessageDigest md) {
            sb.append(this.principal).append(':').append(this.realmName).append(':').append(this.password);
            final byte[] core = this.md5FromRecycledStringBuilder(sb, md);
            if (this.algorithm == null || this.algorithm.equals("MD5")) {
                return core;
            }
            if ("MD5-sess".equals(this.algorithm)) {
                StringUtils.appendBase16(sb, core);
                sb.append(':').append(this.nonce).append(':').append(this.cnonce);
                return this.md5FromRecycledStringBuilder(sb, md);
            }
            throw new UnsupportedOperationException("Digest algorithm not supported: " + this.algorithm);
        }
        
        private byte[] ha2(final StringBuilder sb, final String digestUri, final MessageDigest md) {
            sb.append(this.methodName).append(':').append(digestUri);
            if ("auth-int".equals(this.qop)) {
                sb.append(':').append("d41d8cd98f00b204e9800998ecf8427e");
            }
            else if (this.qop != null && !this.qop.equals("auth")) {
                throw new UnsupportedOperationException("Digest qop not supported: " + this.qop);
            }
            return this.md5FromRecycledStringBuilder(sb, md);
        }
        
        private void appendMiddlePart(final StringBuilder sb) {
            sb.append(':').append(this.nonce).append(':');
            if ("auth".equals(this.qop) || "auth-int".equals(this.qop)) {
                sb.append(this.nc).append(':').append(this.cnonce).append(':').append(this.qop).append(':');
            }
        }
        
        private void newResponse(final MessageDigest md) {
            if (this.uri != null) {
                final String digestUri = AuthenticatorUtils.computeRealmURI(this.uri, this.useAbsoluteURI, this.omitQuery);
                final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
                final byte[] ha1 = this.ha1(sb, md);
                final byte[] ha2 = this.ha2(sb, digestUri, md);
                StringUtils.appendBase16(sb, ha1);
                this.appendMiddlePart(sb);
                StringUtils.appendBase16(sb, ha2);
                final byte[] responseDigest = this.md5FromRecycledStringBuilder(sb, md);
                this.response = StringUtils.toHexString(responseDigest);
            }
        }
        
        public Realm build() {
            if (MiscUtils.isNonEmpty(this.nonce)) {
                final MessageDigest md = MessageDigestUtils.pooledMd5MessageDigest();
                this.newCnonce(md);
                this.newResponse(md);
            }
            return new Realm(this.scheme, this.principal, this.password, this.realmName, this.nonce, this.algorithm, this.response, this.opaque, this.qop, this.nc, this.cnonce, this.uri, this.usePreemptive, this.charset, this.ntlmDomain, this.ntlmHost, this.useAbsoluteURI, this.omitQuery, this.servicePrincipalName, this.useCanonicalHostname, this.customLoginConfig, this.loginContextName, null);
        }
    }
}
