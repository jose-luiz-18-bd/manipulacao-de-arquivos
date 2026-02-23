package br.com.persistence;

public interface FilePersistence {

    String write(final String data);

    boolean remove(final String setence);

    String replace(final String oldContent, final String newContent );

    String findAll();

    String findBy(final String setence);

}
