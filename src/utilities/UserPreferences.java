package utilities;

import java.io.IOException;

/**
 * UserPreferences interface.
 *
 */
public interface UserPreferences {

    /**
     * Method called to load the given property from a file.
     * 
     * @param key
     *            property to load
     * @return a string that contains the value of the given property
     * @throws IOException
     *             if the reading fails
     */
    String loadProperty(String key) throws IOException;

    /**
     * Method called to save the given property and the given value on a file.
     * 
     * @param key
     *            property to save
     * @param value
     *            to save
     * @throws IOException
     *             if the writing fails
     */
    void saveProperty(String key, String value) throws IOException;
}
