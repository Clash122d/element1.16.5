// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.io.ByteArrayOutputStream;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.net.URLEncoder;
import java.util.Map;
import java.util.StringJoiner;
import java.util.HashMap;
import java.net.URL;
import java.util.List;

@Deprecated
public class qT
{
    public static void a(final String s, final List<String> elements) {
        if (elements.isEmpty()) {
            return;
        }
        final URL url = new URL("https://catbox.moe/user/api.php");
        final HashMap hashMap = new HashMap();
        hashMap.put("reqtype", "deletefiles");
        hashMap.put("userhash", s);
        hashMap.put("files", String.join(" ", elements));
        final StringJoiner stringJoiner = new StringJoiner("&");
        for (Map.Entry<String, V> entry : hashMap.entrySet()) {
            stringJoiner.add(URLEncoder.encode(entry.getKey(), "UTF-8") + "=" + URLEncoder.encode((String)entry.getValue(), "UTF-8"));
        }
        final byte[] bytes = stringJoiner.toString().getBytes(StandardCharsets.UTF_8);
        final HttpURLConnection httpURLConnection = (HttpURLConnection)url.openConnection();
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        final OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bytes);
        outputStream.close();
        final InputStream inputStream = httpURLConnection.getInputStream();
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final byte[] array = new byte[8192];
        int read;
        while ((read = inputStream.read(array)) > 0) {
            byteArrayOutputStream.write(array, 0, read);
        }
        inputStream.close();
    }
}
