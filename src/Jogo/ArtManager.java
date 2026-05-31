package Jogo;

import java.io.IOException;
import java.io.InputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class ArtManager {
    
    // Método genérico para carregar qualquer arte ASCII como String
    public static String getAsciiArt(String fileName) {
        // 1. Tentar ler como recurso do ClassLoader (ótimo para JARs empacotados)
        try {
            InputStream is = ArtManager.class.getResourceAsStream("/resources/" + fileName + ".txt");
            if (is != null) {
                try (BufferedReader reader = new BufferedReader(new InputStreamReader(is))) {
                    return reader.lines().collect(Collectors.joining("\n"));
                }
            }
        } catch (Exception e) {
            // Silencia e avança para a próxima tentativa
        }

        // 2. Tentar ler do sistema de arquivos (padrão em execução direta no NetBeans/IDE)
        String path = "src/resources/" + fileName + ".txt";
        try {
            List<String> lines = Files.readAllLines(Paths.get(path));
            return String.join("\n", lines);
        } catch (IOException e) {
            System.err.println("Erro ao carregar a arte: " + fileName + " (" + e.getMessage() + ")");
            return "[Erro ao carregar a arte: " + fileName + "]";
        }
    }
}
