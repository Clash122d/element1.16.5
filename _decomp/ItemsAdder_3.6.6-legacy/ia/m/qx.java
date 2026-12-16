// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import java.io.IOException;
import java.net.SocketException;
import java.io.FileNotFoundException;
import java.net.URLConnection;
import java.io.FileInputStream;
import org.apache.commons.lang.StringUtils;
import java.util.StringTokenizer;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.net.Socket;

class qX extends Thread
{
    private static final String[] SH;
    private final Socket SI;
    private final File SJ;
    
    public qX(final Socket si, final File sj) {
        this.SI = si;
        this.SJ = sj;
        this.start();
    }
    
    @Override
    public void run() {
        try {
            final PrintStream printStream = new PrintStream(new BufferedOutputStream(this.SI.getOutputStream()));
            try {
                final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.SI.getInputStream()));
                try {
                    String s = null;
                    try {
                        final String line = bufferedReader.readLine();
                        if (line == null) {
                            throw new qW("Null request string. Failed to initialize.");
                        }
                        final StringTokenizer stringTokenizer = new StringTokenizer(line);
                        if (!stringTokenizer.hasMoreElements() || !stringTokenizer.nextToken().equalsIgnoreCase("GET") || !stringTokenizer.hasMoreElements()) {
                            throw new qW("Invalid request string. Failed to parse tokens.");
                        }
                        s = stringTokenizer.nextToken();
                        final String[] sh = qX.SH;
                        for (int length = sh.length, i = 0; i < length; ++i) {
                            if (s.contains(sh[i])) {
                                throw new SecurityException();
                            }
                        }
                        if (s.endsWith("/")) {
                            s += "index.html";
                        }
                        if (s.contains("?")) {
                            s = s.split("\\?")[0];
                        }
                        while (s.indexOf("/") == 0) {
                            s = s.substring(1);
                        }
                        s = StringUtils.replace(s, "/", File.separator);
                        final File file = new File(this.SJ, s);
                        if (file.isDirectory()) {
                            s = StringUtils.replace(s, "\\", "/");
                            printStream.print("HTTP/1.0 301 Moved Permanently\r\nLocation: /" + s + "/\r\n\r\n");
                            printStream.close();
                            bufferedReader.close();
                            printStream.close();
                            return;
                        }
                        final FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            String guessContentTypeFromName = URLConnection.guessContentTypeFromName(s);
                            final long length2 = file.length();
                            if (guessContentTypeFromName == null) {
                                if (s.endsWith(".html") || s.endsWith(".htm")) {
                                    guessContentTypeFromName = "text/html";
                                }
                                else if (s.endsWith(".jpg") || s.endsWith(".jpeg")) {
                                    guessContentTypeFromName = "image/jpeg";
                                }
                                else if (s.endsWith(".gif")) {
                                    guessContentTypeFromName = "image/gif";
                                }
                                else if (s.endsWith(".class")) {
                                    guessContentTypeFromName = "application/octet-stream";
                                }
                                else if (s.endsWith(".zip")) {
                                    guessContentTypeFromName = "application/zip";
                                }
                                else {
                                    guessContentTypeFromName = "text/plain";
                                }
                            }
                            printStream.print("HTTP/1.0 200 OK\r\nContent-Type: " + guessContentTypeFromName + "\r\nContent-Length: " + length2 + "\r\n\r\n");
                            final byte[] array = new byte[4096];
                            int read;
                            while ((read = fileInputStream.read(array)) > 0) {
                                printStream.write(array, 0, read);
                            }
                            printStream.close();
                            fileInputStream.close();
                        }
                        catch (final Throwable t) {
                            try {
                                fileInputStream.close();
                            }
                            catch (final Throwable exception) {
                                t.addSuppressed(exception);
                            }
                            throw t;
                        }
                    }
                    catch (final FileNotFoundException ex) {
                        printStream.println("HTTP/1.0 404 Not Found\r\nContent-Type: text/html\r\n\r\n<html><head></head><body>" + rL.ee(s) + " not found\n</body></html>");
                        printStream.close();
                    }
                    catch (final SecurityException ex2) {
                        printStream.println("HTTP/1.0 401 Unauthorized\r\nContent-Type: text/html\r\n\r\n<html><head></head><body>No permission for path: " + rL.ee(s) + "\n</body></html>");
                        printStream.close();
                    }
                    catch (final qW qw) {
                        printStream.println("HTTP/1.0 405 Method Not Allowed\r\nContent-Type: text/html\r\n\r\n<html><head></head><body>Invalid request: " + rL.ee(s) + "\n</body></html>");
                        printStream.close();
                    }
                    bufferedReader.close();
                }
                catch (final Throwable t2) {
                    try {
                        bufferedReader.close();
                    }
                    catch (final Throwable exception2) {
                        t2.addSuppressed(exception2);
                    }
                    throw t2;
                }
                printStream.close();
            }
            catch (final Throwable t3) {
                try {
                    printStream.close();
                }
                catch (final Throwable exception3) {
                    t3.addSuppressed(exception3);
                }
                throw t3;
            }
        }
        catch (final SocketException ex3) {
            if (!ex3.getMessage().equals("Connection reset")) {
                ru.a("Unexpected error while handling webserver request: ", ex3);
            }
        }
        catch (final IOException ex4) {
            ru.a("Unexpected I/O error while handling webserver request: ", ex4);
        }
        catch (final Throwable t4) {
            ru.a("Unexpected error while handling webserver request: ", t4);
        }
    }
    
    static {
        SH = new String[] { "..", "./", "/.", "~", ";", "|", "%" };
    }
}
