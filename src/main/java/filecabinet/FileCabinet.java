package filecabinet;

import filecabinet.model.Cabinet;
import filecabinet.model.Folder;
import filecabinet.model.MultiFolder;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class FileCabinet implements Cabinet {
    private List<Folder> folders;

    @Override
    public Optional<Folder> findFolderByName(String name) {

        if(name == null) return Optional.empty();
        return getRecursivelyFolders(folders).stream()
                .filter(folder -> folder.getName().equals(name))
                .findAny();
    }
    @Override
    public List<Folder> findFoldersBySize(String size) {
        if(size == null) return new ArrayList<>();
        return getRecursivelyFolders(folders).stream()
                .filter(folder -> folder.getSize().equals(size))
                .toList();
    }
    @Override
    public int count() {
        return getRecursivelyFolders(folders).size();
    }

    // Pomocnicza metoda do rekurencyjnego pobierania wszystkich folderów (z uwzględnieniem MultiFolderów) do jednej listy
    // Optymalniejsza opcja to użycie Streamów, ale dla przejrzystości i zrozumienia kodu, zdecydowałem się na tradycyjną 'prosta' rekurencję.
    private List<Folder> getRecursivelyFolders(List<Folder> folders) {
        List<Folder> totalFoldersList = new ArrayList<>();

        if(folders == null) return totalFoldersList;
        for (Folder folder : folders) {
            totalFoldersList.add(folder);
            if(folder instanceof MultiFolder multiFolder) {
                totalFoldersList.addAll(getRecursivelyFolders(multiFolder.getFolders()));
            }
        }
        return totalFoldersList;
    }
}
