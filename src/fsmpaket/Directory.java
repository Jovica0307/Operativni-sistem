package fsmpaket;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import hddpaket.*;
public class Directory {

    Directory parent;
    private String name;
    Map<String,File> files;
    List<Directory> listDirectory;

    public Directory(String name) {
        this.name = name;
        this.files = new HashMap<>();
        this.listDirectory = new ArrayList<>();
        parent=null;
    }

    /*Dodavanje fajlova i direktorijuma u trenutni direktorijum*/
    public void addFile(File file){
        files.put(file.getName(),file);

    }
    public void addSubDirectory(Directory d){
        listDirectory.add(d);
    }


    /*Uzimanje podfoldera*/

    public Directory getSubDirectory(String name){

        for(Directory d:listDirectory){
            if(d.getName().equals(name)){
                return d;
            }
        }
            return null;
    }

    /*GETERI*/

    public Directory getParent() {
        return parent;
    }

    public void setParent(Directory parent) {
        this.parent = parent;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Map<String, File> getFiles() {
        return files;
    }

    public void setFiles(Map<String, File> files) {
        this.files = files;
    }

    public List<Directory> getListDirectory() {
        return listDirectory;
    }

    public void setListDirectory(List<Directory> listDirectory) {
        this.listDirectory = listDirectory;
    }
}
