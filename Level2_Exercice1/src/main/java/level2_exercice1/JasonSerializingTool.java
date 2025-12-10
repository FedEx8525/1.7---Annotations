package level2_exercice1;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class JasonSerializingTool {

    private static final ObjectMapper MAPPER = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
    private record SerializationMetadata(String dir, String fileName) {}
    private JasonSerializingTool() {

    }

    public static Path serialize(Object object){

        validateObject(object);

        Class<?> c = object.getClass();
        SerializationMetadata metadata = getSerializationMetadata(c);

        Path outDir = createOutPutDirectory(metadata.dir());
        Path outFile = outDir.resolve(metadata.fileName());

        executeSerialization(outFile, object);

        return outFile;
    }

    private static void validateObject(Object object) {
        if (object == null) {
            throw new IllegalArgumentException("The object cannot be null.");
        }
    }

    private static SerializationMetadata getSerializationMetadata(Class<?> c) {

        SerializeJson annotation = c.getAnnotation(SerializeJson.class);

        if (annotation == null) {
            throw new IllegalStateException("The class " + c.getName() + " is not annotated with @SerializeJson");
        }

        String dir = annotation.directory();
        String fileName = annotation.fileName().isBlank() ? c.getSimpleName() + ".json" : annotation.fileName();

        return new SerializationMetadata(dir, fileName);
    }

    private static Path createOutPutDirectory(String dir) {

        Path outDir = Paths.get(dir);

        try {
            Files.createDirectories(outDir);
        } catch (IOException e) {
            System.err.println("Error creating directory: " + e.getMessage());
        }
        return outDir;
    }

    private static void executeSerialization(Path out, Object object) {
        try {
            MAPPER.writeValue(out.toFile(), object);
        } catch (IOException e) {
            System.err.println("Error writing to file: " + e.getMessage());
        }
    }


}
