import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import java.io.InputStream;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class TDFFileReaderTest {

    private List<Cyclist> cyclists;

    @BeforeAll
    void loadData() throws Exception {
        try (TDFFileReader reader = new TDFFileReader("src/main/resources/tdffinishers2025.csv")) {
            this.cyclists = reader.readFile();
        }
        assertNotNull(cyclists, "Parsed list should not be null");
        assertFalse(cyclists.isEmpty(), "Parsed list should not be empty");
    }

    @Test
    @DisplayName("reads cyclists from CSV (non-empty)")
    void shouldReadFile() {
        assertFalse(cyclists.isEmpty());
    }

    @Test
    @DisplayName("reads exactly 160 cyclists")
    void shouldRead160() {
        assertEquals(160, cyclists.size());
    }
}
