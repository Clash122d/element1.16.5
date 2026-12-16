// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.dev;

import java.io.OutputStream;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import java.io.FileOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import java.io.FileInputStream;

public class ReSave
{
    public static void main(final String[] args) throws Exception {
        boolean initDrawing = false;
        boolean saveToMemory = false;
        for (final String filename : args) {
            if (filename.equals("-dg")) {
                initDrawing = true;
            }
            else if (filename.equals("-bos")) {
                saveToMemory = true;
            }
            else {
                System.out.print("reading " + filename + "...");
                try (final FileInputStream is = new FileInputStream(filename);
                     final HSSFWorkbook wb = new HSSFWorkbook(is)) {
                    System.out.println("done");
                    for (int i = 0; i < wb.getNumberOfSheets(); ++i) {
                        final HSSFSheet sheet = wb.getSheetAt(i);
                        if (initDrawing) {
                            sheet.getDrawingPatriarch();
                        }
                    }
                    final String outputFile = filename.replace(".xls", "-saved.xls");
                    if (!saveToMemory) {
                        System.out.print("saving to " + outputFile + "...");
                    }
                    try (final OutputStream os = saveToMemory ? new ByteArrayOutputStream() : new FileOutputStream(outputFile)) {
                        wb.write(os);
                    }
                    System.out.println("done");
                }
            }
        }
    }
}
