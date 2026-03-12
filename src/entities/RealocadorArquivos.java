package entities;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class RealocadorArquivos {

    public Path moverArquivo(Path origem, Path destinoPasta) throws IOException {
        Files.createDirectories(destinoPasta);
        Path destinoArquivo = destinoPasta.resolve(origem.getFileName());
        return Files.move(origem, destinoArquivo, StandardCopyOption.REPLACE_EXISTING);
    }
}