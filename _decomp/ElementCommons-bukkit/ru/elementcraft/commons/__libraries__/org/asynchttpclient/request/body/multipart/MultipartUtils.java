// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part.MessageEndMultipartPart;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part.InputStreamMultipartPart;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part.StringMultipartPart;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part.ByteArrayMultipartPart;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part.FileMultipartPart;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.request.body.multipart.part.MultipartPart;
import io.netty.handler.codec.http.HttpHeaderValues;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.HttpUtils;
import java.nio.charset.StandardCharsets;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.MiscUtils;
import io.netty.handler.codec.http.HttpHeaderNames;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.util.Assertions;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.List;

public class MultipartUtils
{
    public static MultipartBody newMultipartBody(final List<Part> parts, final HttpHeaders requestHeaders) {
        Assertions.assertNotNull(parts, "parts");
        final String contentTypeHeader = requestHeaders.get((CharSequence)HttpHeaderNames.CONTENT_TYPE);
        String contentType;
        byte[] boundary;
        if (MiscUtils.isNonEmpty(contentTypeHeader)) {
            final int boundaryLocation = contentTypeHeader.indexOf("boundary=");
            if (boundaryLocation != -1) {
                contentType = contentTypeHeader;
                boundary = contentTypeHeader.substring(boundaryLocation + "boundary=".length()).trim().getBytes(StandardCharsets.US_ASCII);
            }
            else {
                boundary = HttpUtils.computeMultipartBoundary();
                contentType = HttpUtils.patchContentTypeWithBoundaryAttribute(contentTypeHeader, boundary);
            }
        }
        else {
            boundary = HttpUtils.computeMultipartBoundary();
            contentType = HttpUtils.patchContentTypeWithBoundaryAttribute((CharSequence)HttpHeaderValues.MULTIPART_FORM_DATA, boundary);
        }
        final List<MultipartPart<? extends Part>> multipartParts = generateMultipartParts(parts, boundary);
        return new MultipartBody(multipartParts, contentType, boundary);
    }
    
    public static List<MultipartPart<? extends Part>> generateMultipartParts(final List<Part> parts, final byte[] boundary) {
        final List<MultipartPart<? extends Part>> multipartParts = new ArrayList<MultipartPart<? extends Part>>(parts.size());
        for (final Part part : parts) {
            if (part instanceof FilePart) {
                multipartParts.add(new FileMultipartPart((FilePart)part, boundary));
            }
            else if (part instanceof ByteArrayPart) {
                multipartParts.add(new ByteArrayMultipartPart((ByteArrayPart)part, boundary));
            }
            else if (part instanceof StringPart) {
                multipartParts.add(new StringMultipartPart((StringPart)part, boundary));
            }
            else {
                if (!(part instanceof InputStreamPart)) {
                    throw new IllegalArgumentException("Unknown part type: " + part);
                }
                multipartParts.add(new InputStreamMultipartPart((InputStreamPart)part, boundary));
            }
        }
        multipartParts.add(new MessageEndMultipartPart(boundary));
        return multipartParts;
    }
}
