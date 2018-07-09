package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class UserPreferences {

    private static final UserPreferences SINGLETON = new UserPreferences();
    private static final String HOME = System.getProperty("user.home");
    private static final String SEPARATOR = System.getProperty("file.separator");
    private static final String APP_DIRECTORY = ".watcha-way";
    private static final String DEFAULT_FILE = "settings";
    private static final String DEFAULT_EXT = ".properties";
    private static final File FILE = new File(
            HOME + SEPARATOR + APP_DIRECTORY + SEPARATOR + DEFAULT_FILE + DEFAULT_EXT);

    public String loadProperty(final String key) throws IOException {
        final Properties properties = new Properties();
        FileInputStream fileInputStream;

        checkFile();

        try {
            fileInputStream = new FileInputStream(FILE);
            properties.load(fileInputStream);
            fileInputStream.close();
        } catch (IOException e) {
            throw new IOException("Unable to load user settings");
        }

        return properties.getProperty(key);
    }

    public void saveProperty(final String key, final double value) throws IOException {
        checkFile();

        final Properties properties = new Properties();

        properties.setProperty(key, String.valueOf(value));

        try {
            final FileOutputStream fileOutputStream = new FileOutputStream(FILE);
            properties.store(fileOutputStream, null);
            fileOutputStream.close();
        } catch (IOException e) {
            throw new IOException("Unable to save user settings");
        }
    }

    private void checkFile() throws IOException {
        if (!FILE.exists()) {
            final File dir = new File(HOME + SEPARATOR + APP_DIRECTORY);
            if (!dir.exists()) {
                final boolean ret = dir.mkdir();
                if (ret) {
                    createFile();
                }
            } else {
                createFile();
            }
        }
    }

    private void createFile() throws IOException {
        try {
            FILE.createNewFile();
        } catch (IOException e) {
            throw new IOException("An error occurred during the creation of the user's folder");
        }
    }

    public static UserPreferences get() {
        return SINGLETON;
    }
}
