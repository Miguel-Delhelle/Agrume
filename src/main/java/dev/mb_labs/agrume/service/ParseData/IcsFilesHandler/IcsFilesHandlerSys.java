package dev.mb_labs.agrume.service.ParseData.IcsFilesHandler;

import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;


/**
 * Cette classe à pour but de transformer un chemin d'un répertoire contenant du Java passé en chaine de caractère
 * Par un tableau de caractères ou un String contenant que du code Java.
 *
 * @author Miguel Delhelle
 * @version 1.0
 */
public class IcsFilesHandlerSys implements IcsFilesHandler {

    private Path path;

    protected IcsFilesHandlerSys() throws IOException {
    }

    public IcsFilesHandlerSys(String path) throws IOException {
        this.path = Paths.get(path);
    }

    public void setChemin(Path chemin) {
        this.path = chemin;
    }

    @Override
    public Path getPath() {
        return path;
    }
}
