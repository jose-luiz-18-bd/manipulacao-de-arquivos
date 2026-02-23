package br.com.persistence;

import java.io.*;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.stream.Stream;

public class NIOFilePersistence implements FilePersistence {

    private final String currentDir = System.getProperty("user.dir");

    private final String storedDir = File.separator + "managedFiles" + File.separator + "NIO" + File.separator;

    private final String fileName;

    public NIOFilePersistence(String fileName) throws IOException {
        this.fileName = fileName;
        var file = new File(currentDir + storedDir);
        if (!file.exists() && !file.mkdirs()) throw new IOException("Cannot create directory");
    }

    @Override
    public String write(String data) {
        try( var file = new RandomAccessFile(currentDir + storedDir + fileName, "rw")) {
            file.seek(file.length());
            file.writeBytes(data);
            file.writeBytes(System.lineSeparator());
        } catch (IOException e) {
            e.printStackTrace();
        }
        return data;
    }

    @Override
    public boolean remove(final String setence) {
        var content = findAll();
        var contentList = Stream.of(content.split(System.lineSeparator())).toList();

        if(contentList.stream().noneMatch(c -> c.contains(setence))) return false;
        clearFile();
        contentList.stream()
                .filter(c -> !c.contains(setence))
                .forEach(this::write);
        return true;
    }

    @Override
    public String replace(final String oldContent, final String newContent) {
        var contenList = toListStrings();
        if (contenList.stream().noneMatch(c -> c.contains(oldContent))) return "";
        clearFile();
        contenList.stream()
                .map(c -> c.contains(oldContent) ? newContent : c)
                .forEach(this::write);
        return newContent;
    }

    @Override
    public String findAll() {
        var content = new StringBuilder();
        try(
                var file = new RandomAccessFile( new File(currentDir + storedDir + fileName), "r");
                var channel = file.getChannel();
        ){
            var buffer = ByteBuffer.allocate(1024);
            var bytesRead = channel.read(buffer);
            while(bytesRead != -1){
                buffer.flip();
                while(buffer.hasRemaining()){
                    content.append((char) buffer.get());
                }
                buffer.clear();
                bytesRead = channel.read(buffer);
            }
        } catch (IOException e){
            e.printStackTrace();
        }
        return content.toString();
    }

    @Override
    public String findBy(final String setence) {
        var content = new StringBuilder();

        try(
                var file = new RandomAccessFile( new File(currentDir + storedDir + fileName), "r");
                var channel = file.getChannel();
        ){
            var buffer = ByteBuffer.allocate(1024);
            var bytesRead = channel.read(buffer);
            while(bytesRead != -1){
                buffer.flip();
                while(buffer.hasRemaining()){
                    while (!content.toString().endsWith(System.lineSeparator())) {
                        content.append((char) buffer.get());
                    }
                    if(content.toString().contains(setence)) {
                        break;
                    } else {
                        content.setLength(0);
                    }
                    if(!content.isEmpty()){
                        break;
                    }
                }
                buffer.clear();
                bytesRead = channel.read(buffer);
            }
        } catch (IOException e){
            e.printStackTrace();
        }
        return content.toString();
    }

    private ArrayList<String> toListStrings() {
        var content = findAll();
        return new ArrayList<>(Stream.of(content.split(System.lineSeparator())).toList());
    }

    private void clearFile() {
        try (OutputStream outputStream = new FileOutputStream(currentDir + storedDir + fileName)) {
            System.out.printf("Initializing resources: %s \n", currentDir + storedDir + fileName);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
