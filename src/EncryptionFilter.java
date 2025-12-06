import java.io.*;

public class EncryptionFilter {
    private char keyChar;
    private Logger logger;
    
    public EncryptionFilter(char keyChar) {
        this.keyChar = keyChar;
        this.logger = Logger.getInstance();
    }
    
    public boolean encryptFile(String inputPath, String outputPath) {
        try (FileReader fr = new FileReader(inputPath);
             EncryptionWriter ew = new EncryptionWriter(new FileWriter(outputPath), keyChar)) {
            
            logger.debug("Початок шифрування файлу: " + inputPath);
            int c;
            int bytesProcessed = 0;
            while ((c = fr.read()) != -1) {
                ew.write(c);
                bytesProcessed++;
            }
            logger.info("Файл успішно зашифровано. Оброблено байтів: " + bytesProcessed);
            return true;
        } catch (IOException e) {
            logger.error("Помилка шифрування файлу: " + inputPath, e);
            return false;
        }
    }
    
    public boolean decryptFile(String inputPath, String outputPath) {
        try (DecryptionReader dr = new DecryptionReader(new FileReader(inputPath), keyChar);
             FileWriter fw = new FileWriter(outputPath)) {
            
            logger.debug("Початок дешифрування файлу: " + inputPath);
            int c;
            int bytesProcessed = 0;
            while ((c = dr.read()) != -1) {
                fw.write(c);
                bytesProcessed++;
            }
            logger.info("Файл успішно розшифровано. Оброблено байтів: " + bytesProcessed);
            return true;
        } catch (IOException e) {
            logger.error("Помилка дешифрування файлу: " + inputPath, e);
            return false;
        }
    }
    
    public String encryptString(String text) {
        StringBuilder result = new StringBuilder();
        int key = (int) keyChar;
        for (char c : text.toCharArray()) {
            result.append((char) (c + key));
        }
        return result.toString();
    }
    
    public String decryptString(String encryptedText) {
        StringBuilder result = new StringBuilder();
        int key = (int) keyChar;
        for (char c : encryptedText.toCharArray()) {
            result.append((char) (c - key));
        }
        return result.toString();
    }
}

class EncryptionWriter extends FilterWriter {
    private int key;
    
    protected EncryptionWriter(Writer out, char keyChar) {
        super(out);
        this.key = (int) keyChar;
    }
    
    @Override
    public void write(int c) throws IOException {
        out.write(c + key);
    }
    
    @Override
    public void write(char[] cbuf, int off, int len) throws IOException {
        for (int i = off; i < off + len; i++) {
            write(cbuf[i]);
        }
    }
    
    @Override
    public void write(String str, int off, int len) throws IOException {
        for (int i = off; i < off + len; i++) {
            write(str.charAt(i));
        }
    }
}

class DecryptionReader extends FilterReader {
    private int key;
    
    protected DecryptionReader(Reader in, char keyChar) {
        super(in);
        this.key = (int) keyChar;
    }
    
    @Override
    public int read() throws IOException {
        int c = in.read();
        return c == -1 ? -1 : c - key;
    }
    
    @Override
    public int read(char[] cbuf, int off, int len) throws IOException {
        int read = in.read(cbuf, off, len);
        if (read > 0) {
            for (int i = off; i < off + read; i++) {
                cbuf[i] = (char) (cbuf[i] - key);
            }
        }
        return read;
    }
}

