// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.util.autodetect;

import java.util.ArrayList;
import java.io.File;
import java.util.List;
import java.io.IOException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.apache.fontbox.util.Charsets;

public class WindowsFontDirFinder implements FontDirFinder
{
    private String getWinDir(final String osName) throws IOException {
        final Runtime runtime = Runtime.getRuntime();
        Process process;
        if (osName.startsWith("Windows 9")) {
            process = runtime.exec("command.com /c echo %windir%");
        }
        else {
            process = runtime.exec("cmd.exe /c echo %windir%");
        }
        final BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(process.getInputStream(), Charsets.ISO_8859_1));
        final String winDir = bufferedReader.readLine();
        bufferedReader.close();
        return winDir;
    }
    
    @Override
    public List<File> find() {
        final List<File> fontDirList = new ArrayList<File>();
        String windir = null;
        try {
            windir = System.getProperty("env.windir");
        }
        catch (final SecurityException ex) {}
        final String osName = System.getProperty("os.name");
        if (windir == null) {
            try {
                windir = this.getWinDir(osName);
            }
            catch (final IOException ex2) {}
            catch (final SecurityException ex3) {}
        }
        if (windir != null && windir.length() > 2) {
            if (windir.endsWith("/")) {
                windir = windir.substring(0, windir.length() - 1);
            }
            final File osFontsDir = new File(windir + File.separator + "FONTS");
            if (osFontsDir.exists() && osFontsDir.canRead()) {
                fontDirList.add(osFontsDir);
            }
            final File psFontsDir = new File(windir.substring(0, 2) + File.separator + "PSFONTS");
            if (psFontsDir.exists() && psFontsDir.canRead()) {
                fontDirList.add(psFontsDir);
            }
        }
        else {
            final String windowsDirName = osName.endsWith("NT") ? "WINNT" : "WINDOWS";
            for (char driveLetter = 'C'; driveLetter <= 'E'; ++driveLetter) {
                final File osFontsDir = new File(driveLetter + ":" + File.separator + windowsDirName + File.separator + "FONTS");
                try {
                    if (osFontsDir.exists() && osFontsDir.canRead()) {
                        fontDirList.add(osFontsDir);
                        break;
                    }
                }
                catch (final SecurityException ex4) {}
            }
            for (char driveLetter = 'C'; driveLetter <= 'E'; ++driveLetter) {
                final File psFontsDir = new File(driveLetter + ":" + File.separator + "PSFONTS");
                try {
                    if (psFontsDir.exists() && psFontsDir.canRead()) {
                        fontDirList.add(psFontsDir);
                        break;
                    }
                }
                catch (final SecurityException ex5) {}
            }
        }
        return fontDirList;
    }
}
