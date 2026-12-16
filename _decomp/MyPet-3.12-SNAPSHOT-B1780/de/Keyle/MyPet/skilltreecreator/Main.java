// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.skilltreecreator;

import java.awt.event.ActionEvent;
import java.net.DatagramSocket;
import java.net.ServerSocket;
import java.awt.AWTException;
import java.awt.PopupMenu;
import java.awt.MenuItem;
import java.io.IOException;
import java.awt.SystemTray;
import java.net.URI;
import java.awt.Desktop;
import java.util.prefs.Preferences;
import java.awt.HeadlessException;
import javax.swing.JDialog;
import java.awt.Image;
import javax.swing.JFileChooser;
import java.awt.Component;
import javax.swing.JOptionPane;
import java.awt.Toolkit;
import javax.swing.UIManager;
import java.io.File;
import java.net.URISyntaxException;
import java.awt.GraphicsEnvironment;
import java.awt.TrayIcon;

public class Main
{
    public static String configPath;
    public static WebServer webServer;
    public static TrayIcon trayIcon;
    
    public static void main(final String[] args) {
        if (GraphicsEnvironment.isHeadless()) {
            System.out.println("You can not run this without a graphical interface!");
            return;
        }
        String path = "";
        try {
            path = Main.class.getProtectionDomain().getCodeSource().getLocation().toURI().getPath();
        }
        catch (final URISyntaxException e) {
            e.printStackTrace();
        }
        path = path.replace("/", File.separator);
        path = path.replaceAll(String.format("\\%s[^\\%s]*\\.jar", File.separator, File.separator), "");
        final File pluginDirFile = new File(path);
        Main.configPath = pluginDirFile.getAbsolutePath() + File.separator + "MyPet" + File.separator;
        File defaultSkilltreePath = new File(Main.configPath + "skilltrees" + File.separator);
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        }
        catch (final Exception ex) {}
        final Image logoImage = Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("gui/assets/img/logo_16.png"));
        if (!portAvailable(64712)) {
            final String message = "Can't start the SkilltreeCreator. Another instance might be running.";
            System.out.println(message);
            JOptionPane.showMessageDialog(null, message, "SkilltreeCreator", 1);
            System.exit(0);
        }
        final JFileChooser fc = new JFileChooser() {
            @Override
            protected JDialog createDialog(final Component parent) throws HeadlessException {
                final JDialog dialog = super.createDialog(parent);
                dialog.setIconImage(logoImage);
                return dialog;
            }
        };
        fc.setFileSelectionMode(1);
        if (defaultSkilltreePath.exists()) {
            fc.setCurrentDirectory(defaultSkilltreePath);
        }
        else {
            final String lastPath = Preferences.userNodeForPackage(MyPetPlugin.class).get("LastOpenedPath", "NO-PATH");
            if (!lastPath.equals("NO-PATH")) {
                defaultSkilltreePath = new File(lastPath);
                fc.setCurrentDirectory(defaultSkilltreePath);
            }
        }
        final int returnVal = fc.showOpenDialog(null);
        if (returnVal == 0) {
            try {
                Preferences.userNodeForPackage(MyPetPlugin.class).put("LastOpenedPath", fc.getSelectedFile().getAbsolutePath());
                Main.webServer = new WebServer(fc.getSelectedFile());
                Desktop.getDesktop().browse(new URI("http://localhost:64712"));
                if (SystemTray.isSupported()) {
                    createTraymenu(logoImage);
                }
            }
            catch (final IOException | URISyntaxException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    public static void close() {
        Main.webServer.stop();
        System.exit(0);
    }
    
    private static void createTraymenu(final Image logoImage) {
        Main.trayIcon = new TrayIcon(logoImage);
        final MenuItem exitItem = new MenuItem("Exit");
        exitItem.addActionListener(e -> close());
        final MenuItem reopenItem = new MenuItem("Reopen");
        reopenItem.addActionListener(e -> {
            try {
                Desktop.getDesktop().browse(new URI("http://localhost:64712"));
            }
            catch (final URISyntaxException | IOException e2) {
                e2.printStackTrace();
            }
            return;
        });
        final PopupMenu popup = new PopupMenu();
        popup.add(reopenItem);
        popup.add(exitItem);
        Main.trayIcon.setPopupMenu(popup);
        Main.trayIcon.setToolTip("MyPet - SkilltreeCreator");
        try {
            SystemTray.getSystemTray().add(Main.trayIcon);
        }
        catch (final AWTException e) {
            e.printStackTrace();
        }
        Main.trayIcon.displayMessage("MyPet - SkilltreeCreator", "The SkilltreeCreator is running. You can exit it via the tray icon.", TrayIcon.MessageType.INFO);
    }
    
    public static boolean portAvailable(final int port) {
        ServerSocket ss = null;
        DatagramSocket ds = null;
        try {
            ss = new ServerSocket(port);
            ss.setReuseAddress(true);
            ds = new DatagramSocket(port);
            ds.setReuseAddress(true);
            return true;
        }
        catch (final IOException ex) {}
        finally {
            if (ds != null) {
                ds.close();
            }
            if (ss != null) {
                try {
                    ss.close();
                }
                catch (final IOException ex2) {}
            }
        }
        return false;
    }
    
    static {
        Main.webServer = null;
        Main.trayIcon = null;
    }
    
    static class MyPetPlugin
    {
    }
}
