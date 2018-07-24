package utilities;

import java.io.IOException;

public interface UserPreferences {

    String loadProperty(final String key) throws IOException;
    
    void saveProperty(final String key, final String value) throws IOException;
}
