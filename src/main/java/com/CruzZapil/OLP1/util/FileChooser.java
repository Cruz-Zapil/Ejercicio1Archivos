package com.CruzZapil.OLP1.util;

import javax.swing.JFileChooser;

public class FileChooser {

    private final static JFileChooser instance = new JFileChooser();

    static{

        instance.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        instance.setDialogTitle("Seleccione un directorio");


    }

    public static String selectPath() {
        final int result = instance.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            final File folder = FileChooser.getSe
        }

    }   
    
}
