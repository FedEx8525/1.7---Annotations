package level2_exercice1;

import java.nio.file.Path;

public class Ex01_Main {

    public static void main( String[] args ) {

        Worker worker = new Worker("Mary", "Goodman", 25);

        Path outPath = JasonSerializingTool.serialize(worker);

        System.out.println("Serialization complete.\nFile JSON created in: " + outPath.toAbsolutePath());

    }
}
