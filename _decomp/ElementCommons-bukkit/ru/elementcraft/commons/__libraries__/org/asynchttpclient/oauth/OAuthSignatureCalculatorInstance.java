// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.oauth;

import java.security.Key;
import javax.crypto.spec.SecretKeySpec;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.StringBuilderPool;
import java.nio.ByteBuffer;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.StringUtils;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Utf8UrlEncoder;
import java.util.Base64;
import java.util.concurrent.ThreadLocalRandom;
import java.security.InvalidKeyException;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Param;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.uri.Uri;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import java.util.regex.Pattern;

public class OAuthSignatureCalculatorInstance
{
    private static final Pattern STAR_CHAR_PATTERN;
    private static final Pattern PLUS_CHAR_PATTERN;
    private static final Pattern ENCODED_TILDE_PATTERN;
    private static final String KEY_OAUTH_CONSUMER_KEY = "oauth_consumer_key";
    private static final String KEY_OAUTH_NONCE = "oauth_nonce";
    private static final String KEY_OAUTH_SIGNATURE = "oauth_signature";
    private static final String KEY_OAUTH_SIGNATURE_METHOD = "oauth_signature_method";
    private static final String KEY_OAUTH_TIMESTAMP = "oauth_timestamp";
    private static final String KEY_OAUTH_TOKEN = "oauth_token";
    private static final String KEY_OAUTH_VERSION = "oauth_version";
    private static final String OAUTH_VERSION_1_0 = "1.0";
    private static final String OAUTH_SIGNATURE_METHOD = "HMAC-SHA1";
    private static final String HMAC_SHA1_ALGORITHM = "HmacSHA1";
    private final Mac mac;
    private final byte[] nonceBuffer;
    private final Parameters parameters;
    
    public OAuthSignatureCalculatorInstance() throws NoSuchAlgorithmException {
        this.nonceBuffer = new byte[16];
        this.parameters = new Parameters();
        this.mac = Mac.getInstance("HmacSHA1");
    }
    
    public String computeAuthorizationHeader(final ConsumerKey consumerAuth, final RequestToken userAuth, final Uri uri, final String method, final List<Param> formParams, final List<Param> queryParams) throws InvalidKeyException {
        final String nonce = this.generateNonce();
        final long timestamp = generateTimestamp();
        return this.computeAuthorizationHeader(consumerAuth, userAuth, uri, method, formParams, queryParams, timestamp, nonce);
    }
    
    private String generateNonce() {
        ThreadLocalRandom.current().nextBytes(this.nonceBuffer);
        return Base64.getEncoder().encodeToString(this.nonceBuffer);
    }
    
    private static long generateTimestamp() {
        return System.currentTimeMillis() / 1000L;
    }
    
    String computeAuthorizationHeader(final ConsumerKey consumerAuth, final RequestToken userAuth, final Uri uri, final String method, final List<Param> formParams, final List<Param> queryParams, final long timestamp, final String nonce) throws InvalidKeyException {
        final String percentEncodedNonce = Utf8UrlEncoder.percentEncodeQueryElement(nonce);
        final String signature = this.computeSignature(consumerAuth, userAuth, uri, method, formParams, queryParams, timestamp, percentEncodedNonce);
        return this.computeAuthorizationHeader(consumerAuth, userAuth, signature, timestamp, percentEncodedNonce);
    }
    
    String computeSignature(final ConsumerKey consumerAuth, final RequestToken userAuth, final Uri uri, final String method, final List<Param> formParams, final List<Param> queryParams, final long oauthTimestamp, final String percentEncodedNonce) throws InvalidKeyException {
        final StringBuilder sb = this.signatureBaseString(consumerAuth, userAuth, uri, method, formParams, queryParams, oauthTimestamp, percentEncodedNonce);
        final ByteBuffer rawBase = StringUtils.charSequence2ByteBuffer(sb, StandardCharsets.UTF_8);
        final byte[] rawSignature = this.digest(consumerAuth, userAuth, rawBase);
        return Base64.getEncoder().encodeToString(rawSignature);
    }
    
    StringBuilder signatureBaseString(final ConsumerKey consumerAuth, final RequestToken userAuth, final Uri uri, final String method, final List<Param> formParams, final List<Param> queryParams, final long oauthTimestamp, final String percentEncodedNonce) {
        final String baseUrl = uri.toBaseUrl();
        final String encodedParams = this.encodedParams(consumerAuth, userAuth, oauthTimestamp, percentEncodedNonce, formParams, queryParams);
        final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
        sb.append(method);
        sb.append('&');
        Utf8UrlEncoder.encodeAndAppendPercentEncoded(sb, baseUrl);
        sb.append('&');
        Utf8UrlEncoder.encodeAndAppendPercentEncoded(sb, encodedParams);
        return sb;
    }
    
    private String encodedParams(final ConsumerKey consumerAuth, final RequestToken userAuth, final long oauthTimestamp, final String percentEncodedNonce, final List<Param> formParams, final List<Param> queryParams) {
        this.parameters.reset();
        this.parameters.add("oauth_consumer_key", consumerAuth.getPercentEncodedKey()).add("oauth_nonce", percentEncodedNonce).add("oauth_signature_method", "HMAC-SHA1").add("oauth_timestamp", String.valueOf(oauthTimestamp));
        if (userAuth.getKey() != null) {
            this.parameters.add("oauth_token", userAuth.getPercentEncodedKey());
        }
        this.parameters.add("oauth_version", "1.0");
        if (formParams != null) {
            for (final Param param : formParams) {
                this.parameters.add(Utf8UrlEncoder.percentEncodeQueryElement(param.getName()), Utf8UrlEncoder.percentEncodeQueryElement(param.getValue()));
            }
        }
        if (queryParams != null) {
            for (final Param param : queryParams) {
                this.parameters.add(this.percentEncodeAlreadyFormUrlEncoded(param.getName()), this.percentEncodeAlreadyFormUrlEncoded(param.getValue()));
            }
        }
        return this.parameters.sortAndConcat();
    }
    
    private String percentEncodeAlreadyFormUrlEncoded(String s) {
        s = OAuthSignatureCalculatorInstance.STAR_CHAR_PATTERN.matcher(s).replaceAll("%2A");
        s = OAuthSignatureCalculatorInstance.PLUS_CHAR_PATTERN.matcher(s).replaceAll("%20");
        s = OAuthSignatureCalculatorInstance.ENCODED_TILDE_PATTERN.matcher(s).replaceAll("~");
        return s;
    }
    
    private byte[] digest(final ConsumerKey consumerAuth, final RequestToken userAuth, final ByteBuffer message) throws InvalidKeyException {
        final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
        Utf8UrlEncoder.encodeAndAppendQueryElement(sb, consumerAuth.getSecret());
        sb.append('&');
        if (userAuth != null && userAuth.getSecret() != null) {
            Utf8UrlEncoder.encodeAndAppendQueryElement(sb, userAuth.getSecret());
        }
        final byte[] keyBytes = StringUtils.charSequence2Bytes(sb, StandardCharsets.UTF_8);
        final SecretKeySpec signingKey = new SecretKeySpec(keyBytes, "HmacSHA1");
        this.mac.init(signingKey);
        this.mac.update(message);
        return this.mac.doFinal();
    }
    
    String computeAuthorizationHeader(final ConsumerKey consumerAuth, final RequestToken userAuth, final String signature, final long oauthTimestamp, final String percentEncodedNonce) {
        final StringBuilder sb = StringBuilderPool.DEFAULT.stringBuilder();
        sb.append("OAuth ");
        sb.append("oauth_consumer_key").append("=\"").append(consumerAuth.getPercentEncodedKey()).append("\", ");
        if (userAuth.getKey() != null) {
            sb.append("oauth_token").append("=\"").append(userAuth.getPercentEncodedKey()).append("\", ");
        }
        sb.append("oauth_signature_method").append("=\"").append("HMAC-SHA1").append("\", ");
        sb.append("oauth_signature").append("=\"");
        Utf8UrlEncoder.encodeAndAppendPercentEncoded(sb, signature).append("\", ");
        sb.append("oauth_timestamp").append("=\"").append(oauthTimestamp).append("\", ");
        sb.append("oauth_nonce").append("=\"").append(percentEncodedNonce).append("\", ");
        sb.append("oauth_version").append("=\"").append("1.0").append("\"");
        return sb.toString();
    }
    
    static {
        STAR_CHAR_PATTERN = Pattern.compile("*", 16);
        PLUS_CHAR_PATTERN = Pattern.compile("+", 16);
        ENCODED_TILDE_PATTERN = Pattern.compile("%7E", 16);
    }
}
