// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib;

import java.util.Collection;
import java.util.ArrayList;
import java.util.Arrays;
import java.io.IOException;
import net.Zrips.CMILib.Messages.CMIMessages;
import java.io.File;
import java.io.FileOutputStream;
import java.io.BufferedInputStream;
import java.net.URL;
import net.Zrips.CMILib.Version.Schedulers.CMIScheduler;
import org.jetbrains.annotations.NotNull;
import java.util.List;

public class FileDownloader
{
    @NotNull
    static final List<String> VALID_TYPES;
    
    public void downloadUsingStream(@NotNull final String urlString, @NotNull final String fileName, final boolean inform) {
        try {
            if (!FileDownloader.VALID_TYPES.contains(fileName.split("\\.")[fileName.split("\\.").length - 1].toLowerCase())) {
                return;
            }
        }
        catch (final Exception e) {
            return;
        }
        CMIScheduler.get().runTaskAsynchronously(() -> {
            BufferedInputStream bufferedInputStream = null;
            FileOutputStream fileOutputStream = null;
            try {
                final URL url = new URL(urlString);
                bufferedInputStream = new BufferedInputStream(url.openStream());
                fileOutputStream = new FileOutputStream(fileName);
                final byte[] buffer = new byte[1024];
                while (true) {
                    final int count = bufferedInputStream.read(buffer, 0, 1024);
                    final Object o;
                    if (o != -1) {
                        fileOutputStream.write(buffer, 0, count);
                    }
                    else {
                        break;
                    }
                }
                fileOutputStream.close();
                bufferedInputStream.close();
                CMIScheduler.runTask(this::afterDownload);
            }
            catch (final Throwable e2) {
                final File file = new File(fileName);
                if (inform) {
                    CMIMessages.consoleMessage("Failed to download file '" + urlString + "' to folder '" + file.getParent() + File.separator + "'.");
                    CMIMessages.consoleMessage("You can do it manually, try again later or simply ignore it.");
                }
                this.failedDownload();
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    }
                    catch (final IOException e3) {
                        e3.printStackTrace();
                    }
                }
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    }
                    catch (final IOException e4) {
                        e4.printStackTrace();
                    }
                }
            }
            finally {
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    }
                    catch (final IOException e5) {
                        e5.printStackTrace();
                    }
                }
                if (bufferedInputStream != null) {
                    try {
                        bufferedInputStream.close();
                    }
                    catch (final IOException e6) {
                        e6.printStackTrace();
                    }
                }
            }
        });
    }
    
    public void afterDownload() {
    }
    
    public void failedDownload() {
    }
    
    static {
        VALID_TYPES = new ArrayList<String>(Arrays.asList("yml", "txt", "jar"));
    }
}
