package com.CruzZapil.OLP1.services;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.List;

import com.CruzZapil.OLP1.models.VideoGamer;

public class VideoGameServices  {

    private List<VideoGamer> videoGames;
    private final String filePath;

    public VideoGameServices(String filePath) {
        this.videoGames = new ArrayList<>();
        this.filePath = filePath + File.separator + "list.lc";

        loadData();
    }

    private void saveInFile() {
       
        try ( ObjectOutputStream ObjectOutputStream = new ObjectOutputStream(new FileOutputStream(this.filePath))) {

            ObjectOutputStream.writeObject(this.videoGames);

        } catch (IOException e) {

            e.printStackTrace();
            System.out.println("Error al guardar en el archivo: " + e.getMessage());

    }
    
}


@SuppressWarnings("unchecked")
private List<VideoGamer> returnVideoGameList( Object object) {

    if(!(object instanceof List<?>)) {
        return null;

    }else {
        final List<?> list = (List<?>) object;

        for (Object obj : list) {
            if (!(obj instanceof VideoGamer)) {
                return null;
            }
        }
        return (List<VideoGamer>) list;
    }
}


private void loadData() {
    // Implementar la lógica para cargar los datos desde el archivo{
    final File file = new File(filePath);
    if (file.exists()) {
        try (ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(file))) {

            final Object object = objectInputStream.readObject();
            final List<VideoGamer> loadedList = returnVideoGameList(object);
            if (loadedList == null) {

                System.out.println(" El archivo no contiene una lista válida de VideoGamer.");
                return;
            } else {
                this.videoGames = loadedList;
                System.out.println("Datos cargados correctamente desde el archivo.");           

                }

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            System.out.println("Error al cargar los datos del archivo: " + e.getMessage());
        }
        
}


}
    
}
