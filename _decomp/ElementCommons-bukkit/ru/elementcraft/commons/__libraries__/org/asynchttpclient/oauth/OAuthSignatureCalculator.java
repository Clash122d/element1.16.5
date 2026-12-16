// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.oauth;

import java.security.NoSuchAlgorithmException;
import java.security.InvalidKeyException;
import io.netty.handler.codec.http.HttpHeaderNames;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.RequestBuilderBase;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Request;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.SignatureCalculator;

public class OAuthSignatureCalculator implements SignatureCalculator
{
    private static final ThreadLocal<OAuthSignatureCalculatorInstance> INSTANCES;
    private final ConsumerKey consumerAuth;
    private final RequestToken userAuth;
    
    public OAuthSignatureCalculator(final ConsumerKey consumerAuth, final RequestToken userAuth) {
        this.consumerAuth = consumerAuth;
        this.userAuth = userAuth;
    }
    
    @Override
    public void calculateAndAddSignature(final Request request, final RequestBuilderBase<?> requestBuilder) {
        try {
            final String authorization = OAuthSignatureCalculator.INSTANCES.get().computeAuthorizationHeader(this.consumerAuth, this.userAuth, request.getUri(), request.getMethod(), request.getFormParams(), request.getQueryParams());
            requestBuilder.setHeader((CharSequence)HttpHeaderNames.AUTHORIZATION, authorization);
        }
        catch (final InvalidKeyException e) {
            throw new IllegalArgumentException("Failed to compute a valid key from consumer and user secrets", e);
        }
    }
    
    static {
        INSTANCES = ThreadLocal.withInitial(() -> {
            try {
                return new OAuthSignatureCalculatorInstance();
            }
            catch (final NoSuchAlgorithmException e) {
                throw new ExceptionInInitializerError(e);
            }
        });
    }
}
