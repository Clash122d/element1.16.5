// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.net;

import java.net.http.HttpResponse;
import java.net.URI;
import java.net.http.HttpRequest;
import java.net.http.HttpClient;
import java.nio.file.Path;

public class RepositoryUtil
{
    private static final boolean hasCloseMethod;
    
    public static Path downloadIfNotExist(final String repo, final String groupId, final String artifactId, final String version, final Path folder) {
        final String fullUrl = repo + "/" + groupId.replace(".", "/") + "/" + artifactId + "/" + version + "/" + artifactId + "-" + version + ".jar";
        final Path resultFolder = folder.resolve(groupId.replace(".", "/")).resolve(artifactId).resolve(version);
        resultFolder.toFile().mkdirs();
        final Path out = resultFolder.resolve(artifactId + "-" + version + ".jar");
        if (out.toFile().exists()) {
            return out;
        }
        final HttpClient client = HttpClient.newHttpClient();
        try {
            final HttpRequest request = HttpRequest.newBuilder().uri(URI.create(fullUrl)).build();
            final HttpResponse<Path> response = client.send(request, HttpResponse.BodyHandlers.ofFile(out));
            if (response.statusCode() != 200) {
                throw new RuntimeException("Failed : HTTP error code : " + response.statusCode());
            }
            return out;
        }
        catch (final Exception t) {
            throw new RuntimeException(t);
        }
        finally {
            if (RepositoryUtil.hasCloseMethod) {
                client.close();
            }
        }
    }
    
    static {
        boolean hasCloseMethod2;
        try {
            HttpClient.class.getMethod("close", (Class<?>[])new Class[0]);
            hasCloseMethod2 = true;
        }
        catch (final NoSuchMethodException e) {
            hasCloseMethod2 = false;
        }
        hasCloseMethod = hasCloseMethod2;
    }
}
