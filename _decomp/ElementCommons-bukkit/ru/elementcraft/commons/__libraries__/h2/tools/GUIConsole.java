// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.tools;

import java.awt.Window;
import java.awt.event.WindowEvent;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import java.util.Properties;
import ru.elementcraft.commons.__libraries__.h2.jdbc.JdbcConnection;
import java.awt.Component;
import java.awt.Label;
import java.awt.Insets;
import java.awt.GridBagConstraints;
import java.awt.Panel;
import java.awt.LayoutManager;
import java.awt.GridBagLayout;
import java.awt.Color;
import java.awt.SystemColor;
import java.awt.Dimension;
import java.awt.MenuItem;
import java.awt.PopupMenu;
import java.util.Iterator;
import java.util.Locale;
import java.io.IOException;
import java.awt.Toolkit;
import ru.elementcraft.commons.__libraries__.h2.util.Utils;
import java.awt.Image;
import java.awt.GraphicsEnvironment;
import java.awt.TextArea;
import java.awt.Button;
import java.awt.TextField;
import java.awt.Frame;
import java.awt.Font;
import java.awt.event.WindowListener;
import java.awt.event.MouseListener;
import java.awt.event.ActionListener;

public class GUIConsole extends Console implements ActionListener, MouseListener, WindowListener
{
    private long lastOpenNs;
    private boolean trayIconUsed;
    private Font font;
    private Frame statusFrame;
    private TextField urlText;
    private Button startBrowser;
    private Frame createFrame;
    private TextField pathField;
    private TextField userField;
    private TextField passwordField;
    private TextField passwordConfirmationField;
    private Button createButton;
    private TextArea errorArea;
    private Object tray;
    private Object trayIcon;
    
    @Override
    void show() {
        if (!GraphicsEnvironment.isHeadless()) {
            this.loadFont();
            try {
                if (!this.createTrayIcon()) {
                    this.showStatusWindow();
                }
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
    }
    
    private static Image loadImage(final String s) {
        try {
            final byte[] resource = Utils.getResource(s);
            if (resource == null) {
                return null;
            }
            return Toolkit.getDefaultToolkit().createImage(resource);
        }
        catch (final IOException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    @Override
    public void shutdown() {
        super.shutdown();
        if (this.statusFrame != null) {
            this.statusFrame.dispose();
            this.statusFrame = null;
        }
        if (this.trayIconUsed) {
            try {
                Utils.callMethod(this.tray, "remove", this.trayIcon);
            }
            catch (final Exception ex) {}
            finally {
                this.trayIcon = null;
                this.tray = null;
                this.trayIconUsed = false;
            }
            System.gc();
            if (System.getProperty("os.name", "generic").toLowerCase(Locale.ENGLISH).contains("mac")) {
                for (final Thread thread : Thread.getAllStackTraces().keySet()) {
                    if (thread.getName().startsWith("AWT-")) {
                        thread.interrupt();
                    }
                }
            }
            Thread.currentThread().interrupt();
        }
    }
    
    private void loadFont() {
        if (this.isWindows) {
            this.font = new Font("Dialog", 0, 11);
        }
        else {
            this.font = new Font("Dialog", 0, 12);
        }
    }
    
    private boolean createTrayIcon() {
        try {
            if (!(boolean)Utils.callStaticMethod("java.awt.SystemTray.isSupported", new Object[0])) {
                return false;
            }
            final PopupMenu popupMenu = new PopupMenu();
            final MenuItem mi = new MenuItem("H2 Console");
            mi.setActionCommand("console");
            mi.addActionListener(this);
            mi.setFont(this.font);
            popupMenu.add(mi);
            final MenuItem mi2 = new MenuItem("Create a new database...");
            mi2.setActionCommand("showCreate");
            mi2.addActionListener(this);
            mi2.setFont(this.font);
            popupMenu.add(mi2);
            final MenuItem mi3 = new MenuItem("Status");
            mi3.setActionCommand("status");
            mi3.addActionListener(this);
            mi3.setFont(this.font);
            popupMenu.add(mi3);
            final MenuItem mi4 = new MenuItem("Exit");
            mi4.setFont(this.font);
            mi4.setActionCommand("exit");
            mi4.addActionListener(this);
            popupMenu.add(mi4);
            this.tray = Utils.callStaticMethod("java.awt.SystemTray.getSystemTray", new Object[0]);
            final Dimension dimension = (Dimension)Utils.callMethod(this.tray, "getTrayIconSize", new Object[0]);
            String s;
            if (dimension.width >= 24 && dimension.height >= 24) {
                s = "/ru/elementcraft/commons/__libraries__/h2/res/h2-24.png";
            }
            else if (dimension.width >= 22 && dimension.height >= 22) {
                s = "/ru/elementcraft/commons/__libraries__/h2/res/h2-64-t.png";
            }
            else {
                s = "/ru/elementcraft/commons/__libraries__/h2/res/h2.png";
            }
            Utils.callMethod(this.trayIcon = Utils.newInstance("java.awt.TrayIcon", loadImage(s), "H2 Database Engine", popupMenu), "addMouseListener", this);
            Utils.callMethod(this.tray, "add", this.trayIcon);
            return this.trayIconUsed = true;
        }
        catch (final Exception ex) {
            return false;
        }
    }
    
    private void showStatusWindow() {
        if (this.statusFrame != null) {
            return;
        }
        (this.statusFrame = new Frame("H2 Console")).addWindowListener(this);
        final Image loadImage = loadImage("/ru/elementcraft/commons/__libraries__/h2/res/h2.png");
        if (loadImage != null) {
            this.statusFrame.setIconImage(loadImage);
        }
        this.statusFrame.setResizable(false);
        this.statusFrame.setBackground(SystemColor.control);
        final GridBagLayout gridBagLayout = new GridBagLayout();
        this.statusFrame.setLayout(gridBagLayout);
        final Panel comp = new Panel(gridBagLayout);
        final GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.weightx = 1.0;
        constraints.weighty = 1.0;
        constraints.fill = 1;
        constraints.insets = new Insets(0, 10, 0, 10);
        constraints.gridy = 0;
        final GridBagConstraints constraints2 = new GridBagConstraints();
        constraints2.gridx = 0;
        constraints2.gridwidth = 2;
        constraints2.insets = new Insets(10, 0, 0, 0);
        constraints2.gridy = 1;
        constraints2.anchor = 13;
        final GridBagConstraints constraints3 = new GridBagConstraints();
        constraints3.fill = 2;
        constraints3.gridy = 0;
        constraints3.weightx = 1.0;
        constraints3.insets = new Insets(0, 5, 0, 0);
        constraints3.gridx = 1;
        final GridBagConstraints constraints4 = new GridBagConstraints();
        constraints4.gridx = 0;
        constraints4.gridy = 0;
        final Label comp2 = new Label("H2 Console URL:", 0);
        comp2.setFont(this.font);
        comp.add(comp2, constraints4);
        (this.urlText = new TextField()).setEditable(false);
        this.urlText.setFont(this.font);
        this.urlText.setText(this.web.getURL());
        if (this.isWindows) {
            this.urlText.setFocusable(false);
        }
        comp.add(this.urlText, constraints3);
        (this.startBrowser = new Button("Start Browser")).setFocusable(false);
        this.startBrowser.setActionCommand("console");
        this.startBrowser.addActionListener(this);
        this.startBrowser.setFont(this.font);
        comp.add(this.startBrowser, constraints2);
        this.statusFrame.add(comp, constraints);
        final int width = 300;
        final int height = 120;
        this.statusFrame.setSize(width, height);
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        this.statusFrame.setLocation((screenSize.width - width) / 2, (screenSize.height - height) / 2);
        try {
            this.statusFrame.setVisible(true);
        }
        catch (final Throwable t) {}
        try {
            this.statusFrame.setAlwaysOnTop(true);
            this.statusFrame.setAlwaysOnTop(false);
        }
        catch (final Throwable t2) {}
    }
    
    private void startBrowser() {
        if (this.web != null) {
            final String url = this.web.getURL();
            if (this.urlText != null) {
                this.urlText.setText(url);
            }
            final long currentNanoTime = Utils.currentNanoTime();
            if (this.lastOpenNs == 0L || currentNanoTime - this.lastOpenNs > 100000000L) {
                this.lastOpenNs = currentNanoTime;
                this.openBrowser(url);
            }
        }
    }
    
    private void showCreateDatabase() {
        if (this.createFrame != null) {
            return;
        }
        (this.createFrame = new Frame("H2 Console")).addWindowListener(this);
        final Image loadImage = loadImage("/ru/elementcraft/commons/__libraries__/h2/res/h2.png");
        if (loadImage != null) {
            this.createFrame.setIconImage(loadImage);
        }
        this.createFrame.setResizable(false);
        this.createFrame.setBackground(SystemColor.control);
        final GridBagLayout gridBagLayout = new GridBagLayout();
        this.createFrame.setLayout(gridBagLayout);
        final Panel comp = new Panel(gridBagLayout);
        final GridBagConstraints constraints = new GridBagConstraints();
        constraints.fill = 2;
        constraints.insets = new Insets(10, 0, 0, 0);
        constraints.gridx = 0;
        constraints.gridy = 0;
        final Label comp2 = new Label("Database path:", 0);
        comp2.setFont(this.font);
        comp.add(comp2, constraints);
        final GridBagConstraints constraints2 = new GridBagConstraints();
        constraints2.fill = 2;
        constraints2.gridy = 0;
        constraints2.weightx = 1.0;
        constraints2.insets = new Insets(10, 5, 0, 0);
        constraints2.gridx = 1;
        (this.pathField = new TextField()).setFont(this.font);
        this.pathField.setText("./test");
        comp.add(this.pathField, constraints2);
        final GridBagConstraints constraints3 = new GridBagConstraints();
        constraints3.fill = 2;
        constraints3.gridx = 0;
        constraints3.gridy = 1;
        final Label comp3 = new Label("Username:", 0);
        comp3.setFont(this.font);
        comp.add(comp3, constraints3);
        final GridBagConstraints constraints4 = new GridBagConstraints();
        constraints4.fill = 2;
        constraints4.gridy = 1;
        constraints4.weightx = 1.0;
        constraints4.insets = new Insets(0, 5, 0, 0);
        constraints4.gridx = 1;
        (this.userField = new TextField()).setFont(this.font);
        this.userField.setText("sa");
        comp.add(this.userField, constraints4);
        final GridBagConstraints constraints5 = new GridBagConstraints();
        constraints5.fill = 2;
        constraints5.gridx = 0;
        constraints5.gridy = 2;
        final Label comp4 = new Label("Password:", 0);
        comp4.setFont(this.font);
        comp.add(comp4, constraints5);
        final GridBagConstraints constraints6 = new GridBagConstraints();
        constraints6.fill = 2;
        constraints6.gridy = 2;
        constraints6.weightx = 1.0;
        constraints6.insets = new Insets(0, 5, 0, 0);
        constraints6.gridx = 1;
        (this.passwordField = new TextField()).setFont(this.font);
        this.passwordField.setEchoChar('*');
        comp.add(this.passwordField, constraints6);
        final GridBagConstraints constraints7 = new GridBagConstraints();
        constraints7.fill = 2;
        constraints7.gridx = 0;
        constraints7.gridy = 3;
        final Label comp5 = new Label("Password confirmation:", 0);
        comp5.setFont(this.font);
        comp.add(comp5, constraints7);
        final GridBagConstraints constraints8 = new GridBagConstraints();
        constraints8.fill = 2;
        constraints8.gridy = 3;
        constraints8.weightx = 1.0;
        constraints8.insets = new Insets(0, 5, 0, 0);
        constraints8.gridx = 1;
        (this.passwordConfirmationField = new TextField()).setFont(this.font);
        this.passwordConfirmationField.setEchoChar('*');
        comp.add(this.passwordConfirmationField, constraints8);
        final GridBagConstraints constraints9 = new GridBagConstraints();
        constraints9.gridx = 0;
        constraints9.gridwidth = 2;
        constraints9.insets = new Insets(10, 0, 0, 0);
        constraints9.gridy = 4;
        constraints9.anchor = 13;
        (this.createButton = new Button("Create")).setFocusable(false);
        this.createButton.setActionCommand("create");
        this.createButton.addActionListener(this);
        this.createButton.setFont(this.font);
        comp.add(this.createButton, constraints9);
        final GridBagConstraints constraints10 = new GridBagConstraints();
        constraints10.fill = 2;
        constraints10.gridy = 5;
        constraints10.weightx = 1.0;
        constraints10.insets = new Insets(10, 0, 0, 0);
        constraints10.gridx = 0;
        constraints10.gridwidth = 2;
        (this.errorArea = new TextArea()).setFont(this.font);
        this.errorArea.setEditable(false);
        comp.add(this.errorArea, constraints10);
        final GridBagConstraints constraints11 = new GridBagConstraints();
        constraints11.gridx = 0;
        constraints11.weightx = 1.0;
        constraints11.weighty = 1.0;
        constraints11.fill = 1;
        constraints11.insets = new Insets(0, 10, 0, 10);
        constraints11.gridy = 0;
        this.createFrame.add(comp, constraints11);
        this.createFrame.setSize(400, 400);
        this.createFrame.pack();
        this.createFrame.setLocationRelativeTo(null);
        try {
            this.createFrame.setVisible(true);
        }
        catch (final Throwable t) {}
        try {
            this.createFrame.setAlwaysOnTop(true);
            this.createFrame.setAlwaysOnTop(false);
        }
        catch (final Throwable t2) {}
    }
    
    private void createDatabase() {
        if (this.web == null || this.createFrame == null) {
            return;
        }
        final String text = this.pathField.getText();
        final String text2 = this.userField.getText();
        final String text3 = this.passwordField.getText();
        if (!text3.equals(this.passwordConfirmationField.getText())) {
            this.errorArea.setForeground(Color.RED);
            this.errorArea.setText("Passwords don't match");
            return;
        }
        if (text3.isEmpty()) {
            this.errorArea.setForeground(Color.RED);
            this.errorArea.setText("Specify a password");
            return;
        }
        final String string = "jdbc:h2:" + text;
        try {
            new JdbcConnection(string, null, text2, text3, false).close();
            this.errorArea.setForeground(new Color(0, 153, 0));
            this.errorArea.setText("Database was created successfully.\n\nJDBC URL for H2 Console:\n" + string);
        }
        catch (final Exception ex) {
            this.errorArea.setForeground(Color.RED);
            this.errorArea.setText(ex.getMessage());
        }
    }
    
    @Override
    public void actionPerformed(final ActionEvent actionEvent) {
        final String actionCommand = actionEvent.getActionCommand();
        if ("exit".equals(actionCommand)) {
            this.shutdown();
        }
        else if ("console".equals(actionCommand)) {
            this.startBrowser();
        }
        else if ("showCreate".equals(actionCommand)) {
            this.showCreateDatabase();
        }
        else if ("status".equals(actionCommand)) {
            this.showStatusWindow();
        }
        else if (this.startBrowser == actionEvent.getSource()) {
            this.startBrowser();
        }
        else if (this.createButton == actionEvent.getSource()) {
            this.createDatabase();
        }
    }
    
    @Override
    public void mouseClicked(final MouseEvent mouseEvent) {
        if (mouseEvent.getButton() == 1) {
            this.startBrowser();
        }
    }
    
    @Override
    public void mouseEntered(final MouseEvent mouseEvent) {
    }
    
    @Override
    public void mouseExited(final MouseEvent mouseEvent) {
    }
    
    @Override
    public void mousePressed(final MouseEvent mouseEvent) {
    }
    
    @Override
    public void mouseReleased(final MouseEvent mouseEvent) {
    }
    
    @Override
    public void windowClosing(final WindowEvent windowEvent) {
        if (this.trayIconUsed) {
            final Window window = windowEvent.getWindow();
            if (window == this.statusFrame) {
                this.statusFrame.dispose();
                this.statusFrame = null;
            }
            else if (window == this.createFrame) {
                this.createFrame.dispose();
                this.createFrame = null;
            }
        }
        else {
            this.shutdown();
        }
    }
    
    @Override
    public void windowActivated(final WindowEvent windowEvent) {
    }
    
    @Override
    public void windowClosed(final WindowEvent windowEvent) {
    }
    
    @Override
    public void windowDeactivated(final WindowEvent windowEvent) {
    }
    
    @Override
    public void windowDeiconified(final WindowEvent windowEvent) {
    }
    
    @Override
    public void windowIconified(final WindowEvent windowEvent) {
    }
    
    @Override
    public void windowOpened(final WindowEvent windowEvent) {
    }
}
